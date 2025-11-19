package sebicu14.tennis_tournament.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import sebicu14.tennis_tournament.DTO.ScoreUpdateRequest;
import sebicu14.tennis_tournament.Model.Match;
import sebicu14.tennis_tournament.Model.Tournament;
import sebicu14.tennis_tournament.Service.MatchService;
import sebicu14.tennis_tournament.Service.UserService;

import java.util.List;

@Controller
@RequestMapping("/referee")
public class RefereeController {

    @Autowired
    private final MatchService matchService;

    @Autowired
    private final UserService userService;

    public RefereeController(MatchService matchService, UserService userService) {
        this.matchService = matchService;
        this.userService = userService;
    }


    // Retrieve all the matches for a certain referee
    @GetMapping("/matches/{refereeId}")
    public ResponseEntity<List<Match>> getMatchesByReferee(@PathVariable Long refereeId) {
        List<Match> matches = matchService.getMatchesByReferee(refereeId);
        return ResponseEntity.ok(matches);
    }


    // Retrieve a match by ID
    @GetMapping("matches/score/{matchId}")
    public ResponseEntity<Match> getMatchScore(@PathVariable Long matchId) {
        return ResponseEntity.ok(matchService.getMatchScore(matchId));
    }


    // Update a match with a given score
    @PutMapping("/matches/{matchId}/update-score")
    public ResponseEntity<?> updateScore(@PathVariable Long matchId, @RequestBody ScoreUpdateRequest updateRequest) {

        Match updated = matchService.updateScore(matchId, updateRequest.getGameScore1(), updateRequest.getGameScore2());
        return ResponseEntity.ok(updated);
    }



    @GetMapping("/filter")
    public ResponseEntity<?> getPlayersWithTournaments() {
        return ResponseEntity.ok(matchService.getAllPlayersWithTournaments());
    }




}
