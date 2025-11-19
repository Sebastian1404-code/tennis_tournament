package sebicu14.tennis_tournament.Service;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import sebicu14.tennis_tournament.DTO.MatchDetailsDTO;
import sebicu14.tennis_tournament.Export.CsvMatchExportStrategy;
import sebicu14.tennis_tournament.Export.ExportResult;
import sebicu14.tennis_tournament.Export.MatchExporter;
import sebicu14.tennis_tournament.Export.TxtMatchExportStrategy;
import sebicu14.tennis_tournament.Model.Match;
import sebicu14.tennis_tournament.Model.PlayerTournamentDTO;
import sebicu14.tennis_tournament.Model.UserEntity;
import sebicu14.tennis_tournament.Repository.MatchRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import sebicu14.tennis_tournament.Repository.UserRepository;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class MatchService {


    private static final Logger logger = LoggerFactory.getLogger(MatchService.class);




    private final MatchRepository matchRepository;
    private final UserRepository userRepository;


    @Autowired
    public MatchService(MatchRepository matchRepository, UserRepository userRepository) {
        this.matchRepository = matchRepository;
        this.userRepository = userRepository;
    }

    public List<Match> getMatchesByTournamentId(Long tournamentId) {
        List<Match> matches = matchRepository.findByTournament_Id(tournamentId);
        matches.removeIf(match ->
                match.getPlayer1() == null ||
                        match.getPlayer2() == null ||
                        match.getReferee() == null
        );

        return matches;

    }

    public ResponseEntity<?> getAllMatches()
    {
        List<Match> matches=matchRepository.findAll();
        matches.removeIf(match ->
                match.getPlayer1() == null ||
                        match.getPlayer2() == null ||
                        match.getReferee() == null
        );
        return ResponseEntity.ok(matches);

    }

    public List<Match> getMatchesForPlayer(Long userId) {
        return matchRepository.findAllByPlayer1IdOrPlayer2Id(userId, userId);
    }




    // REFEREE
    public List<Match> getMatchesByReferee(Long refereeId) {
        return matchRepository.findByRefereeId(refereeId);
    }

    public Match getMatchScore(Long matchId)
    {
        return matchRepository.findById(matchId)
                .orElseThrow(() -> new RuntimeException("Match not found"));
    }

    @Transactional
    public Match updateScore(Long matchId, Integer score1, Integer score2) {
        Match match = matchRepository.findById(matchId)
                .orElseThrow(() -> new RuntimeException("Match not found"));

        if (score1 == 5) { // Player 1 wins
            match.setScore1(match.getScore1() + 1); // Increment set score for Player 1
        }
        if (score2 == 5) { // Player 2 wins
            match.setScore2(match.getScore2()+ 1); // Increment set score for Player 2
        }

        return matchRepository.save(match);
    }

    public ResponseEntity<Resource> exportMatches(String format, String tournamentId) {
        System.out.println("phase0");
        try {
            List<Match> matches;

            System.out.println("phase1");
            // Add null check and better error handling for tournamentId
            if (tournamentId != null && !tournamentId.isEmpty()) {
                try {
                    Long tournamentIdLong = Long.parseLong(tournamentId);
                    matches = matchRepository.findByTournament_Id(tournamentIdLong);
                    System.out.println("matches len:" + matches.size());
                } catch (NumberFormatException e) {
                    logger.error("Invalid tournament ID format: {}", tournamentId, e);
                    return ResponseEntity.badRequest().build();
                }
            } else {
                matches = matchRepository.findAll();
                System.out.println("matches len:" + matches.size());

            }
            System.out.println("phase2");

            // Check if matches are empty
            if (matches.isEmpty()) {
                logger.warn("No matches found for export");
                // Return empty file rather than error
                matches = new ArrayList<>(); // Empty list but still export
            }

            MatchExporter exporter = new MatchExporter();

            // Select export strategy based on format
            switch (format.toLowerCase()) {
                case "txt":
                    exporter.setExportStrategy(new TxtMatchExportStrategy());
                    break;
                case "csv":
                default:
                    exporter.setExportStrategy(new CsvMatchExportStrategy());
                    break;
            }

            // Export to byte array instead of file
            ExportResult result = exporter.exportMatches(matches);

            // Create ByteArrayResource from the exported content
            ByteArrayResource resource = new ByteArrayResource(result.getContent().getBytes());

            // Build the filename with proper extension
            String filename = "match_export." + result.getFileExtension();

            // Set the appropriate content type based on the format
            MediaType mediaType = format.equalsIgnoreCase("csv")
                    ? MediaType.parseMediaType("text/csv")
                    : MediaType.TEXT_PLAIN;

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + filename)
                    .contentType(mediaType)
                    .contentLength(resource.contentLength())
                    .body(resource);
        } catch (Exception e) {
            // Log detailed error information
            logger.error("Error exporting matches: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    public ResponseEntity<?> updateMatchDetails(Long matchId, MatchDetailsDTO dto)
    {
        Match match = matchRepository.findById(matchId).orElseThrow();
        match.setDate(dto.getDate());
        match.setHour(dto.getTime());
        UserEntity referee = userRepository.findById(dto.getRefereeId())
                .orElseThrow(() -> new RuntimeException("Referee not found"));

        match.setReferee(referee);
        matchRepository.save(match);
        return ResponseEntity.ok("Updated");
    }


    public List<PlayerTournamentDTO> getAllPlayersWithTournaments() {
        List<UserEntity> users = userRepository.findAll().stream().filter(x->x.getRole().name().equals("USER")).toList();
        List<PlayerTournamentDTO> dtos = new ArrayList<>();

        for (UserEntity user : users) {
            Set<String> tournamentNames = new HashSet<>();

            List<Match> matches = matchRepository.findAllByPlayer1OrPlayer2(user);
            for (Match match : matches) {
                tournamentNames.add(match.getTournament().getName());
            }

            dtos.add(new PlayerTournamentDTO(
                    user.getId(),
                    user.getUsername(),
                    user.getEmail(),
                    new ArrayList<>(tournamentNames)
            ));
        }

        return dtos;
    }




}
