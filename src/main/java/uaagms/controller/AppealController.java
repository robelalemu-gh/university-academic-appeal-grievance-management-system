
package uaagms.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import uaagms.dto.AppealHistoryEventResponse;
import uaagms.dto.AppealListResponse;
import uaagms.dto.AppealMessageResponse;
import uaagms.dto.AppealSubmissionRequest;
import uaagms.dto.AppealSubmissionResponse;
import uaagms.dto.StudentAppealResponseRequest;
import uaagms.entity.Appeal;
import uaagms.service.AppealHistoryService;
import uaagms.service.AppealMessageService;
import uaagms.service.AppealService;

@RestController
@RequestMapping("/api/appeals")
public class AppealController {

  private final AppealService appealService;
  private final AppealMessageService messageService;
  private final AppealHistoryService historyService;

  public AppealController(
      AppealService appealService,
      AppealMessageService messageService,
      AppealHistoryService historyService) {

    this.appealService = appealService;
    this.messageService = messageService;
    this.historyService = historyService;
  }

  // Submit a new appeal
  @PostMapping
  public ResponseEntity<AppealSubmissionResponse> submitAppeal(
      @Valid @RequestBody AppealSubmissionRequest request,
      Authentication authentication) {

    Appeal appeal = appealService.submitAppeal(
        request,
        authentication.getName());

    AppealSubmissionResponse response = new AppealSubmissionResponse(
        appeal.getId(),
        appeal.getReferenceNumber(),
        appeal.getAppealType(),
        appeal.getCourseName(),
        appeal.getCourseCode(),
        appeal.getStatus(),
        appeal.getSubmittedAt());

    return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(response);
  }

  // Get the current student's appeals
  @GetMapping("/mine")
  public ResponseEntity<List<AppealListResponse>> getMyAppeals(
      Authentication authentication) {

    List<AppealListResponse> appeals = appealService.getMyAppeals(
        authentication.getName());

    return ResponseEntity.ok(appeals);
  }

  // Respond to a request for additional information
  @PostMapping("/{id}/respond")
  public ResponseEntity<AppealMessageResponse> respondToAppeal(
      @PathVariable Long id,
      @Valid @RequestBody StudentAppealResponseRequest request,
      Authentication authentication) {

    AppealMessageResponse response = messageService.submitStudentResponse(
        id,
        request,
        authentication.getName());

    return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(response);
  }

  // Get messages exchanged about an appeal
  @GetMapping("/{id}/messages")
  public ResponseEntity<List<AppealMessageResponse>> getAppealMessages(
      @PathVariable Long id,
      Authentication authentication) {

    List<AppealMessageResponse> messages = messageService.getStudentMessages(
        id,
        authentication.getName());

    return ResponseEntity.ok(messages);
  }

  // Get the complete chronological appeal history
  @GetMapping("/{id}/history")
  public ResponseEntity<List<AppealHistoryEventResponse>> getAppealHistory(
      @PathVariable Long id,
      Authentication authentication) {

    List<AppealHistoryEventResponse> history = historyService.getStudentAppealHistory(
        id,
        authentication.getName());

    return ResponseEntity.ok(history);
  }
}
