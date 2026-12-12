package pl.wsb.kino.hall.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HallRequestDTO {

    @NotBlank
    @Size(max = 40)
    private String name;
    @NotNull
    @Positive
    private Integer hallNumber;
    @NotNull
    @Positive
    private Integer rows;
    @NotNull
    @Positive
    private Integer seatsPerRow;
}
