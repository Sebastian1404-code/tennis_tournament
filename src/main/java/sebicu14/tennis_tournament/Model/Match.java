package sebicu14.tennis_tournament.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Getter
@Setter
@Table(name = "match")
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;
    private LocalTime hour;
    private Integer score1;
    private Integer score2;

    @ManyToOne
    @JoinColumn(name = "player1", referencedColumnName = "id")
    private UserEntity player1;

    @ManyToOne
    @JoinColumn(name = "player2", referencedColumnName = "id")
    private UserEntity player2;

    @ManyToOne
    @JoinColumn(name = "referee_id", referencedColumnName = "id")
    private UserEntity referee;

    @ManyToOne
    @JoinColumn(name = "tournament_id", referencedColumnName = "id")
    private Tournament tournament;


}
