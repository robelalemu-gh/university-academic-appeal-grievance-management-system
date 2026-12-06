
package uaagms.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import uaagms.entity.Grievance;

@Repository
public interface GrievanceRepository
    extends JpaRepository<Grievance, Long> {

  // Get all grievances belonging to one student
  List<Grievance> findByStudent_IdOrderBySubmittedAtDesc(
      Long studentId);

  // Find a grievance using its reference number
  Optional<Grievance> findByReferenceNumber(
      String referenceNumber);

  // Check whether a reference number already exists
  boolean existsByReferenceNumber(
      String referenceNumber);
}
