package sebicu14.tennis_tournament.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sebicu14.tennis_tournament.Model.*;
import sebicu14.tennis_tournament.Repository.MatchRepository;
import sebicu14.tennis_tournament.Repository.TournamentRegistrationRepository;
import sebicu14.tennis_tournament.Repository.TournamentRepository;
import sebicu14.tennis_tournament.Repository.UserRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PlayerService {

    private final UserRepository userRepository;
    private final TournamentRepository tournamentRepository;
    private final MatchRepository matchRepository;
    private final TournamentRegistrationRepository registrationRepository;


    @Autowired
    public PlayerService(UserRepository userRepository,
                         TournamentRepository tournamentRepository,
                         MatchRepository matchRepository, TournamentRegistrationRepository tournamentRegistrationRepository) {
        this.userRepository = userRepository;
        this.tournamentRepository = tournamentRepository;
        this.matchRepository = matchRepository;
        this.registrationRepository=tournamentRegistrationRepository;
    }


    public List<UserEntity> getPlayers()
    {
        return userRepository.findAll().stream().filter(x->x.getRole().name().equals("USER")).collect(Collectors.toList());
    }

    public List<Tournament> getTournamentsUserNotRegistered(Long userId) {
        return registrationRepository.findTournamentsNotRegisteredByUser(userId);
    }
    public String registerToTournament(Long userId, Long tournamentId) {
        Optional<UserEntity> userOpt = userRepository.findById(userId);
        Optional<Tournament> tournamentOpt = tournamentRepository.findById(tournamentId);

        if (userOpt.isEmpty() || tournamentOpt.isEmpty()) {
            return "Invalid user or tournament";
        }

        UserEntity user = userOpt.get();
        Tournament tournament = tournamentOpt.get();

        if (!user.getRole().equals(Role.USER)) {
            return "Only users with PLAYER role can register";
        }

        boolean alreadyRegistered = registrationRepository.existsByUserAndTournament(user, tournament);
        if (alreadyRegistered) {
            return "You are already registered for this tournament.";
        }

        TournamentRegistration registration = new TournamentRegistration();
        registration.setUser(user);
        registration.setTournament(tournament);
        registration.setAccepted(0);
        registrationRepository.save(registration);

        return "Registered to tournament "; //+ tournament.getName();
    }


    public List<TournamentRegistration> getTournamentsUserRegistered(Long userId) {
        return registrationRepository.findTournamentsByUserId(userId);

    }



    public List<Match> getScoredMatchesForPlayer(Long userId) {
        return matchRepository.findAllByPlayer1IdOrPlayer2IdAndScoreNotNull(userId, userId);
    }
}

