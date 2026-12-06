
package uaagms.controller;

import uaagms.dto.AssignedGrievanceResponse;
import uaagms.dto.GrievanceReviewRequest;
import uaagms.enums.GrievanceStatus;
import uaagms.service.GrievanceDecisionService;
import uaagms.service.GrievanceReviewService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reviewer/grievances")
public class GrievanceReviewerController {

  private final GrievanceReviewService reviewService;
  private final GrievanceDecisionService decisionService;

  public GrievanceReviewerController(
      GrievanceReviewService reviewService,
      GrievanceDecisionService decisionService) {

    this.reviewService = reviewService;
    this.decisionService = decisionService;
  }

  // View grievances assigned to the logged-in reviewer
  @GetMapping("/assigned")
  public List<AssignedGrievanceResponse> getAssignedGrievances(
      Authentication authentication) {

    String reviewerEmail = authentication.getName();

    return reviewService.getAssignedGrievances(reviewerEmail);
  }

  // Submit a grievance review decision
  @PostMapping("/{grievanceId}/decision")
  public ResponseEntity<Map<String, Object>> submitDecision(
      @PathVariable Long grievanceId,
      @Valid @RequestBody GrievanceReviewRequest request,
      Authentication authentication) {

    String reviewerEmail = authentication.getName();

    GrievanceStatus newStatus = decisionService.submitDecision(
        grievanceId,
        request,
        reviewerEmail);

    return ResponseEntity.ok(
        Map.of(
            "message", "Grievance review decision submitted successfully.",
            "grievanceId", grievanceId,
            "status", newStatus.name()));
  }
}
