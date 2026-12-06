
package uaagms.dto;

import java.time.LocalDateTime;

import uaagms.enums.GrievanceStatus;
import uaagms.enums.GrievanceType;

public record GrievanceSubmissionResponse(

    Long id,

    String referenceNumber,

    GrievanceType grievanceType,

    String subject,

    GrievanceStatus status,

    LocalDateTime submittedAt

) {
}
