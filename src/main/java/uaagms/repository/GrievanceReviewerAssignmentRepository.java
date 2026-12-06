
package uaagms.repository;

import uaagms.entity.GrievanceReviewerAssignment;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GrievanceReviewerAssignmentRepository
    extends JpaRepository<GrievanceReviewerAssignment, Long> {

  List<GrievanceReviewerAssignment> findByReviewer_IdOrderByAssignedAtDesc(Long reviewerId);

  List<GrievanceReviewerAssignment> findByGrievance_IdOrderByAssignedAtDesc(Long grievanceId);

  Optional<GrievanceReviewerAssignment> findByGrievance_IdAndReviewer_Id(Long grievanceId, Long reviewerId);

  boolean existsByGrievance_IdAndReviewer_Id(
      Long grievanceId,
      Long reviewerId);
}
