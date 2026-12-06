
package uaagms.service;

import uaagms.dto.AssignedGrievanceResponse;
import uaagms.entity.GrievanceReviewerAssignment;
import uaagms.entity.User;
import uaagms.enums.Role;
import uaagms.repository.GrievanceReviewerAssignmentRepository;
import uaagms.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GrievanceReviewService {

  private final GrievanceReviewerAssignmentRepository assignmentRepository;
  private final UserRepository userRepository;

  public GrievanceReviewService(
      GrievanceReviewerAssignmentRepository assignmentRepository,
      UserRepository userRepository) {

    this.assignmentRepository = assignmentRepository;
    this.userRepository = userRepository;
  }

  @Transactional(readOnly = true)
  public List<AssignedGrievanceResponse> getAssignedGrievances(
      String reviewerEmail) {

    // Find the logged-in reviewer
    User reviewer = userRepository
        .findByEmail(reviewerEmail.trim().toLowerCase())
        .orElseThrow(() -> new IllegalArgumentException(
            "Reviewer account not found."));

    // Verify reviewer role and account status
    if (reviewer.getRole() != Role.REVIEWER ||
        !reviewer.isEnabled()) {

      throw new IllegalStateException(
          "You are not authorized to access reviewer cases.");
    }

    // Retrieve only this reviewer's assignments
    List<GrievanceReviewerAssignment> assignments = assignmentRepository
        .findByReviewer_IdOrderByAssignedAtDesc(
            reviewer.getId());

    return assignments.stream()
        .map(AssignedGrievanceResponse::from)
        .toList();
  }
}
