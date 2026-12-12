package pl.wsb.rules.examples.cafe.booking.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.rules.examples.cafe.booking.application.ReservationNotFoundException;
import pl.wsb.rules.examples.cafe.booking.application.TableTooSmallException;

/** Wyjątki domenowe → odpowiedzi HTTP w formacie ProblemDetail (RFC 9457): status, tytuł, opis. */
@RestControllerAdvice
public class ApiErrors {

    @ExceptionHandler(ReservationNotFoundException.class)
    public ProblemDetail notFound(ReservationNotFoundException e) {
        return problem(HttpStatus.NOT_FOUND, "Nie znaleziono", e);
    }

    @ExceptionHandler(TableTooSmallException.class)
    public ProblemDetail tableTooSmall(TableTooSmallException e) {
        return problem(HttpStatus.CONFLICT, "Za mały stolik", e);
    }

    private static ProblemDetail problem(HttpStatus status, String title, RuntimeException e) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, e.getMessage());
        problem.setTitle(title);
        return problem;
    }
}
