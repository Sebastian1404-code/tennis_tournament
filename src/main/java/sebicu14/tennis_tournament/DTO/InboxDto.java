package sebicu14.tennis_tournament.DTO;

import lombok.Getter;

@Getter
public class InboxDto {
    // Getters and Setters
    private String message;
    private Integer playerId;

    public void setMessage(String message) {
        this.message = message;
    }

    public void setPlayerId(Integer playerId) {
        this.playerId = playerId;
    }
}