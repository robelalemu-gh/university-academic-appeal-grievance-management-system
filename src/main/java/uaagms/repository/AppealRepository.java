
package uaagms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import uaagms.entity.Appeal;
import java.util.List;
import java.util.Optional;

@Repository
public interface AppealRepository extends JpaRepository<Appeal, Long> {

  // Find all appeals belonging to a specific student
  // Newest appeals appear first
  List<Appeal> findByStudent_IdOrderBySubmittedAtDesc(Long studentId);

  // Find an appeal using its unique reference number
  Optional<Appeal> findByReferenceNumber(String referenceNumber);

  // Check whether a reference number already exists
  boolean existsByReferenceNumber(String referenceNumber);
}
