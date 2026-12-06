
package uaagms.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import uaagms.dto.AppealHistoryEventResponse;
import uaagms.entity.Appeal;
import uaagms.entity.AppealMessage;
import uaagms.entity.Review;
import uaagms.entity.User;
import uaagms.enums.Role;
import uaagms.repository.AppealMessageRepository;
import uaagms.repository.AppealRepository;
import uaagms.repository.ReviewRepository;
import uaagms.repository.UserRepository;

@Service
public class AppealHistoryService {

  private final AppealRepository appealRepository;
  private final AppealMessageRepository messageRepository;
  private final ReviewRepository reviewRepository;
  private final UserRepository userRepository;

  public AppealHistoryService(
      AppealRepository appealRepository,
      AppealMessageRepository messageRepository,
      ReviewRepository reviewRepository,
      UserRepository userRepository) {

    this.appealRepository = appealRepository;
    this.messageRepository = messageRepository;
    this.reviewRepository = reviewRepository;
    this.userRepository = userRepository;
  }

  @Transactional(readOnly = true)
  public List<AppealHistoryEventResponse> getStudentAppealHistory(
      Long appealId,
      String studentEmail) {

    User student = userRepository.findByEmail(
        studentEmail.trim().toLowerCase())
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Student account not found"));

    if (student.getRole() != Role.STUDENT || !student.isEnabled()) {
      throw new ResponseStatusException(
          HttpStatus.FORBIDDEN,
          "An active student account is required");
    }

    Appeal appeal = appealRepository.findById(appealId)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Appeal not found"));

    if (!appeal.getStudent().getId().equals(student.getId())) {
      throw new ResponseStatusException(
          HttpStatus.FORBIDDEN,
          "You cannot access another student's appeal history");
    }

    List<AppealHistoryEventResponse> history = new ArrayList<>();

    // Add reviewer actions
    List<Review> reviews = reviewRepository.findByAppeal_IdOrderByCreatedAtDesc(
        appealId);

    for (Review review : reviews) {

      history.add(new AppealHistoryEventResponse(
          "REVIEW",
          review.getReviewer().getFullName(),
          Role.REVIEWER.name(),
          review.getAction(),
          review.getComments(),
          review.getCreatedAt()));
    }

    // Add student messages
    List<AppealMessage> messages = messageRepository.findByAppeal_IdOrderByCreatedAtAsc(
        appealId);

    for (AppealMessage message : messages) {

      history.add(new AppealHistoryEventResponse(
          "MESSAGE",
          message.getSender().getFullName(),
          message.getSender().getRole().name(),
          "MESSAGE_SENT",
          message.getMessage(),
          message.getCreatedAt()));
    }

    // Sort all events from oldest to newest
    history.sort(
        Comparator.comparing(
            AppealHistoryEventResponse::createdAt,
            Comparator.nullsLast(
                Comparator.naturalOrder())));

    return history;
  }
}
