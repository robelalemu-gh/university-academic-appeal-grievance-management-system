
package uaagms.dto;

import java.time.LocalDateTime;

import uaagms.entity.Appeal;
import uaagms.enums.AppealStatus;
import uaagms.enums.AppealType;

public record AppealListResponse(

    Long id,

    String referenceNumber,

    AppealType appealType,

    String courseName,

    String courseCode,

    AppealStatus status,

    LocalDateTime submittedAt,

    LocalDateTime updatedAt

) {

  public static AppealListResponse from(Appeal appeal) {

    return new AppealListResponse(
        appeal.getId(),
        appeal.getReferenceNumber(),
        appeal.getAppealType(),
        appeal.getCourseName(),
        appeal.getCourseCode(),
        appeal.getStatus(),
        appeal.getSubmittedAt(),
        appeal.getUpdatedAt());
  }
}
