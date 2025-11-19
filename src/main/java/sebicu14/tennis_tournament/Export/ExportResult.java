package sebicu14.tennis_tournament.Export;

public class ExportResult {
    private final String content;
    private final String fileExtension;

    public ExportResult(String content, String fileExtension) {
        this.content = content;
        this.fileExtension = fileExtension;
    }

    public String getContent() {
        return content;
    }

    public String getFileExtension() {
        return fileExtension;
    }
}