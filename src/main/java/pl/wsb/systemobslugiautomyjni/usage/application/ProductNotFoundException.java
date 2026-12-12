package pl.wsb.systemobslugiautomyjni.usage.application;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/** Nie ma środka o podanym id (przy dodawaniu albo zmianie zużycia): odpowiedź 404. */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(Long id) {
        super("Nie ma środka o id " + id);
    }
}
