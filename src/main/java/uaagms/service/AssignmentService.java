
package uaagms.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import uaagms.dto.AssignmentRequest;
import uaagms.dto.AssignmentResponse;
import uaagms.entity.Appeal;
import uaagms.entity.ReviewerAssignment;
import uaagms.entity.User;
import uaagms.enums.AppealStatus;
import uaagms.enums.Role;
import uaagms.repository.AppealRepository;
import uaagms.repository.ReviewerAssignmentRepository;
import uaagms.repository.UserRepository;

@Service
public class AssignmentService {

  private final AppealRepository appealRepository;
  private final UserRepository userRepository;
  private final ReviewerAssignmentRepository assignmentRepository;

  public AssignmentService(
      AppealRepository appealRepository,
      UserRepository userRepository,
      ReviewerAssignmentRepository assignmentRepository) {

    this.appealRepository = appealRepository;
    this.userRepository = userRepository;
    this.assignmentRepository = assignmentRepository;
  }

  @Transactional
  public AssignmentResponse assignAppeal(AssignmentRequest request) {

    String referenceNumber = request.getReferenceNumber().trim().toUpperCase();

    String reviewerEmail = request.getReviewerEmail().trim().toLowerCase();

    Appeal appeal = appealRepository
        .findByReferenceNumber(referenceNumber)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Appeal not found"));

    User reviewer = userRepository
        .findByEmail(reviewerEmail)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Reviewer account not found"));

    if (reviewer.getRole() != Role.REVIEWER) {
      throw new ResponseStatusException(
          HttpStatus.BAD_REQUEST,
          "The selected account is not a reviewer");
    }

    if (!reviewer.isEnabled()) {
      throw new ResponseStatusException(
          HttpStatus.BAD_REQUEST,
          "This reviewer account is disabled");
    }

    if (appeal.getStatus() != AppealStatus.SUBMITTED) {
      throw new ResponseStatusException(
          HttpStatus.CONFLICT,
          "Only newly submitted appeals can be assigned");
    }

    if (assignmentRepository.existsByAppeal_IdAndReviewer_Id(
        appeal.getId(), reviewer.getId())) {

      throw new ResponseStatusException(
          HttpStatus.CONFLICT,
          "This appeal is already assigned to this reviewer");
    }

    ReviewerAssignment assignment = new ReviewerAssignment();
    assignment.setAppeal(appeal);
    assignment.setReviewer(reviewer);

    assignmentRepository.save(assignment);

    appeal.setStatus(AppealStatus.UNDER_REVIEW);
    appealRepository.save(appeal);

    return new AssignmentResponse(
        appeal.getReferenceNumber(),
        reviewer.getFullName(),
        reviewer.getEmail(),
        appeal.getStatus().name(),
        assignment.getAssignedAt());
  }
}
