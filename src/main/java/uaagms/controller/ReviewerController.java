
package uaagms.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import uaagms.dto.ReviewRequest;
import uaagms.dto.ReviewerAppealResponse;
import uaagms.service.ReviewService;

@RestController
@RequestMapping("/api/reviewer")
public class ReviewerController {

  private final ReviewService reviewService;

  public ReviewerController(ReviewService reviewService) {
    this.reviewService = reviewService;
  }

  @GetMapping("/assigned")
  public ResponseEntity<List<ReviewerAppealResponse>> getAssignedAppeals(
      Authentication authentication) {

    List<ReviewerAppealResponse> appeals = reviewService.getAssignedAppeals(authentication.getName());

    return ResponseEntity.ok(appeals);
  }

  @PostMapping("/appeals/{id}/decision")
  public ResponseEntity<Void> submitDecision(
      @PathVariable Long id,
      @Valid @RequestBody ReviewRequest request,
      Authentication authentication) {

    reviewService.submitDecision(
        id,
        request,
        authentication.getName());

    return ResponseEntity.noContent().build();
  }
}
