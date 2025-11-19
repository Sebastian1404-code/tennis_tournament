package sebicu14.tennis_tournament.Export;

import sebicu14.tennis_tournament.Model.Match;
import java.util.List;

public class MatchExporter {
    private MatchExportStrategy exportStrategy;

    public void setExportStrategy(MatchExportStrategy strategy) {
        this.exportStrategy = strategy;
    }

    public ExportResult exportMatches(List<Match> matches) {
        String content = exportStrategy.export(matches);
        String extension = exportStrategy.getFileExtension();
        return new ExportResult(content, extension);
    }
}
