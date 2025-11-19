package sebicu14.tennis_tournament.Model;

import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Getter
@Table(uniqueConstraints = {@UniqueConstraint(columnNames = {"user_id", "tournament_id"})})
public class TournamentRegistration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer accepted;
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @ManyToOne
    @JoinColumn(name = "tournament_id", nullable = false)
    private Tournament tournament;

    public void setUser(UserEntity user) {
        this.user=user;
    }

    public void setTournament(Tournament tournament) {
        this.tournament=tournament;
    }

    public void setAccepted(Integer accepted) {
        this.accepted = accepted;
    }
}
