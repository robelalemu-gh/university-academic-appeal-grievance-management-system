
package uaagms.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import uaagms.dto.AppealListResponse;
import uaagms.dto.AppealSubmissionRequest;
import uaagms.entity.Appeal;
import uaagms.entity.User;
import uaagms.enums.AppealStatus;
import uaagms.repository.AppealRepository;
import uaagms.repository.UserRepository;

@Service
public class AppealService {

  private final AppealRepository appealRepository;
  private final UserRepository userRepository;

  public AppealService(
      AppealRepository appealRepository,
      UserRepository userRepository) {

    this.appealRepository = appealRepository;
    this.userRepository = userRepository;
  }

  // Submit a new academic appeal
  @Transactional
  public Appeal submitAppeal(
      AppealSubmissionRequest request,
      String studentEmail) {

    User student = userRepository.findByEmail(
        studentEmail.trim().toLowerCase()).orElseThrow(
            () -> new IllegalArgumentException(
                "Student account not found"));

    Appeal appeal = new Appeal();

    appeal.setStudent(student);
    appeal.setAppealType(request.getAppealType());
    appeal.setCourseName(request.getCourseName().trim());
    appeal.setCourseCode(request.getCourseCode().trim());
    appeal.setExplanation(request.getExplanation().trim());
    appeal.setStatus(AppealStatus.SUBMITTED);

    return appealRepository.save(appeal);
  }

  // Retrieve all appeals belonging to the logged-in student
  @Transactional(readOnly = true)
  public List<AppealListResponse> getMyAppeals(
      String studentEmail) {

    User student = userRepository.findByEmail(
        studentEmail.trim().toLowerCase()).orElseThrow(
            () -> new IllegalArgumentException(
                "Student account not found"));

    return appealRepository
        .findByStudent_IdOrderBySubmittedAtDesc(student.getId())
        .stream()
        .map(AppealListResponse::from)
        .toList();
  }
}
