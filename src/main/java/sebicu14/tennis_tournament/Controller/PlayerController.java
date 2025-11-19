package sebicu14.tennis_tournament.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sebicu14.tennis_tournament.DTO.InboxDto;
import sebicu14.tennis_tournament.DTO.UserProfileDTO;
import sebicu14.tennis_tournament.Model.Inbox;
import sebicu14.tennis_tournament.Model.Tournament;
import sebicu14.tennis_tournament.Model.UserEntity;
import sebicu14.tennis_tournament.Repository.InboxRepository;
import sebicu14.tennis_tournament.Service.PlayerService;
import sebicu14.tennis_tournament.Model.Match;
import sebicu14.tennis_tournament.Service.UserService;

import java.util.List;

@RestController
@RequestMapping("/player")
public class PlayerController {


    @Autowired
    private final PlayerService playerService;

    @Autowired
    private final UserService userService;

    @Autowired
    private final InboxRepository inboxRepository;

    @Autowired
    public PlayerController(PlayerService playerService, UserService userService, InboxRepository inboxRepository) {
        this.playerService = playerService;
        this.userService = userService;
        this.inboxRepository = inboxRepository;
    }



    @GetMapping
    public ResponseEntity<?> getPlayers()
    {
        return ResponseEntity.ok(playerService.getPlayers());
    }


    // Show the unregistered tournaments for a certain player
    @GetMapping("/tournaments/not-registered/{userId}")
    public ResponseEntity<List<Tournament>> getTournamentsUserNotRegistered(@PathVariable Long userId) {
        List<Tournament> tournaments = playerService.getTournamentsUserNotRegistered(userId);
        System.out.println(tournaments.size());
        return ResponseEntity.ok(tournaments);
    }

    // A player registered to a certain tournament
    @PostMapping("/register/{userId}/tournament/{tournamentId}")
    public ResponseEntity<String> registerToTournament(@PathVariable Long userId,
                                                       @PathVariable Long tournamentId) {
        String response = playerService.registerToTournament(userId, tournamentId);
        return ResponseEntity.ok(response);
    }



    // Show all the tournaments a player registered to
    @GetMapping("/tournaments/{userId}")
    public ResponseEntity<?> getTournamentsUserRegistered(@PathVariable Long userId) {
        return ResponseEntity.ok(playerService.getTournamentsUserRegistered(userId));
    }




    @GetMapping("/scores/{userId}")
    public ResponseEntity<List<Match>> getScores(@PathVariable Long userId) {
        return ResponseEntity.ok(playerService.getScoredMatchesForPlayer(userId));
    }


    // update profile

    @GetMapping("/profile/{id}")
    public ResponseEntity<UserProfileDTO> getProfile(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserProfile(id));
    }

    @PutMapping("/profile/{id}")
    public ResponseEntity<String> updateProfile(@PathVariable Long id, @RequestBody UserProfileDTO dto) {
        userService.updateProfile(id, dto);
        return ResponseEntity.ok("Profile updated successfully.");
    }


    @GetMapping("/referees")
    public ResponseEntity<List<UserEntity>> getAllReferees() {
        return userService.fetchReferee();
    }

    @PostMapping("/inbox")
    public ResponseEntity<String> createInboxMessage(@RequestBody InboxDto inboxDto) {
        Inbox inbox = new Inbox(inboxDto.getMessage(), inboxDto.getPlayerId());
        inboxRepository.save(inbox);
        return ResponseEntity.ok("Message sent to inbox");
    }

    @GetMapping("/inbox/{playerId}/messages")
    public ResponseEntity<List<Inbox>> getInboxForPlayer(@PathVariable Long playerId) {
        List<Inbox> messages = inboxRepository.findByPlayerId(playerId);
        return ResponseEntity.ok(messages);
    }


}
