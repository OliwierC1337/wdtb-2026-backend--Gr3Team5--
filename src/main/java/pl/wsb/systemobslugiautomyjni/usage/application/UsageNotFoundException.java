package pl.wsb.systemobslugiautomyjni.usage.application;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/** Nie ma zużycia o podanym id: odpowiedź 404. */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class UsageNotFoundException extends RuntimeException {

    public UsageNotFoundException(Long id) {
        super("Nie ma zużycia o id " + id);
    }
}
