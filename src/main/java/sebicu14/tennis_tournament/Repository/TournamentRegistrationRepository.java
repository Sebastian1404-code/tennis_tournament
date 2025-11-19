package sebicu14.tennis_tournament.Repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import sebicu14.tennis_tournament.Model.Tournament;
import sebicu14.tennis_tournament.Model.TournamentRegistration;
import sebicu14.tennis_tournament.Model.UserEntity;

import java.util.List;

public interface TournamentRegistrationRepository extends JpaRepository<TournamentRegistration,Long> {
    boolean existsByUserAndTournament(UserEntity user, Tournament tournament);


    List<TournamentRegistration> findByTournament(Tournament tournament);

    @Query("SELECT t FROM Tournament t WHERE t.id NOT IN (" +
            "SELECT tr.tournament.id FROM TournamentRegistration tr WHERE tr.user.id = :userId)")
    List<Tournament> findTournamentsNotRegisteredByUser(@Param("userId") Long userId);

    @Query("SELECT tr FROM TournamentRegistration tr WHERE tr.user.id = :userId")
    List<TournamentRegistration> findTournamentsByUserId(Long userId);


    void deleteByUserIdAndTournamentId(Long userId, Long tournamentId);


    @Modifying
    @Transactional
    @Query("delete from TournamentRegistration tr where tr.id = :id")
    void deleteRegistration(@Param("id") Long id);

}
