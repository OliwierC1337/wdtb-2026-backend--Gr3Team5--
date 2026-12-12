package pl.wsb.rules.lab05;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pl.wsb.rules.core.Project;
import pl.wsb.rules.core.SinceLab;

/**
 * Reguły LAB 05 na ocenę 3 (stan kodu zespołu): serwis w warstwie application, wstrzykiwanie przez konstruktor,
 * kontrolery REST w warstwie web z GET listy, GET po id i co najmniej jednym GET na osobę, DTO zamiast encji,
 * kontroler bez bezpośredniego dostępu do repozytoriów.
 */
@SinceLab(5)
@DisplayName("LAB 05 · Serwis i kontroler REST (ocena 3)")
class Lab05ProjectRulesTest {

    @Test
    @DisplayName("R5.01 Serwis @Service w pakiecie <moduł>.application korzysta z repozytorium")
    void serviceUsesRepository() {
        Lab05Checks.serviceUsesRepository(Lab05Checks.Code.ofProject());
    }

    @Test
    @DisplayName("R5.02 Zależności przez konstruktor: bez @Autowired na polach")
    void constructorInjection() {
        Lab05Checks.constructorInjection(Lab05Checks.Code.ofProject());
    }

    @Test
    @DisplayName("R5.03 Kontrolery w pakiecie <moduł>.web: GET listy, GET po id, co najmniej tyle GET, ile osób")
    void controllersWithReads() {
        Lab05Checks.Code code = Lab05Checks.Code.ofProject();
        Lab05Checks.controllerWithReads(code);
        Lab05Checks.getPerPerson(code, Lab05Checks.teamSize(Project.read("pom.xml")));
    }

    @Test
    @DisplayName("R5.04 API bez encji: kontroler przyjmuje i zwraca klasy DTO")
    void controllersUseDtos() {
        Lab05Checks.controllersUseDtos(Lab05Checks.Code.ofProject());
    }

    @Test
    @DisplayName("R5.05 Warstwy: kontroler woła serwis, nie repozytorium")
    void webDoesNotUseRepositories() {
        Lab05Checks.webDoesNotUseRepositories(Lab05Checks.Code.ofProject());
    }
}
