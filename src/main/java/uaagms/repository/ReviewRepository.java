
package uaagms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import uaagms.entity.Review;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {

  List<Review> findByAppeal_IdOrderByCreatedAtDesc(Long appealId);
}
