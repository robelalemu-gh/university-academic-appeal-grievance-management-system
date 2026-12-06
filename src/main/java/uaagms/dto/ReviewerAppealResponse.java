
package uaagms.dto;

import java.time.LocalDateTime;

import uaagms.entity.Appeal;
import uaagms.enums.AppealStatus;
import uaagms.enums.AppealType;

public record ReviewerAppealResponse(
    Long id,
    String referenceNumber,
    String studentName,
    String studentId,
    AppealType appealType,
    String courseName,
    String courseCode,
    String explanation,
    AppealStatus status,
    LocalDateTime submittedAt) {
  public static ReviewerAppealResponse from(Appeal appeal) {
    return new ReviewerAppealResponse(
        appeal.getId(),
        appeal.getReferenceNumber(),
        appeal.getStudent().getFullName(),
        appeal.getStudent().getStudentId(),
        appeal.getAppealType(),
        appeal.getCourseName(),
        appeal.getCourseCode(),
        appeal.getExplanation(),
        appeal.getStatus(),
        appeal.getSubmittedAt());
  }
}
