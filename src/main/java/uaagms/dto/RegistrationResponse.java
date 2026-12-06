package uaagms.dto;

import uaagms.entity.User;
import uaagms.enums.Role;

import java.time.LocalDateTime;

public record RegistrationResponse(Long id,String fullName,String email,String studentId,Role role,LocalDateTime createdAt){public static RegistrationResponse from(User user){return new RegistrationResponse(user.getId(),user.getFullName(),user.getEmail(),user.getStudentId(),user.getRole(),user.getCreatedAt());}}