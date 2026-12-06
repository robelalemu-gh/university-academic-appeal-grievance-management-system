
package uaagms.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import uaagms.dto.GrievanceListResponse;
import uaagms.dto.GrievanceSubmissionRequest;
import uaagms.dto.GrievanceSubmissionResponse;
import uaagms.entity.Grievance;
import uaagms.service.GrievanceService;

@RestController
@RequestMapping("/api/grievances")
public class GrievanceController {

  private final GrievanceService grievanceService;

  public GrievanceController(
      GrievanceService grievanceService) {

    this.grievanceService = grievanceService;
  }

  // Submit a new grievance
  @PostMapping
  public ResponseEntity<GrievanceSubmissionResponse> submitGrievance(
      @Valid @RequestBody GrievanceSubmissionRequest request,
      Authentication authentication) {

    Grievance grievance = grievanceService.submitGrievance(
        request,
        authentication.getName());

    GrievanceSubmissionResponse response = new GrievanceSubmissionResponse(
        grievance.getId(),
        grievance.getReferenceNumber(),
        grievance.getGrievanceType(),
        grievance.getSubject(),
        grievance.getStatus(),
        grievance.getSubmittedAt());

    return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(response);
  }

  // Get all grievances belonging to the logged-in student
  @GetMapping("/mine")
  public ResponseEntity<List<GrievanceListResponse>> getMyGrievances(
      Authentication authentication) {

    List<GrievanceListResponse> grievances = grievanceService.getMyGrievances(
        authentication.getName());

    return ResponseEntity.ok(grievances);
  }
}
