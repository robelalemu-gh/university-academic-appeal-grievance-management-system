
package uaagms.dto;

import uaagms.entity.User;
import uaagms.enums.Role;

public record StudentProfileResponse(
    Long id,
    String fullName,
    String email,
    String studentId,
    Role role) {
  public static StudentProfileResponse from(User user) {
    return new StudentProfileResponse(
        user.getId(),
        user.getFullName(),
        user.getEmail(),
        user.getStudentId(),
        user.getRole());
  }
}
