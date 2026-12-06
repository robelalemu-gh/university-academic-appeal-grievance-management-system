package uaagms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import uaagms.entity.User;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

  // Find a user by email address
  Optional<User> findByEmail(String email);

  // Check whether an email is already registered
  boolean existsByEmail(String email);

  // Check whether a student ID is already registered
  boolean existsByStudentId(String studentId);
}