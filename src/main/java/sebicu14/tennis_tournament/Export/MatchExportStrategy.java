package sebicu14.tennis_tournament.Export;

import sebicu14.tennis_tournament.Model.Match;

import java.util.List;

public interface MatchExportStrategy {
    String export(List<Match> matches);
    String getFileExtension(); // "txt", "csv"
}
