
package uaagms.dto;

import java.time.LocalDateTime;

public record GrievanceAssignmentResponse(
    String referenceNumber,
    String grievanceSubject,
    String reviewerName,
    String reviewerEmail,
    String status,
    LocalDateTime assignedAt) {
}
