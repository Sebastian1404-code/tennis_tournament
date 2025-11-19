package sebicu14.tennis_tournament.Model;

import jakarta.persistence.*;
import lombok.Getter;

@Getter
@Entity
@Table(name = "inbox")
public class Inbox {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String message;

    @Column(name = "player_id", nullable = false)
    private Integer playerId;

    // Constructors
    public Inbox() {
    }

    public Inbox(String message, Integer playerId) {
        this.message = message;
        this.playerId = playerId;
    }

    // Getters and Setters

    public void setId(Integer id) {
        this.id = id;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setPlayerId(Integer playerId) {
        this.playerId = playerId;
    }
}
