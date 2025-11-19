package sebicu14.tennis_tournament.Service;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import sebicu14.tennis_tournament.Model.*;
import sebicu14.tennis_tournament.Repository.MatchRepository;
import sebicu14.tennis_tournament.Repository.TournamentRegistrationRepository;
import sebicu14.tennis_tournament.Repository.TournamentRepository;
import sebicu14.tennis_tournament.Repository.UserRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TournamentService {

    @Autowired
    private TournamentRepository tournamentRepository;

    @Autowired
    private TournamentRegistrationRepository registrationRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MatchRepository matchRepository;

    public List<Tournament> getAllTournaments() {
        return tournamentRepository.findAll();
    }

    public List<TournamentRegistration> getAllRegistrations()
    {
        return registrationRepository.findAll().stream().filter(x->x.getAccepted()==0).collect(Collectors.toList());
    }


    @Transactional
    public void delete_registration(Long userId,Long tournamentId)
    {
        registrationRepository.deleteByUserIdAndTournamentId(userId,tournamentId);
    }


    public Tournament getTournamentBySlug(String slug) {
        String name=Tournament.convertSlugToName(slug);
        System.out.println(name);
        Optional<Tournament> tournament= tournamentRepository.findByName(name);
        System.out.println(tournament.get().getName());
        return tournament.get();
    }

    public boolean registerUserToTournament(Long userId, Long tournamentId) {
        Optional<UserEntity> userOpt = userRepository.findById(userId);
        Optional<Tournament> tournamentOpt = tournamentRepository.findById(tournamentId);

        if (userOpt.isEmpty() || tournamentOpt.isEmpty()) {
            return false;
        }

        UserEntity user = userOpt.get();
        Tournament tournament = tournamentOpt.get();

        boolean alreadyRegistered = registrationRepository.existsByUserAndTournament(user, tournament);
        if (alreadyRegistered) {
            return false;
        }

        TournamentRegistration registration = new TournamentRegistration();
        registration.setUser(user);
        registration.setTournament(tournament);

        registrationRepository.save(registration);
        return true;
    }


    //service for creating matches for a given tournament
    public ResponseEntity<?> generateMatches(Long tournamentId)
    {
        List<Match> matches=tournamentRepository.getMatchesByTournament(tournamentId);
        if(!matches.isEmpty())
        {
            return ResponseEntity.ok(matches);
        }

        List<UserEntity> players = tournamentRepository.findPlayersByTournamentIdRegistration(tournamentId);
        System.out.println("Players len:"+ players.size());
        Tournament tournament=tournamentRepository.findById(tournamentId).get();
        matches = new ArrayList<>();
        for (int i = 0; i < players.size()-1; i++) {
            for (int j = i + 1; j < players.size(); j++) {
                Match match = new MatchBuilder()
                        .withTournament(tournament)
                        .withPlayer1(players.get(i))
                        .withPlayer2(players.get(j))
                        .withScore1(0)
                        .withScore2(0)
                        .build();

                matches.add(match);
            }
        }
        matchRepository.saveAll(matches);
        return ResponseEntity.ok(matches);
    }

    public void deleteRegistration(Long id)
    {
        registrationRepository.deleteRegistration(id);
    }

    public void acceptRegistration(Long id) {
        TournamentRegistration reg = registrationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Registration not found"));
        reg.setAccepted(1);
        registrationRepository.save(reg);
    }


}
