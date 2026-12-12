package pl.wsb.rules.examples.created.grade.web;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** POST zwracający 201 przez @ResponseStatus(HttpStatus.CREATED), bez nagłówka Location. */
@RestController
public class GradeController {

    @PostMapping("/api/grades")
    @ResponseStatus(HttpStatus.CREATED)
    public Integer add(@Valid @RequestBody NewGradeRequest request) {
        return request.getValue();
    }
}
