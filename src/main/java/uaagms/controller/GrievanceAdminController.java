
package uaagms.controller;

import uaagms.dto.GrievanceAssignmentRequest;
import uaagms.dto.GrievanceAssignmentResponse;
import uaagms.service.GrievanceAssignmentService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/grievances")
public class GrievanceAdminController {

  private final GrievanceAssignmentService assignmentService;

  public GrievanceAdminController(
      GrievanceAssignmentService assignmentService) {
    this.assignmentService = assignmentService;
  }

  @PostMapping("/assign")
  public ResponseEntity<GrievanceAssignmentResponse> assignGrievance(
      @Valid @RequestBody GrievanceAssignmentRequest request) {

    GrievanceAssignmentResponse response = assignmentService.assignGrievance(request);

    return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(response);
  }
}
