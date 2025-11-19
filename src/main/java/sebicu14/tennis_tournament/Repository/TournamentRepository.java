package sebicu14.tennis_tournament.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import sebicu14.tennis_tournament.Model.Match;
import sebicu14.tennis_tournament.Model.Tournament;
import sebicu14.tennis_tournament.Model.UserEntity;

import java.util.List;
import java.util.Optional;

@Repository
public interface TournamentRepository extends JpaRepository<Tournament, Long> {

    Optional<Tournament> findByName(String slug);


    @Query("SELECT tr.user FROM Tournament t JOIN TournamentRegistration tr ON tr.tournament=t WHERE t.id=:tournamentId")
    List<UserEntity> findPlayersByTournamentIdRegistration(Long tournamentId);


    @Query("SELECT m from Match m JOIN Tournament t ON t=m.tournament WHERE  t.id=:tournamentId")
    List<Match> getMatchesByTournament(Long tournamentId);


}
