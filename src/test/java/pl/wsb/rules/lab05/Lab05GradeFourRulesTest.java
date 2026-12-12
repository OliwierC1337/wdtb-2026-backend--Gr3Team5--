package pl.wsb.rules.lab05;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import pl.wsb.rules.core.Project;
import pl.wsb.rules.core.SinceLab;

/**
 * Reguła LAB 05 na ocenę 4 (stan kodu zespołu): tyle różnych części, ile osób (najwyżej trzy): dodawanie z walidacją,
 * raport P3, zmiana albo usunięcie. W GitHub Actions działa w etapie „Ocena 4”.
 */
@SinceLab(5)
@Tag("ocena4")
@DisplayName("LAB 05 · Dodawanie, raport, zmiana: część na osobę (ocena 4)")
class Lab05GradeFourRulesTest {

    @Test
    @DisplayName("R5.06 Tyle części, ile osób (max 3): POST z walidacją i 201, raport GROUP BY (P3), PUT/PATCH/DELETE")
    void partsForTeam() {
        Lab05Checks.partsForTeam(Lab05Checks.Code.ofProject(), Lab05Checks.teamSize(Project.read("pom.xml")));
    }
}
