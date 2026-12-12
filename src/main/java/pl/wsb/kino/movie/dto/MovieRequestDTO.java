package pl.wsb.kino.movie.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import pl.wsb.kino.movie.entity.Genre;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovieRequestDTO {

    @NotBlank
    private String title;
    @NotNull
    @Positive
    private Integer durationMinutes;
    @NotNull
    private Genre genre;
    private LocalDate releaseDate;
}