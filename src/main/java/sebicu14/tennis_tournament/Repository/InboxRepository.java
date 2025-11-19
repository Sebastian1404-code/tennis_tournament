package sebicu14.tennis_tournament.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sebicu14.tennis_tournament.Model.Inbox;

import java.util.List;

public interface InboxRepository extends JpaRepository<Inbox, Long> {
    List<Inbox> findByPlayerId(Long id);
}
