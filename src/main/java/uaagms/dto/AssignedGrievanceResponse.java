
package uaagms.dto;

import uaagms.entity.Grievance;
import uaagms.entity.GrievanceReviewerAssignment;

import java.time.LocalDateTime;

public record AssignedGrievanceResponse(
    Long id,
    String referenceNumber,
    String studentName,
    String studentId,
    String grievanceType,
    String subject,
    String description,
    String relatedPerson,
    String department,
    String status,
    LocalDateTime submittedAt,
    LocalDateTime assignedAt) {

  public static AssignedGrievanceResponse from(
      GrievanceReviewerAssignment assignment) {

    Grievance grievance = assignment.getGrievance();

    return new AssignedGrievanceResponse(
        grievance.getId(),
        grievance.getReferenceNumber(),
        grievance.getStudent().getFullName(),
        grievance.getStudent().getStudentId(),
        grievance.getGrievanceType().name(),
        grievance.getSubject(),
        grievance.getDescription(),
        grievance.getRelatedPerson(),
        grievance.getDepartment(),
        grievance.getStatus().name(),
        grievance.getSubmittedAt(),
        assignment.getAssignedAt());
  }
}
