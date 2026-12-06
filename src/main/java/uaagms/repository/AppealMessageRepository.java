
package uaagms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import uaagms.entity.AppealMessage;

@Repository
public interface AppealMessageRepository
    extends JpaRepository<AppealMessage, Long> {

  List<AppealMessage> findByAppeal_IdOrderByCreatedAtAsc(
      Long appealId);
}
