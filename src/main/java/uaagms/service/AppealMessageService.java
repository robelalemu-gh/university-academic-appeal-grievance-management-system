
package uaagms.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import uaagms.dto.AppealMessageResponse;
import uaagms.dto.StudentAppealResponseRequest;
import uaagms.entity.Appeal;
import uaagms.entity.AppealMessage;
import uaagms.entity.User;
import uaagms.enums.AppealStatus;
import uaagms.enums.Role;
import uaagms.repository.AppealMessageRepository;
import uaagms.repository.AppealRepository;
import uaagms.repository.UserRepository;

@Service
public class AppealMessageService {

  private final AppealRepository appealRepository;
  private final AppealMessageRepository messageRepository;
  private final UserRepository userRepository;

  public AppealMessageService(
      AppealRepository appealRepository,
      AppealMessageRepository messageRepository,
      UserRepository userRepository) {

    this.appealRepository = appealRepository;
    this.messageRepository = messageRepository;
    this.userRepository = userRepository;
  }

  @Transactional
  public AppealMessageResponse submitStudentResponse(
      Long appealId,
      StudentAppealResponseRequest request,
      String studentEmail) {

    User student = getStudent(studentEmail);

    Appeal appeal = appealRepository.findById(appealId)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Appeal not found"));

    // Students can respond only to their own appeals.
    if (!appeal.getStudent().getId().equals(student.getId())) {
      throw new ResponseStatusException(
          HttpStatus.FORBIDDEN,
          "You cannot respond to another student's appeal");
    }

    // A response is allowed only when information was requested.
    if (appeal.getStatus() != AppealStatus.NEEDS_INFORMATION) {
      throw new ResponseStatusException(
          HttpStatus.CONFLICT,
          "This appeal is not waiting for additional information");
    }

    AppealMessage message = new AppealMessage();
    message.setAppeal(appeal);
    message.setSender(student);
    message.setMessage(request.getMessage().trim());

    AppealMessage savedMessage = messageRepository.save(message);

    // Return the case to the reviewer for further consideration.
    appeal.setStatus(AppealStatus.UNDER_REVIEW);
    appealRepository.save(appeal);

    return AppealMessageResponse.from(savedMessage);
  }

  @Transactional(readOnly = true)
  public List<AppealMessageResponse> getStudentMessages(
      Long appealId,
      String studentEmail) {

    User student = getStudent(studentEmail);

    Appeal appeal = appealRepository.findById(appealId)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Appeal not found"));

    if (!appeal.getStudent().getId().equals(student.getId())) {
      throw new ResponseStatusException(
          HttpStatus.FORBIDDEN,
          "You cannot view another student's appeal messages");
    }

    return messageRepository
        .findByAppeal_IdOrderByCreatedAtAsc(appealId)
        .stream()
        .map(AppealMessageResponse::from)
        .toList();
  }

  private User getStudent(String email) {

    User student = userRepository.findByEmail(
        email.trim().toLowerCase())
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Student account not found"));

    if (student.getRole() != Role.STUDENT || !student.isEnabled()) {
      throw new ResponseStatusException(
          HttpStatus.FORBIDDEN,
          "An active student account is required");
    }

    return student;
  }
}
