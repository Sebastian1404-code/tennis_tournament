package sebicu14.tennis_tournament.Export;

import sebicu14.tennis_tournament.Model.Match;
import java.util.List;

public class TxtMatchExportStrategy implements MatchExportStrategy {
    @Override
    public String export(List<Match> matches) {
        System.out.println("txt");
        StringBuilder sb = new StringBuilder();
        for (Match match : matches) {
            sb.append("Match ID: ").append(match.getId()).append("\n")
                    .append("Players: ").append(match.getPlayer1().getUsername())
                    .append(" vs ").append(match.getPlayer2().getUsername()).append("\n")
                    .append("Score: ").append(match.getScore1()).append(" - ").append(match.getScore2()).append("\n")
                    .append("Referee: ").append(match.getReferee().getUsername()).append("\n")
                    .append("------------\n");
        }
        return sb.toString();
    }

    @Override
    public String getFileExtension() {
        return "txt";
    }
}