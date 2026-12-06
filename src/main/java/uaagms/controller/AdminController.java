
package uaagms.controller;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import uaagms.dto.AssignmentRequest;
import uaagms.dto.AssignmentResponse;
import uaagms.service.AssignmentService;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

  private final AssignmentService assignmentService;

  public AdminController(AssignmentService assignmentService) {
    this.assignmentService = assignmentService;
  }

  @PostMapping("/assign-appeal")
  public ResponseEntity<AssignmentResponse> assignAppeal(
      @Valid @RequestBody AssignmentRequest request) {

    AssignmentResponse response = assignmentService.assignAppeal(request);

    return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(response);
  }
}
