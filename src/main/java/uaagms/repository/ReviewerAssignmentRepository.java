
package uaagms.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import uaagms.entity.ReviewerAssignment;

@Repository
public interface ReviewerAssignmentRepository
    extends JpaRepository<ReviewerAssignment, Long> {

  List<ReviewerAssignment> findByReviewer_IdOrderByAssignedAtDesc(Long reviewerId);

  Optional<ReviewerAssignment> findByAppeal_IdAndReviewer_Id(Long appealId, Long reviewerId);

  boolean existsByAppeal_IdAndReviewer_Id(
      Long appealId, Long reviewerId);
}
