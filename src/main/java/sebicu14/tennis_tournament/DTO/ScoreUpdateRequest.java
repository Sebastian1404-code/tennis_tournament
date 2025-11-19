package sebicu14.tennis_tournament.DTO;


import jakarta.persistence.Entity;
import lombok.*;

@Getter
@Setter
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ScoreUpdateRequest {
    private Integer gameScore1;
    private Integer gameScore2;

}
