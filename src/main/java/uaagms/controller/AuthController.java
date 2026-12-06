package uaagms.controller;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import uaagms.dto.RegistrationResponse;
import uaagms.dto.StudentRegistrationRequest;
import uaagms.entity.User;
import uaagms.service.UserService;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

  private final UserService userService;

  public AuthController(UserService userService) {
    this.userService = userService;
  }

  @PostMapping("/register")
  public ResponseEntity<?> registerStudent(
      @Valid @RequestBody StudentRegistrationRequest request) {

    try {
      User user = userService.registerStudent(request);

      return ResponseEntity
          .status(HttpStatus.CREATED)
          .body(RegistrationResponse.from(user));

    } catch (IllegalArgumentException exception) {

      return ResponseEntity
          .status(HttpStatus.CONFLICT)
          .body(Map.of("message", exception.getMessage()));
    }
  }
}