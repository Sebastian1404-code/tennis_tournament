package sebicu14.tennis_tournament.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import sebicu14.tennis_tournament.Model.Match;
import sebicu14.tennis_tournament.Model.UserEntity;

import java.util.List;

public interface MatchRepository extends JpaRepository<Match, Long> {

    List<Match> findAllByPlayer1IdOrPlayer2Id(Long player1Id, Long player2Id);

    @Query("select m from Match m where m.player2=:u or m.player2=:u")
    List<Match> findAllByPlayer1OrPlayer2(UserEntity u);

    @Query("SELECT m FROM Match m WHERE (m.player1.id = :userId OR m.player2.id = :userId) AND m.score1 IS NOT NULL AND m.score2 IS NOT NULL")
    List<Match> findAllByPlayer1IdOrPlayer2IdAndScoreNotNull(@Param("userId") Long userId, Long id);

    @Query("SELECT m FROM Match m WHERE m.tournament.id= :tournamentId")
    List<Match> findByTournament_Id(Long tournamentId);

    @Query("SELECT m FROM Match m WHERE m.referee.id = :refereeId")
    List<Match> findByRefereeId(@Param("refereeId") Long refereeId);

}

