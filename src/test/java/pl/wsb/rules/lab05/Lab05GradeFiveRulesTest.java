package pl.wsb.rules.lab05;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pl.wsb.rules.core.Project;
import pl.wsb.rules.core.SinceLab;

/**
 * Reguły LAB 05 na ocenę 5 (integracja): wspólna obsługa błędów (@RestControllerAdvice, ProblemDetail) i Pull Request
 * każdej osoby scalony przez kogoś innego. W GitHub Actions działają w etapie „Ocena 5” (pełna historia Git).
 * Ocenę 5 można uzyskać na zajęciach albo w domu do terminu (tag lab-5).
 */
@SinceLab(5)
@Tag("ocena5")
@DisplayName("LAB 05 · Integracja: obsługa błędów, Pull Request każdej osoby (ocena 5)")
class Lab05GradeFiveRulesTest {

    @Test
    @DisplayName("R5.07 Wspólna obsługa błędów: @RestControllerAdvice, ProblemDetail, własny wyjątek z serwisu")
    void errorHandler() {
        Lab05Checks.errorHandler(Lab05Checks.Code.ofProject());
    }

    @Test
    @DisplayName("R5.08 Tyle Pull Requestów, ile osób, każdy innego autora, scalony przez inną osobę")
    void pullRequestPerPerson() {
        Lab05Checks.pullRequestPerPerson(TeamMerges.of(Project.projectDir()), Lab05Checks.teamSize(Project.read("pom.xml")));
    }
}
