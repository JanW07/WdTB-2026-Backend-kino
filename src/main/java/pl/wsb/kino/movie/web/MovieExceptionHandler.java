package pl.wsb.kino.movie.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.kino.movie.application.MovieNotFoundException;

@RestControllerAdvice(basePackageClasses = MovieController.class)
public class MovieExceptionHandler {

    @ExceptionHandler(MovieNotFoundException.class)
    public ProblemDetail notFound(MovieNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }
}
