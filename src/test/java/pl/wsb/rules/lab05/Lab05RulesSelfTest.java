package pl.wsb.rules.lab05;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import pl.wsb.rules.core.SinceLab;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Autotest reguł LAB 05 (nie dotyczy projektu zespołu): reguły przechodzą dla przykładu kawiarni
 * ({@code pl.wsb.rules.examples.cafe}: serwis, kontroler, DTO, obsługa błędów, usuwanie)
 * i wskazują błędy w celowo złym przykładzie ({@code pl.wsb.rules.examples.broken.shop.OrderController}).
 */
@SinceLab(5)
@DisplayName("Autotest reguł LAB 05 · przykład kawiarni")
class Lab05RulesSelfTest {

    private static final String CAFE = "pl.wsb.rules.examples.cafe";
    private static final String BROKEN = "pl.wsb.rules.examples.broken";
    private static final String NOTHING = "pl.wsb.rules.examples.nothing";

    @Test
    @DisplayName("Przykład kawiarni spełnia reguły R5.01–R5.07")
    void cafeSatisfiesAllRules() {
        Lab05Checks.Code cafe = Lab05Checks.Code.of(CAFE);
        assertThatCode(() -> {
            Lab05Checks.serviceUsesRepository(cafe);
            Lab05Checks.constructorInjection(cafe);
            Lab05Checks.controllerWithReads(cafe);
            Lab05Checks.getPerPerson(cafe, 3);
            Lab05Checks.controllersUseDtos(cafe);
            Lab05Checks.webDoesNotUseRepositories(cafe);
            Lab05Checks.partsForTeam(cafe, 3);
            Lab05Checks.errorHandler(cafe);
        }).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("Celowo błędny kontroler jest wskazywany z czytelnym komunikatem")
    void brokenControllerIsRejected() {
        Lab05Checks.Code broken = Lab05Checks.Code.of(BROKEN);
        assertThatThrownBy(() -> Lab05Checks.serviceUsesRepository(broken)).hasMessageContaining("Brak serwisu");
        assertThatThrownBy(() -> Lab05Checks.constructorInjection(broken)).hasMessageContaining("OrderController.orders");
        assertThatThrownBy(() -> Lab05Checks.controllerWithReads(broken)).hasMessageContaining("OrderController")
                .hasMessageContaining("<moduł>.web");
        assertThatThrownBy(() -> Lab05Checks.controllersUseDtos(broken)).hasMessageContaining("OrderController.all zwraca Order")
                .hasMessageContaining("OrderController.create przyjmuje Order");
        assertThatThrownBy(() -> Lab05Checks.webDoesNotUseRepositories(broken)).hasMessageContaining("OrderController → OrderRepository");
        assertThatThrownBy(() -> Lab05Checks.validatedPost(broken)).hasMessageContaining("@Valid przy @RequestBody")
                .hasMessageContaining("ResponseEntity.created");
        assertThatThrownBy(() -> Lab05Checks.problemDetailHandler(broken)).hasMessageContaining("ProblemDetail");
        assertThatThrownBy(() -> Lab05Checks.reportEndpoint(broken)).hasMessageContaining("endpoint raportowy");
        assertThatThrownBy(() -> Lab05Checks.domainExceptionHandled(broken)).hasMessageContaining("Wymagany własny wyjątek");
        assertThatThrownBy(() -> Lab05Checks.changeEndpoint(broken)).hasMessageContaining("@DeleteMapping");
        assertThatThrownBy(() -> Lab05Checks.partsForTeam(broken, 3)).hasMessageContaining("co najmniej 3 z trzech części")
                .hasMessageContaining("@Valid przy @RequestBody").hasMessageContaining("@DeleteMapping");
        assertThatThrownBy(() -> Lab05Checks.errorHandler(broken)).hasMessageContaining("ProblemDetail");
    }

    @Test
    @DisplayName("Projekt bez kontrolerów i serwisów: komunikaty mówią, czego brakuje")
    void emptyProject() {
        Lab05Checks.Code nothing = Lab05Checks.Code.of(NOTHING);
        assertThatThrownBy(() -> Lab05Checks.controllerWithReads(nothing)).hasMessageContaining("dwie metody GET");
        assertThatThrownBy(() -> Lab05Checks.controllersUseDtos(nothing)).hasMessageContaining("klasy DTO");
        assertThatThrownBy(() -> Lab05Checks.validatedPost(nothing)).hasMessageContaining("Nie ma żadnej metody POST");
        assertThatCode(() -> Lab05Checks.constructorInjection(nothing)).doesNotThrowAnyException();
    }

    @Test
    @DisplayName("Liczba osób z wersji projektu w pom.xml")
    void getPerPersonCountsTeam() {
        Lab05Checks.Code cafe = Lab05Checks.Code.of(CAFE);
        assertThatThrownBy(() -> Lab05Checks.getPerPerson(cafe, 4))
                .hasMessageContaining("co najmniej 4 metod GET").hasMessageContaining("a jest 3");
    }

    @Test
    @DisplayName("R5.07: ProblemDetail z metody pomocniczej zwracany w ResponseEntity<Object> też się liczy")
    void problemDetailInsideResponseEntity() {
        Lab05Checks.problemDetailHandler(Lab05Checks.Code.of("pl.wsb.rules.examples.advice"));
    }

    @Test
    @DisplayName("R5.06: raport przez interfejs fasady innego modułu i jego implementację też się liczy")
    void reportThroughFacade() {
        Lab05Checks.reportEndpoint(Lab05Checks.Code.of("pl.wsb.rules.examples.facade"));
    }

    @Test
    @DisplayName("R5.06: POST z @ResponseStatus(HttpStatus.CREATED) zamiast ResponseEntity.created też się liczy")
    void postWithResponseStatusCreated() {
        Lab05Checks.validatedPost(Lab05Checks.Code.of("pl.wsb.rules.examples.created"));
    }

    @Test
    @DisplayName("R5.06: liczba części zależy od liczby osób (jedna osoba: jedna część, trzy osoby: trzy)")
    void partsDependOnTeamSize() {
        Lab05Checks.Code onlyPost = Lab05Checks.Code.of("pl.wsb.rules.examples.created");
        assertThatCode(() -> Lab05Checks.partsForTeam(onlyPost, 1)).doesNotThrowAnyException();
        assertThatThrownBy(() -> Lab05Checks.partsForTeam(onlyPost, 2)).hasMessageContaining("co najmniej 2 z trzech części")
                .hasMessageContaining("raport z pytania P3");
    }

    @Test
    void teamSizeFromPom() {
        assertThat(Lab05Checks.teamSize("<parent><version>3.5.14</version></parent><version>1.0.0-112995-113031-107433</version>")).isEqualTo(3);
        assertThat(Lab05Checks.teamSize("<version>1.0.0-112995</version>")).isEqualTo(1);
        // szablon bez numerów indeksów: traktujemy jak zespół, reguła wymaga scalenia przez inną osobę
        assertThat(Lab05Checks.teamSize("<version>1.0.0-SNAPSHOT</version>")).isEqualTo(2);
    }

    @Test
    @DisplayName("R5.08: Pull Request każdej osoby scalony przez kogoś innego; scalenie przez autora się nie liczy")
    void pullRequestPerPerson(@TempDir Path dir) throws IOException, InterruptedException {
        git(dir, "init", "-q", "-b", "main");
        commitFile(dir, "Ola", "ola@example.com", "README.md");
        assertThatThrownBy(() -> Lab05Checks.pullRequestPerPerson(TeamMerges.of(dir), 3))
                .hasMessageContaining("żadna zmiana nie trafiła do main przez Pull Request");

        // Ola scala własną gałąź: nie liczy się
        pullRequest(dir, 1, "Ola", "Ola", "ola-get");
        assertThatThrownBy(() -> Lab05Checks.pullRequestPerPerson(TeamMerges.of(dir), 3))
                .hasMessageContaining("Scalone przez inną osobę: 0").hasMessageContaining("Merge pull request #1");
        // zespół jednoosobowy: wystarczy scalony Pull Request
        assertThatCode(() -> Lab05Checks.pullRequestPerPerson(TeamMerges.of(dir), 1)).doesNotThrowAnyException();

        // Kuba scala dwa Pull Requesty Oli: dwa scalenia, ale jedna autorka
        pullRequest(dir, 2, "Ola", "Kuba", "ola-post");
        pullRequest(dir, 3, "Ola", "Kuba", "ola-raport");
        assertThatThrownBy(() -> Lab05Checks.pullRequestPerPerson(TeamMerges.of(dir), 3))
                .hasMessageContaining("ich autorzy: [ola]");

        // Ola scala Pull Request Kuby, Kuba scala Pull Request Ewy: trzy osoby, każda ma swój Pull Request scalony przez kogoś innego
        pullRequest(dir, 4, "Kuba", "Ola", "kuba-get");
        assertThatThrownBy(() -> Lab05Checks.pullRequestPerPerson(TeamMerges.of(dir), 3)).hasMessageContaining("ich autorzy: [kuba, ola]");
        pullRequest(dir, 5, "Ewa", "Kuba", "ewa-get");
        assertThatCode(() -> Lab05Checks.pullRequestPerPerson(TeamMerges.of(dir), 3)).doesNotThrowAnyException();
    }

    private static void pullRequest(Path dir, int number, String author, String merger, String branch) throws IOException, InterruptedException {
        git(dir, "checkout", "-q", "-b", branch);
        commitFile(dir, author, author.toLowerCase() + "@example.com", branch + ".java");
        git(dir, "checkout", "-q", "main");
        merge(dir, merger, merger.toLowerCase() + "@example.com", "Merge pull request #" + number + " from zespol/" + branch, branch);
    }

    @Test
    @DisplayName("R5.08: katalog bez Git zgłasza brak historii")
    void missingHistory(@TempDir Path dir) {
        assertThatThrownBy(() -> Lab05Checks.pullRequestPerPerson(TeamMerges.of(dir), 3)).hasMessageContaining("Brak historii Git");
    }

    private static void merge(Path dir, String name, String email, String message, String branch) throws IOException, InterruptedException {
        git(dir, "-c", "user.name=" + name, "-c", "user.email=" + email, "merge", "--no-ff", "-q", "-m", message, branch);
    }

    private static void commitFile(Path dir, String name, String email, String file) throws IOException, InterruptedException {
        Files.writeString(dir.resolve(file), file + "\n");
        git(dir, "add", file);
        git(dir, "-c", "user.name=" + name, "-c", "user.email=" + email, "commit", "-q", "-m", "dodaj " + file);
    }

    private static void git(Path dir, String... args) throws IOException, InterruptedException {
        List<String> command = new ArrayList<>(List.of("git", "-c", "user.name=Prowadzący",
                "-c", "user.email=prowadzacy@example.com", "-c", "commit.gpgsign=false", "-c", "init.defaultBranch=main"));
        command.addAll(List.of(args));
        ProcessBuilder builder = new ProcessBuilder(command).directory(dir.toFile()).redirectErrorStream(true);
        // stała data: scalenia mieszczą się w okresie LAB 05 niezależnie od dnia uruchomienia;
        // autor i osoba scalająca z -c user.name (bez zmiennych środowiska, które by je nadpisały)
        builder.environment().put("GIT_AUTHOR_DATE", "2026-12-12T10:00:00");
        builder.environment().put("GIT_COMMITTER_DATE", "2026-12-12T10:00:00");
        builder.environment().remove("GIT_AUTHOR_NAME");
        builder.environment().remove("GIT_AUTHOR_EMAIL");
        builder.environment().put("GIT_CONFIG_NOSYSTEM", "1");
        builder.environment().put("HOME", dir.toString());
        Process process = builder.start();
        String out = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        assertThat(process.waitFor()).withFailMessage("git %s: %s", String.join(" ", args), out).isZero();
    }
}
