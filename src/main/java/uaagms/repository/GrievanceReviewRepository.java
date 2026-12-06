
package uaagms.repository;

import uaagms.entity.GrievanceReview;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GrievanceReviewRepository
    extends JpaRepository<GrievanceReview, Long> {

  List<GrievanceReview> findByGrievance_IdOrderByCreatedAtAsc(Long grievanceId);
}
