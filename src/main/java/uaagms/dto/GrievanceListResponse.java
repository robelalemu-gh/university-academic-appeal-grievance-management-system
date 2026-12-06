
package uaagms.dto;

import java.time.LocalDateTime;

import uaagms.entity.Grievance;
import uaagms.enums.GrievanceStatus;
import uaagms.enums.GrievanceType;

public record GrievanceListResponse(

    Long id,

    String referenceNumber,

    GrievanceType grievanceType,

    String subject,

    GrievanceStatus status,

    LocalDateTime submittedAt,

    LocalDateTime updatedAt

) {

  public static GrievanceListResponse from(Grievance grievance) {

    return new GrievanceListResponse(
        grievance.getId(),
        grievance.getReferenceNumber(),
        grievance.getGrievanceType(),
        grievance.getSubject(),
        grievance.getStatus(),
        grievance.getSubmittedAt(),
        grievance.getUpdatedAt());
  }
}
