package pl.wsb.kino.hall.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HallResponseDTO {

    private Long id;
    private String name;
    private Integer hallNumber;
    private Integer rows;
    private Integer seatsPerRow;
}
