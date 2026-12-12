package pl.wsb.rules.examples.created.grade.web;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/** DTO żądania z walidacją (autotest R5.06: wariant z @ResponseStatus(HttpStatus.CREATED)). */
public class NewGradeRequest {

    @NotNull
    @Min(1)
    @Max(6)
    private Integer value;

    public Integer getValue() {
        return value;
    }

    public void setValue(Integer value) {
        this.value = value;
    }
}
