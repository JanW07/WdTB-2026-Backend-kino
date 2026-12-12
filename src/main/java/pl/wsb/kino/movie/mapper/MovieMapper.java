package pl.wsb.kino.movie.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pl.wsb.kino.movie.dto.MovieResponseDTO;
import pl.wsb.kino.movie.dto.MovieRequestDTO;
import pl.wsb.kino.movie.entity.Movie;

@Mapper(componentModel = "spring")
public interface MovieMapper {
    MovieResponseDTO toDTO(Movie movie);

    @Mapping(target = "id", ignore = true)
    Movie toEntity(MovieRequestDTO requestDTO);
}