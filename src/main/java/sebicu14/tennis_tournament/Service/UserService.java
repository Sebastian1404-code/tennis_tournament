package sebicu14.tennis_tournament.Service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;
import sebicu14.tennis_tournament.DTO.UserProfileDTO;
import sebicu14.tennis_tournament.Model.Match;
import sebicu14.tennis_tournament.Model.PlayerTournamentDTO;
import sebicu14.tennis_tournament.Model.Tournament;
import sebicu14.tennis_tournament.Model.UserEntity;
import sebicu14.tennis_tournament.Repository.TournamentRegistrationRepository;
import sebicu14.tennis_tournament.Repository.UserRepository;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TournamentRegistrationRepository tournamentRegistrationRepository;

    public UserProfileDTO getUserProfile(Long userId) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserProfileDTO dto = new UserProfileDTO();
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        return dto;
    }

    public void updateProfile(Long userId, UserProfileDTO newProfile) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setUsername(newProfile.getUsername());
        user.setEmail(newProfile.getEmail());
        userRepository.save(user);
    }

    public ResponseEntity<List<UserEntity>> displayUsers()
    {
        List<UserEntity> users=userRepository.findAll().stream().filter(user -> !user.getRole().name().equals("ADMIN")).toList();
        return ResponseEntity.ok(users);
    }

    public ResponseEntity<String> deleteUser(Long id)
    {
        Optional<UserEntity> userOpt = userRepository.findById(id);
        if (userOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("User not found");
        }

        userRepository.deleteById(id);
        return ResponseEntity.ok("User deleted successfully");
    }


    //Fetch all referees
    public ResponseEntity<List<UserEntity>> fetchReferee()
    {
        List<UserEntity> users=userRepository.findAll().stream().filter(user -> user.getRole().name().equals("REFEREE")).toList();
        return ResponseEntity.ok(users);
    }

    public List<String> filterByTournament(Long tournamentId)
    {
        return userRepository.findUserEntitiesByTournaments(tournamentId);
    }



    // Fetch users for a given tournament

//    public ResponseEntity<List<UserEntity>> fetchPlayersTournament(Long tournamentId)
//    {
//        List<UserEntity> users=tournamentRegistrationRepository.findPlayersByTournamentIdRegistration(tournamentId);
//        return ResponseEntity.ok(users);
//    }




}
