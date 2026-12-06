
package uaagms.dto;

import java.time.LocalDateTime;

public record AssignmentResponse(
    String referenceNumber,
    String reviewerName,
    String reviewerEmail,
    String status,
    LocalDateTime assignedAt) {
}
