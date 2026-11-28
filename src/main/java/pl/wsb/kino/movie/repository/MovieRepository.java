package pl.wsb.kino.movie.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.kino.movie.entity.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {
}
