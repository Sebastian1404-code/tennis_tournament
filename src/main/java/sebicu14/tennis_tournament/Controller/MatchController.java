package sebicu14.tennis_tournament.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sebicu14.tennis_tournament.DTO.MatchDetailsDTO;
import sebicu14.tennis_tournament.Model.Match;
import sebicu14.tennis_tournament.Service.MatchService;

import java.util.List;

@RestController
@RequestMapping("/matches")
public class MatchController {

    private final MatchService matchService;

    @Autowired
    public MatchController(MatchService matchService) {
        this.matchService = matchService;
    }



    //Return all the matches for a certain tournament
    @GetMapping("/tournament/{tournamentId}")
    public ResponseEntity<List<Match>> getMatchesByTournament(@PathVariable Long tournamentId) {

        List<Match> matches = matchService.getMatchesByTournamentId(tournamentId);
        return ResponseEntity.ok(matches);
    }

    @GetMapping
    public ResponseEntity<?> getAllMatches()
    {
        return matchService.getAllMatches();
    }

    // Returns the matches of a player
    @GetMapping("/{userId}")
    public ResponseEntity<List<Match>> getMatches(@PathVariable Long userId) {
        return ResponseEntity.ok(matchService
                .getMatchesForPlayer(userId));
    }


    //update datas with admin input

    @PutMapping("/update-match-details/{matchId}")
    public ResponseEntity<?> updateMatchDetails(
            @PathVariable Long matchId,
            @RequestBody MatchDetailsDTO dto
    )
    {
        return matchService.updateMatchDetails(matchId,dto);
    }
}


