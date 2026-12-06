
package uaagms.dto;

import java.time.LocalDateTime;

import uaagms.entity.AppealMessage;

public record AppealMessageResponse(
    Long id,
    String senderName,
    String senderRole,
    String message,
    LocalDateTime createdAt) {
  public static AppealMessageResponse from(AppealMessage item) {
    return new AppealMessageResponse(
        item.getId(),
        item.getSender().getFullName(),
        item.getSender().getRole().name(),
        item.getMessage(),
        item.getCreatedAt());
  }
}
