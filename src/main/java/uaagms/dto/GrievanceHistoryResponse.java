
package uaagms.dto;

import uaagms.entity.GrievanceReview;

import java.time.LocalDateTime;

public record GrievanceHistoryResponse(
    Long id,
    String reviewerName,
    String action,
    String comments,
    LocalDateTime createdAt) {

  public static GrievanceHistoryResponse from(
      GrievanceReview review) {

    return new GrievanceHistoryResponse(
        review.getId(),
        review.getReviewer().getFullName(),
        review.getAction(),
        review.getComments(),
        review.getCreatedAt());
  }
}
