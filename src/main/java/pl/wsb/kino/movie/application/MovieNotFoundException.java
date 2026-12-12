package pl.wsb.kino.movie.application;

public class MovieNotFoundException extends RuntimeException {

    public MovieNotFoundException(Long id) {
        super("Movie not found for id: " + id);
    }
}
