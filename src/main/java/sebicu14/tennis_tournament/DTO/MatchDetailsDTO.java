package sebicu14.tennis_tournament.DTO;


import lombok.*;
import sebicu14.tennis_tournament.Model.UserEntity;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Generated
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MatchDetailsDTO {
    private LocalDate date;
    private LocalTime time;
    private Long refereeId;
}

