
package uaagms.dto;

import java.time.LocalDateTime;

public record AppealHistoryEventResponse(

    String eventType,
    String actorName,
    String actorRole,
    String action,
    String message,
    LocalDateTime createdAt

) {
}
