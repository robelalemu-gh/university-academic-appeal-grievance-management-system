
package uaagms.controller;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import uaagms.dto.StudentProfileResponse;
import uaagms.entity.User;
import uaagms.repository.UserRepository;

@RestController
@RequestMapping("/api/student")
public class StudentController {

  private final UserRepository userRepository;

  public StudentController(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  @GetMapping("/me")
  public StudentProfileResponse getMyProfile(
      Authentication authentication) {

    User user = userRepository.findByEmail(
        authentication.getName()).orElseThrow(
            () -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Student account not found"));

    return StudentProfileResponse.from(user);
  }
}
