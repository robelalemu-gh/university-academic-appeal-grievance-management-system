
package uaagms.dto;

import java.time.LocalDateTime;

import uaagms.enums.AppealStatus;
import uaagms.enums.AppealType;

public record AppealSubmissionResponse(
    Long id,
    String referenceNumber,
    AppealType appealType,
    String courseName,
    String courseCode,
    AppealStatus status,
    LocalDateTime submittedAt) {
}
