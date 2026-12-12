package pl.wsb.kino.hall.web;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.kino.hall.application.HallNotFoundException;

@RestControllerAdvice(basePackageClasses = HallController.class)
public class HallExceptionHandler {

    @ExceptionHandler(HallNotFoundException.class)
    public ProblemDetail notFound(HallNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ProblemDetail dataConflict(DataIntegrityViolationException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT,
                "Cannot change the hall because the operation conflicts with existing data.");
    }
}
