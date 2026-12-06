package uaagms.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import uaagms.dto.StudentRegistrationRequest;
import uaagms.entity.User;
import uaagms.enums.Role;
import uaagms.repository.UserRepository;

@Service
public class UserService {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;

  public UserService(
      UserRepository userRepository,
      PasswordEncoder passwordEncoder) {

    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
  }

  @Transactional
  public User registerStudent(StudentRegistrationRequest request) {

    String email = request.getEmail().trim().toLowerCase();
    String studentId = request.getStudentId().trim();

    if (userRepository.existsByEmail(email)) {
      throw new IllegalArgumentException(
          "An account with this email already exists");
    }

    if (userRepository.existsByStudentId(studentId)) {
      throw new IllegalArgumentException(
          "This student ID is already registered");
    }

    User user = new User();

    user.setFullName(request.getFullName().trim());
    user.setEmail(email);
    user.setStudentId(studentId);
    user.setPasswordHash(
        passwordEncoder.encode(request.getPassword()));
    user.setRole(Role.STUDENT);
    user.setEnabled(true);

    return userRepository.save(user);
  }
}