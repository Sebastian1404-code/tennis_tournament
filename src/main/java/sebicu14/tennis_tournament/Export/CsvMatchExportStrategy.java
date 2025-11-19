package sebicu14.tennis_tournament.Export;

import sebicu14.tennis_tournament.Model.Match;
import java.util.List;

public class CsvMatchExportStrategy implements MatchExportStrategy {
    @Override
    public String export(List<Match> matches) {
        StringBuilder sb = new StringBuilder("MatchID,Player1,Player2,Score1,Score2,Referee\n");
        for (Match match : matches) {
            try {
                sb.append(match.getId()).append(",")
                        .append(match.getPlayer1() != null ? match.getPlayer1().getUsername() : "Unknown").append(",")
                        .append(match.getPlayer2() != null ? match.getPlayer2().getUsername() : "Unknown").append(",")
                        .append(match.getScore1() != null ? match.getScore1() : 0).append(",")
                        .append(match.getScore2() != null ? match.getScore2() : 0).append(",")
                        .append(match.getReferee() != null ? match.getReferee().getUsername() : "Unknown").append("\n");

            } catch (Exception e) {
                // Skip this match if it has incomplete data
                continue;
            }
        }
        return sb.toString();
    }

    @Override
    public String getFileExtension() {
        return "csv";
    }
}