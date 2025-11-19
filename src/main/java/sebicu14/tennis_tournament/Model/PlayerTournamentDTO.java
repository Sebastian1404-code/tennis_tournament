package sebicu14.tennis_tournament.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Data
@Getter
@Setter
@AllArgsConstructor
public class PlayerTournamentDTO {
    private Long id;
    private String username;
    private String email;
    private List<String> tournamentNames;
}
