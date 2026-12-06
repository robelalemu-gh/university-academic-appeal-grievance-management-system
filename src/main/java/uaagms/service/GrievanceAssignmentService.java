
package uaagms.service;

import uaagms.dto.GrievanceAssignmentRequest;
import uaagms.dto.GrievanceAssignmentResponse;
import uaagms.entity.Grievance;
import uaagms.entity.GrievanceReviewerAssignment;
import uaagms.entity.User;
import uaagms.enums.GrievanceStatus;
import uaagms.enums.Role;
import uaagms.repository.GrievanceRepository;
import uaagms.repository.GrievanceReviewerAssignmentRepository;
import uaagms.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GrievanceAssignmentService {

  private final GrievanceRepository grievanceRepository;
  private final UserRepository userRepository;
  private final GrievanceReviewerAssignmentRepository assignmentRepository;

  public GrievanceAssignmentService(
      GrievanceRepository grievanceRepository,
      UserRepository userRepository,
      GrievanceReviewerAssignmentRepository assignmentRepository) {

    this.grievanceRepository = grievanceRepository;
    this.userRepository = userRepository;
    this.assignmentRepository = assignmentRepository;
  }

  @Transactional
  public GrievanceAssignmentResponse assignGrievance(
      GrievanceAssignmentRequest request) {

    String referenceNumber = request.getReferenceNumber().trim().toUpperCase();

    String reviewerEmail = request.getReviewerEmail().trim().toLowerCase();

    // Find the grievance
    Grievance grievance = grievanceRepository
        .findByReferenceNumber(referenceNumber)
        .orElseThrow(() -> new IllegalArgumentException(
            "Grievance not found: " + referenceNumber));

    // Find the reviewer
    User reviewer = userRepository
        .findByEmail(reviewerEmail)
        .orElseThrow(() -> new IllegalArgumentException(
            "Reviewer account not found."));

    // Verify reviewer role
    if (reviewer.getRole() != Role.REVIEWER) {
      throw new IllegalArgumentException(
          "The selected account is not a reviewer.");
    }

    // Verify reviewer account is active
    if (!reviewer.isEnabled()) {
      throw new IllegalStateException(
          "The selected reviewer account is disabled.");
    }

    // Only submitted grievances can be assigned
    if (grievance.getStatus() != GrievanceStatus.SUBMITTED) {
      throw new IllegalStateException(
          "Only submitted grievances can be assigned.");
    }

    // Prevent duplicate assignment
    boolean alreadyAssigned = assignmentRepository.existsByGrievance_IdAndReviewer_Id(
        grievance.getId(),
        reviewer.getId());

    if (alreadyAssigned) {
      throw new IllegalStateException(
          "This grievance is already assigned to this reviewer.");
    }

    // Create assignment
    GrievanceReviewerAssignment assignment = new GrievanceReviewerAssignment();

    assignment.setGrievance(grievance);
    assignment.setReviewer(reviewer);

    GrievanceReviewerAssignment savedAssignment = assignmentRepository.save(assignment);

    // Update grievance status
    grievance.setStatus(GrievanceStatus.UNDER_REVIEW);
    grievanceRepository.save(grievance);

    // Return assignment details
    return new GrievanceAssignmentResponse(
        grievance.getReferenceNumber(),
        grievance.getSubject(),
        reviewer.getFullName(),
        reviewer.getEmail(),
        grievance.getStatus().name(),
        savedAssignment.getAssignedAt());
  }
}
