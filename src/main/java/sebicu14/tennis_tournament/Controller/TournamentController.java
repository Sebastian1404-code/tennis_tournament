package sebicu14.tennis_tournament.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sebicu14.tennis_tournament.Model.Tournament;
import sebicu14.tennis_tournament.Service.TournamentService;

import java.util.List;

@RestController
@RequestMapping("/tournaments")
public class TournamentController {

    private final TournamentService tournamentService;

    @Autowired
    public TournamentController(TournamentService tournamentService) {
        this.tournamentService = tournamentService;
    }

    // Get all tournaments
    @GetMapping
    public ResponseEntity<List<Tournament>> getAllTournaments() {
        List<Tournament> tournaments = tournamentService.getAllTournaments();
        return ResponseEntity.ok(tournaments);
    }

    // Return the tournament by slug
    @GetMapping("/slug/{slug}")
    public ResponseEntity<Tournament> getTournamentBySlug(@PathVariable String slug) {
        Tournament tournament = tournamentService.getTournamentBySlug(slug);
        return ResponseEntity.ok(tournament);
    }



    // Delete a registration from a player
    @DeleteMapping("/unregister/{userId}/{tournamentId}")
    public ResponseEntity<Void> unregisterPlayer(
            @PathVariable Long userId,
            @PathVariable Long tournamentId) {
        tournamentService.delete_registration(userId, tournamentId);
        return ResponseEntity.noContent().build();
    }


    //Creates matches for all players registered
    @PostMapping("/generate-matches/{tournamentId}")
    public ResponseEntity<?> generateMatches(@PathVariable Long tournamentId) {
        return tournamentService.generateMatches(tournamentId);
    }


    // Fetch all registrations
    @GetMapping("/registrations")
    public ResponseEntity<?> getAllRegistrations()
    {
        return ResponseEntity.ok(tournamentService.getAllRegistrations());
    }

    // Delete the registration
    @DeleteMapping("/registrations/{id}")
    public ResponseEntity<?> deleteRegistration(@PathVariable Long id) {
        tournamentService.deleteRegistration(id);
        return ResponseEntity.ok().build();
    }

    // Accept a registration 0->1
    @PutMapping("/registrations/{id}/accept")
    public ResponseEntity<?> acceptRegistration(@PathVariable Long id) {
        tournamentService.acceptRegistration(id);
        return ResponseEntity.ok().build();
    }




}

