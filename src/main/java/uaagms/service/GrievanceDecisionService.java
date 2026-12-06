
package uaagms.service;

import uaagms.dto.GrievanceReviewRequest;
import uaagms.entity.Grievance;
import uaagms.entity.GrievanceReview;
import uaagms.entity.User;
import uaagms.enums.GrievanceStatus;
import uaagms.enums.Role;
import uaagms.repository.GrievanceRepository;
import uaagms.repository.GrievanceReviewRepository;
import uaagms.repository.GrievanceReviewerAssignmentRepository;
import uaagms.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GrievanceDecisionService {

  private final GrievanceRepository grievanceRepository;
  private final UserRepository userRepository;
  private final GrievanceReviewerAssignmentRepository assignmentRepository;
  private final GrievanceReviewRepository reviewRepository;

  public GrievanceDecisionService(
      GrievanceRepository grievanceRepository,
      UserRepository userRepository,
      GrievanceReviewerAssignmentRepository assignmentRepository,
      GrievanceReviewRepository reviewRepository) {

    this.grievanceRepository = grievanceRepository;
    this.userRepository = userRepository;
    this.assignmentRepository = assignmentRepository;
    this.reviewRepository = reviewRepository;
  }

  @Transactional
  public GrievanceStatus submitDecision(
      Long grievanceId,
      GrievanceReviewRequest request,
      String reviewerEmail) {

    // Find and validate the reviewer
    User reviewer = userRepository
        .findByEmail(reviewerEmail.trim().toLowerCase())
        .orElseThrow(() -> new IllegalArgumentException(
            "Reviewer account not found."));

    if (reviewer.getRole() != Role.REVIEWER ||
        !reviewer.isEnabled()) {

      throw new IllegalStateException(
          "You are not authorized to review grievances.");
    }

    // Find the grievance
    Grievance grievance = grievanceRepository.findById(grievanceId)
        .orElseThrow(() -> new IllegalArgumentException(
            "Grievance not found."));

    // Verify that this reviewer owns the assignment
    boolean assigned = assignmentRepository
        .existsByGrievance_IdAndReviewer_Id(
            grievanceId,
            reviewer.getId());

    if (!assigned) {
      throw new IllegalStateException(
          "This grievance is not assigned to you.");
    }

    // Only grievances under review can receive decisions
    if (grievance.getStatus() != GrievanceStatus.UNDER_REVIEW) {
      throw new IllegalStateException(
          "This grievance is not currently under review.");
    }

    // Allow only valid reviewer decisions
    GrievanceStatus decision = request.getDecision();

    if (decision != GrievanceStatus.NEEDS_INFORMATION &&
        decision != GrievanceStatus.RESOLVED &&
        decision != GrievanceStatus.REJECTED) {

      throw new IllegalArgumentException(
          "Invalid reviewer decision.");
    }

    // Validate comments
    String comments = request.getComments().trim();

    if (comments.length() < 10 || comments.length() > 3000) {
      throw new IllegalArgumentException(
          "Comments must be between 10 and 3000 characters.");
    }

    // Record the reviewer action
    GrievanceReview review = new GrievanceReview();

    review.setGrievance(grievance);
    review.setReviewer(reviewer);
    review.setAction(decision.name());
    review.setComments(comments);

    reviewRepository.save(review);

    // Update grievance status
    grievance.setStatus(decision);
    grievanceRepository.save(grievance);

    return decision;
  }
}
