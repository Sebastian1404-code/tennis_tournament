package sebicu14.tennis_tournament.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Repository;
import sebicu14.tennis_tournament.Model.Tournament;
import sebicu14.tennis_tournament.Model.UserEntity;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);

    Optional<UserEntity> findByUsername(String username);

    List<UserEntity> findByUsernameContainingIgnoreCase(String username);


    @Query("select distinct u.username from UserEntity u JOIN Match m on m.player1=u or m.player2=u where m.tournament.id=:tournamentId")
    List<String> findUserEntitiesByTournaments(Long tournamentId);




}
