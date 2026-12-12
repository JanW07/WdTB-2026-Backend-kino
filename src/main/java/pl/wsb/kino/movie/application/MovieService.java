    package pl.wsb.kino.movie.application;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.kino.movie.dto.MovieRequestDTO;
import pl.wsb.kino.movie.dto.MovieResponseDTO;
import pl.wsb.kino.movie.entity.Movie;
import pl.wsb.kino.movie.mapper.MovieMapper;
import pl.wsb.kino.movie.repository.MovieRepository;

import java.util.List;

@Service
public class MovieService {

    @Autowired private MovieRepository movies;
    @Autowired private MovieMapper mapper;

    @Transactional(readOnly = true)
    public List<MovieResponseDTO> findAll() {
        return movies.findAll().stream().map(mapper::toDTO).toList();
    }

    @Transactional(readOnly = true)
    public MovieResponseDTO findById(Long id) {
        return movies.findById(id)
                .map(mapper::toDTO)
                .orElseThrow(() -> new MovieNotFoundException(id));
    }

    @Transactional
    public MovieResponseDTO create(MovieRequestDTO request) {
        Movie saved = movies.save(mapper.toEntity(request));
        return mapper.toDTO(saved);
    }

    @Transactional
    public void delete(Long id) {
        if (!movies.existsById(id)) {
            throw new MovieNotFoundException(id);
        }
        movies.deleteById(id);
    }
}
