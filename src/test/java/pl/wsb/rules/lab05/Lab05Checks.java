package pl.wsb.rules.lab05;

import com.tngtech.archunit.core.domain.Dependency;
import com.tngtech.archunit.core.domain.JavaAnnotation;
import com.tngtech.archunit.core.domain.JavaClass;
import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.domain.JavaCodeUnit;
import com.tngtech.archunit.core.domain.JavaEnumConstant;
import com.tngtech.archunit.core.domain.JavaMethod;
import com.tngtech.archunit.core.domain.JavaModifier;
import com.tngtech.archunit.core.domain.JavaParameter;
import com.tngtech.archunit.core.domain.JavaParameterizedType;
import com.tngtech.archunit.core.domain.JavaType;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import pl.wsb.rules.core.Project;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Predicate;
import java.util.regex.Pattern;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Sprawdzenia reguł LAB 05 (serwisy i kontrolery REST). Działają na klasach projektu razem z testami zespołu.
 * Ten sam kod sprawdza przykład kawiarni i celowo błędny przykład w autoteście ({@link Lab05RulesSelfTest}).
 *
 * <p>Warstwy rozpoznawane po pakiecie: {@code pl.wsb.<projekt>.<moduł>.application} (serwisy),
 * {@code pl.wsb.<projekt>.<moduł>.web} (kontrolery, DTO, obsługa błędów), {@code <moduł>.repository} (repozytoria).
 */
final class Lab05Checks {

    static final String SERVICE = "org.springframework.stereotype.Service";
    static final String AUTOWIRED = "org.springframework.beans.factory.annotation.Autowired";
    static final String INJECT = "jakarta.inject.Inject";
    static final String REST_CONTROLLER = "org.springframework.web.bind.annotation.RestController";
    static final String CONTROLLER_ADVICE = "org.springframework.web.bind.annotation.ControllerAdvice";
    static final String REST_CONTROLLER_ADVICE = "org.springframework.web.bind.annotation.RestControllerAdvice";
    static final String EXCEPTION_HANDLER = "org.springframework.web.bind.annotation.ExceptionHandler";
    static final String GET = "org.springframework.web.bind.annotation.GetMapping";
    static final String POST = "org.springframework.web.bind.annotation.PostMapping";
    static final String REQUEST_MAPPING = "org.springframework.web.bind.annotation.RequestMapping";
    static final String PATH_VARIABLE = "org.springframework.web.bind.annotation.PathVariable";
    static final String REQUEST_BODY = "org.springframework.web.bind.annotation.RequestBody";
    static final String VALID = "jakarta.validation.Valid";
    static final String VALIDATED = "org.springframework.validation.annotation.Validated";
    static final String CONSTRAINTS = "jakarta.validation.constraints.";
    static final String RESPONSE_ENTITY = "org.springframework.http.ResponseEntity";
    static final String PROBLEM_DETAIL = "org.springframework.http.ProblemDetail";
    static final String ENTITY = "jakarta.persistence.Entity";
    static final String SPRING_DATA_REPOSITORY = "org.springframework.data.repository.Repository";
    static final String QUERY = "org.springframework.data.jpa.repository.Query";
    static final List<String> TEST_ANNOTATIONS = List.of("org.junit.jupiter.api.Test",
            "org.junit.jupiter.params.ParameterizedTest", "org.junit.jupiter.api.RepeatedTest");
    private static final Pattern GROUP_BY = Pattern.compile("(?i)\\bgroup\\s+by\\b");

    private Lab05Checks() {
    }

    /** Kod do sprawdzenia: klasy produkcyjne i testy zespołu w jednym imporcie (wywołania test → serwis są widoczne). */
    record Code(JavaClasses classes, String rootPackage, Predicate<JavaClass> isTest) {

        static Code ofProject() {
            JavaClasses classes = new ClassFileImporter()
                    .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_JARS)
                    .withImportOption(location -> !location.contains("/pl/wsb/rules/"))
                    .importPackages(Project.rootPackage());
            return new Code(classes, Project.rootPackage(), c -> c.getSource()
                    .map(s -> s.getUri().toString().contains("/test-classes/"))
                    .orElse(false));
        }

        /** Przykład w testach reguł: wszystko leży w test-classes, więc test to klasa z metodą @Test. */
        static Code of(String rootPackage) {
            return new Code(new ClassFileImporter().importPackages(rootPackage), rootPackage,
                    c -> c.getMethods().stream().anyMatch(m -> TEST_ANNOTATIONS.stream().anyMatch(m::isAnnotatedWith)));
        }

        List<JavaClass> production() {
            return classes.stream().filter(isTest.negate())
                    .sorted(Comparator.comparing(JavaClass::getName)).toList();
        }

        List<JavaClass> tests() {
            return classes.stream().filter(isTest).sorted(Comparator.comparing(JavaClass::getName)).toList();
        }

        Optional<String> layer(JavaClass c) {
            return Project.layerOf(c, rootPackage);
        }

        boolean inLayer(JavaClass c, String layer) {
            return layer(c).filter(layer::equals).isPresent();
        }

        boolean own(JavaClass c) {
            return c.getPackageName().startsWith(rootPackage + ".") || c.getPackageName().equals(rootPackage);
        }

        boolean isRepository(JavaClass c) {
            return c.isInterface() && c.isAssignableTo(SPRING_DATA_REPOSITORY) && own(c);
        }

        List<JavaClass> controllers() {
            return production().stream().filter(c -> c.isAnnotatedWith(REST_CONTROLLER)).toList();
        }

        List<JavaClass> services() {
            return production().stream().filter(c -> c.isAnnotatedWith(SERVICE)).toList();
        }

        List<JavaClass> advices() {
            return production().stream()
                    .filter(c -> c.isAnnotatedWith(REST_CONTROLLER_ADVICE) || c.isAnnotatedWith(CONTROLLER_ADVICE)).toList();
        }
    }

    // ---------------------------------------------------------------- ocena 3

    /** R5.01: serwis {@code @Service} w pakiecie {@code <moduł>.application}, który korzysta z co najmniej jednego repozytorium. */
    static void serviceUsesRepository(Code code) {
        List<JavaClass> services = code.services();
        List<String> misplaced = services.stream().filter(s -> !code.inLayer(s, "application"))
                .map(s -> s.getSimpleName() + " (" + s.getPackageName() + ")").toList();
        List<JavaClass> good = services.stream()
                .filter(s -> code.inLayer(s, "application"))
                .filter(s -> s.getDirectDependenciesFromSelf().stream().map(Dependency::getTargetClass).anyMatch(code::isRepository))
                .toList();
        assertThat(good)
                .withFailMessage("Brak serwisu: klasa z @Service w pakiecie <moduł>.application (np. …booking.application.ReservationService), "
                        + "która dostaje repozytorium przez konstruktor i woła jego metody. %s",
                        misplaced.isEmpty() ? "" : "Serwisy poza pakietem application (przenieście: Refactor → Move): " + misplaced + ".")
                .isNotEmpty();
    }

    /** R5.02: zależności przez konstruktor: żadne pole klasy produkcyjnej nie ma {@code @Autowired} ani {@code @Inject}. */
    static void constructorInjection(Code code) {
        List<String> fields = code.production().stream()
                .flatMap(c -> c.getFields().stream())
                .filter(f -> f.isAnnotatedWith(AUTOWIRED) || f.isAnnotatedWith(INJECT))
                .map(f -> f.getOwner().getSimpleName() + "." + f.getName())
                .sorted().toList();
        assertThat(fields)
                .withFailMessage("Wstrzykiwanie przez pole z @Autowired: %s. Zamieńcie pole na private final i dodajcie konstruktor z tym "
                        + "parametrem (Spring wstrzyknie zależność sam, @Autowired nie jest potrzebne). Test i klasy testowe mogą używać @Autowired.", fields)
                .isEmpty();
    }

    /**
     * R5.03: w kontrolerach {@code <moduł>.web} są oba odczyty:
     * listą (GET bez {@code @PathVariable}) i jednym elementem (GET z {@code @PathVariable}).
     */
    static void controllerWithReads(Code code) {
        List<JavaClass> controllers = code.controllers();
        List<String> misplaced = controllers.stream().filter(c -> !code.inLayer(c, "web"))
                .map(c -> c.getSimpleName() + " (" + c.getPackageName() + ")").toList();
        assertThat(misplaced)
                .withFailMessage("Kontroler leży w pakiecie <moduł>.web (np. …booking.web.ReservationController). Przenieście: %s", misplaced)
                .isEmpty();
        // lista i jeden element mogą być w różnych kontrolerach (różne osoby, różne gałęzie)
        List<JavaMethod> gets = controllers.stream().flatMap(c -> handlers(c).stream())
                .filter(m -> httpMethods(m).contains("GET")).toList();
        boolean ok = gets.stream().anyMatch(m -> !hasPathVariable(m)) && gets.stream().anyMatch(Lab05Checks::hasPathVariable);
        assertThat(ok)
                .withFailMessage("W kontrolerach @RestController (pakiet <moduł>.web) muszą być dwie metody GET: lista "
                        + "(np. @GetMapping List<ReservationResponse> all()) i jeden element po id "
                        + "(np. @GetMapping(\"/{id}\") ReservationResponse byId(@PathVariable Long id)). Kontrolery: %s",
                        controllers.stream().map(JavaClass::getSimpleName).toList())
                .isTrue();
    }

    /**
     * R5.03 (cd.): każda osoba w zespole przygotowuje co najmniej jeden endpoint GET, więc zespół ma w kontrolerach
     * co najmniej tyle metod GET, ile ma osób (nie mniej niż dwie: lista i jeden element).
     */
    static void getPerPerson(Code code, int teamSize) {
        controllerWithReads(code);
        List<String> gets = code.controllers().stream().filter(c -> code.inLayer(c, "web"))
                .flatMap(c -> handlers(c).stream().filter(m -> httpMethods(m).contains("GET"))
                        .map(m -> c.getSimpleName() + "." + m.getName()))
                .toList();
        int required = Math.max(2, teamSize);
        assertThat(gets.size())
                .withFailMessage("Każda osoba z zespołu przygotowuje co najmniej jeden endpoint GET (liczba osób z pom.xml albo z DEKLARACJA-LAB05.txt): zespół %d-osobowy potrzebuje "
                        + "co najmniej %d metod GET w kontrolerach, a jest %d: %s. Dodajcie np. wyszukiwanie po polu "
                        + "(@GetMapping(\"/search\") z @RequestParam) albo listę elementów powiązanych (@GetMapping(\"/{id}/items\")).",
                        teamSize, required, gets.size(), gets)
                .isGreaterThanOrEqualTo(required);
    }

    /** Części na ocenę 4 (każda osoba robi jedną): POST z walidacją i 201, raport GROUP BY, zmiana albo usunięcie. */
    static List<String> partsForFour(Code code, List<String> problems) {
        List<String> done = new ArrayList<>();
        Object[][] parts = {{"dodawanie (POST z walidacją i 201)", (Runnable) () -> validatedPost(code)},
                {"raport z pytania P3 (GET → GROUP BY)", (Runnable) () -> reportEndpoint(code)},
                {"zmiana albo usunięcie (PUT, PATCH albo DELETE)", (Runnable) () -> changeEndpoint(code)}};
        for (Object[] part : parts) {
            try {
                ((Runnable) part[1]).run();
                done.add((String) part[0]);
            } catch (AssertionError e) {
                problems.add(part[0] + ": " + e.getMessage());
            }
        }
        return done;
    }

    /** R5.06 (ocena 4): tyle różnych części na 4, ile osób w zespole (najwyżej trzy): POST z walidacją, raport P3, zmiana albo usunięcie. */
    static void partsForTeam(Code code, int teamSize) {
        List<String> problems = new ArrayList<>();
        List<String> done = partsForFour(code, problems);
        int required = Math.max(1, Math.min(3, teamSize));
        assertThat(done.size())
                .withFailMessage("Na ocenę 4 zespół %d-osobowy (pom.xml albo DEKLARACJA-LAB05.txt) ma co najmniej %d z trzech części (każda osoba swoją): dodawanie (POST z walidacją i 201), "
                        + "raport z pytania P3, zmiana albo usunięcie (PUT, PATCH, DELETE). Gotowe: %s. Brakujące:%n%s",
                        teamSize, required, done, String.join(System.lineSeparator(), problems))
                .isGreaterThanOrEqualTo(required);
    }

    /** R5.07 (ocena 5): wspólna obsługa błędów: @RestControllerAdvice, ProblemDetail, własny wyjątek z serwisu obsłużony w @ExceptionHandler. */
    static void errorHandler(Code code) {
        problemDetailHandler(code);
        domainExceptionHandled(code);
    }

    /** R5.04: metody kontrolerów nie przyjmują ani nie zwracają encji (także w List, Optional, ResponseEntity…); DTO jako klasy. */
    static void controllersUseDtos(Code code) {
        List<String> leaks = new ArrayList<>();
        Set<JavaClass> dtos = new LinkedHashSet<>();
        for (JavaClass controller : code.controllers()) {
            for (JavaMethod m : handlers(controller)) {
                List<JavaClass> returned = typesIn(m.getReturnType());
                returned.stream().filter(t -> t.isAnnotatedWith(ENTITY))
                        .forEach(t -> leaks.add(controller.getSimpleName() + "." + m.getName() + " zwraca " + t.getSimpleName()));
                for (JavaParameter p : m.getParameters()) {
                    typesIn(p.getType()).stream().filter(t -> t.isAnnotatedWith(ENTITY))
                            .forEach(t -> leaks.add(controller.getSimpleName() + "." + m.getName() + " przyjmuje " + t.getSimpleName()));
                }
                returned.stream().filter(code::own).filter(Lab05Checks::isDto).forEach(dtos::add);
            }
        }
        assertThat(leaks)
                .withFailMessage("Kontroler nie wystawia encji w API: %s. Zwracajcie klasę DTO, np. "
                        + "class ReservationResponse (pola, konstruktor, gettery) z metodą static from(Reservation r), a w POST przyjmujcie klasę DTO żądania.", leaks)
                .isEmpty();
        assertThat(dtos)
                .withFailMessage("Żadna metoda kontrolera nie zwraca klasy DTO (np. public class ReservationResponseDTO z polami, konstruktorem i getterami, "
                        + "w pakiecie <moduł>.dto), także w List<…> albo ResponseEntity<…>. Metoda zwracająca String, void albo Map się nie liczy.")
                .isNotEmpty();
    }

    /** R5.05: warstwa web nie zależy od repozytoriów: kontroler woła serwis, serwis woła repozytorium. */
    static void webDoesNotUseRepositories(Code code) {
        List<String> direct = code.production().stream()
                .filter(c -> code.inLayer(c, "web") || c.isAnnotatedWith(REST_CONTROLLER))
                .flatMap(c -> c.getDirectDependenciesFromSelf().stream()
                        .filter(d -> code.isRepository(d.getTargetClass()))
                        .map(d -> c.getSimpleName() + " → " + d.getTargetClass().getSimpleName()))
                .distinct().sorted().toList();
        assertThat(direct)
                .withFailMessage("Kontroler (warstwa web) używa repozytorium bezpośrednio: %s. Przenieście wywołanie do serwisu w <moduł>.application, "
                        + "a w kontrolerze wołajcie metodę serwisu.", direct)
                .isEmpty();
    }

    // ---------------------------------------------------------------- ocena 4

    /** Część R5.06: POST z {@code @Valid @RequestBody} (klasa DTO z adnotacjami walidacji), odpowiedź 201: {@code ResponseEntity.created(…)} albo {@code @ResponseStatus(HttpStatus.CREATED)}. */
    static void validatedPost(Code code) {
        List<String> found = new ArrayList<>();
        List<String> problems = new ArrayList<>();
        for (JavaClass controller : code.controllers()) {
            for (JavaMethod m : handlers(controller)) {
                if (!httpMethods(m).contains("POST")) {
                    continue;
                }
                String where = controller.getSimpleName() + "." + m.getName();
                Optional<JavaParameter> body = m.getParameters().stream().filter(p -> p.isAnnotatedWith(REQUEST_BODY)).findFirst();
                List<String> missing = new ArrayList<>();
                if (body.isEmpty()) {
                    missing.add("parametr z @RequestBody");
                } else {
                    if (!body.get().isAnnotatedWith(VALID) && !body.get().isAnnotatedWith(VALIDATED)) {
                        missing.add("@Valid przy @RequestBody");
                    }
                    if (!hasConstraints(body.get().getRawType())) {
                        missing.add("adnotacje walidacji w " + body.get().getRawType().getSimpleName() + " (np. @NotBlank, @NotNull, @Positive, @Future)");
                    }
                }
                if (!callsCreated(m) && !responseStatusCreated(m)) {
                    missing.add("odpowiedź 201: ResponseEntity.created(location) albo @ResponseStatus(HttpStatus.CREATED)");
                }
                if (missing.isEmpty()) {
                    found.add(where);
                } else {
                    problems.add(where + ": brakuje " + String.join(", ", missing));
                }
            }
        }
        assertThat(found)
                .withFailMessage("Wymagana metoda @PostMapping, która przyjmuje @Valid @RequestBody klasę DTO żądania z adnotacjami walidacji na polach "
                        + "i zwraca 201: ResponseEntity.created(location).body(…) albo ma @ResponseStatus(HttpStatus.CREATED). %s",
                        problems.isEmpty() ? "Nie ma żadnej metody POST." : "Znalezione metody POST: " + problems)
                .isNotEmpty();
    }

    /** Część R5.07: klasa {@code @RestControllerAdvice} z metodą {@code @ExceptionHandler} zwracającą {@code ProblemDetail}. */
    static void problemDetailHandler(Code code) {
        List<String> handlers = new ArrayList<>();
        for (JavaClass advice : code.advices()) {
            for (JavaMethod m : advice.getMethods()) {
                if (m.isAnnotatedWith(EXCEPTION_HANDLER) && buildsProblemDetail(advice, m)) {
                    handlers.add(advice.getSimpleName() + "." + m.getName());
                }
            }
        }
        assertThat(handlers)
                .withFailMessage("Wymagana klasa z @RestControllerAdvice z metodą @ExceptionHandler(…Exception.class), "
                        + "która zwraca ProblemDetail (także w ResponseEntity) (np. ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage())). Klasy z advice: %s",
                        code.advices().stream().map(JavaClass::getSimpleName).toList())
                .isNotEmpty();
    }

    /**
     * Metoda obsługi błędu daje ProblemDetail: zwraca go (także w ResponseEntity&lt;ProblemDetail&gt;) albo tworzy go
     * (ProblemDetail.forStatus…, new ProblemDetail, pomocnicza metoda tej klasy zwracająca ProblemDetail) i zwraca np. ResponseEntity&lt;Object&gt;.
     */
    static boolean buildsProblemDetail(JavaClass advice, JavaMethod m) {
        if (typesIn(m.getReturnType()).stream().anyMatch(t -> t.isAssignableTo(PROBLEM_DETAIL))) {
            return true;
        }
        boolean direct = m.getMethodCallsFromSelf().stream().anyMatch(c -> c.getTargetOwner().isAssignableTo(PROBLEM_DETAIL))
                || m.getConstructorCallsFromSelf().stream().anyMatch(c -> c.getTargetOwner().isAssignableTo(PROBLEM_DETAIL));
        boolean helper = m.getMethodCallsFromSelf().stream()
                .filter(c -> c.getTargetOwner().equals(advice))
                .anyMatch(c -> c.getTarget().resolveMember().map(t -> t.getRawReturnType().isAssignableTo(PROBLEM_DETAIL)).orElse(false));
        return direct || helper;
    }

    /** Część R5.06: endpoint GET kontrolera prowadzi (przez serwis) do zestawienia GROUP BY z repozytorium, czyli do pytania P3 z LAB 04. */
    static void reportEndpoint(Code code) {
        List<String> found = new ArrayList<>();
        for (JavaClass controller : code.controllers()) {
            for (JavaMethod m : handlers(controller)) {
                if (httpMethods(m).contains("GET")) {
                    reachedRepositoryMethods(code, m).stream()
                            .filter(Lab05Checks::isGroupBy)
                            .forEach(r -> found.add(controller.getSimpleName() + "." + m.getName() + " → " + r.getOwner().getSimpleName() + "." + r.getName()));
                }
            }
        }
        assertThat(found)
                .withFailMessage("Wymagany endpoint raportowy: metoda @GetMapping kontrolera, która przez serwis wywołuje zestawienie "
                        + "z @Query … GROUP BY (pytanie P3 z LAB 04), np. GET /api/reservations/table-load → service.tableLoad() → "
                        + "reservations.tableLoad(). Wynik mapujcie na klasę DTO.")
                .isNotEmpty();
    }

    // ---------------------------------------------------------------- ocena 5

    /**
     * Część R5.07: własny wyjątek (klasa projektu dziedzicząca po RuntimeException albo Exception) rzucany w serwisie
     * (warstwa application) i obsłużony w {@code @ExceptionHandler} klasy advice.
     */
    static void domainExceptionHandled(Code code) {
        List<JavaClass> exceptions = code.production().stream()
                .filter(c -> c.isAssignableTo(Exception.class) && !c.isAnnotatedWith(REST_CONTROLLER_ADVICE))
                .toList();
        Set<JavaClass> thrownInApplication = new LinkedHashSet<>();
        for (JavaClass c : code.production()) {
            if (code.inLayer(c, "application") || code.inLayer(c, "domain") || code.inLayer(c, "entity")) {
                c.getConstructorCallsFromSelf().stream().map(call -> call.getTargetOwner())
                        .filter(exceptions::contains).forEach(thrownInApplication::add);
            }
        }
        Set<JavaClass> handled = new HashSet<>();
        for (JavaClass advice : code.advices()) {
            for (JavaMethod m : advice.getMethods()) {
                if (m.isAnnotatedWith(EXCEPTION_HANDLER)) {
                    handled.addAll(handledTypes(m));
                }
            }
        }
        List<String> ok = thrownInApplication.stream()
                .filter(e -> handled.stream().anyMatch(h -> code.own(h) && e.isAssignableTo(h.getName())))
                .map(JavaClass::getSimpleName).toList();
        assertThat(ok)
                .withFailMessage("Wymagany własny wyjątek: klasa, np. class ReservationNotFoundException extends RuntimeException, "
                        + "rzucana w serwisie (brak elementu albo złamana reguła biznesowa) (throw new …) i obsłużona w @ExceptionHandler(TableTooSmallException.class) "
                        + "w klasie @RestControllerAdvice. Własne wyjątki: %s; rzucane w serwisach: %s; obsłużone: %s.",
                        exceptions.stream().map(JavaClass::getSimpleName).toList(),
                        thrownInApplication.stream().map(JavaClass::getSimpleName).toList(),
                        handled.stream().map(JavaClass::getSimpleName).sorted().toList())
                .isNotEmpty();
    }

    /** Część R5.06: zmiana albo usunięcie elementu: metoda kontrolera z {@code @PutMapping}, {@code @PatchMapping} albo {@code @DeleteMapping}. */
    static void changeEndpoint(Code code) {
        List<String> found = code.controllers().stream().filter(c -> code.inLayer(c, "web"))
                .flatMap(c -> handlers(c).stream()
                        .filter(m -> httpMethods(m).stream().anyMatch(h -> h.equals("PUT") || h.equals("PATCH") || h.equals("DELETE")))
                        .map(m -> c.getSimpleName() + "." + m.getName()))
                .toList();
        assertThat(found)
                .withFailMessage("Wymagana zmiana albo usunięcie elementu: metoda kontrolera z @PutMapping(\"/{id}\") (zmiana całego elementu), "
                        + "@PatchMapping (zmiana jednego pola, np. statusu) albo @DeleteMapping(\"/{id}\") (usunięcie, odpowiedź "
                        + "ResponseEntity.noContent().build(), czyli 204). Kontroler woła metodę serwisu z @Transactional.")
                .isNotEmpty();
    }

    /**
     * R5.08 (ocena 5): od początku LAB 05 co najmniej tyle Pull Requestów scalonych do main, ile osób robi LAB 05
     * (z pom.xml albo z DEKLARACJA-LAB05.txt). Reguła nie sprawdza, kto jest autorem ani kto scalił.
     */
    static void pullRequestPerPerson(TeamMerges history, int teamSize) {
        assertThat(history.problem()).withFailMessage(history.problem().orElse("")).isEmpty();
        List<TeamMerges.Merge> merges = history.merges();
        int required = Math.max(1, teamSize);
        assertThat(merges.size())
                .withFailMessage("Na ocenę 5 potrzeba co najmniej %d scalonych Pull Requestów od początku LAB 05 (tyle, ile osób robi LAB 05), "
                        + "a jest %d: %s. Każda osoba robi swoją część na gałęzi feature/…, otwiera Pull Request do main w forku zespołu "
                        + "i scala go przyciskiem „Create a merge commit” (nie Squash i nie Rebase). "
                        + "Gdy LAB 05 robi tylko część zespołu, wpiszcie numery indeksów tych osób do pliku DEKLARACJA-LAB05.txt.",
                        required, merges.size(), merges.stream().map(TeamMerges.Merge::title).toList())
                .isGreaterThanOrEqualTo(required);
    }

    /** Plik deklaracji: numery indeksów osób, które robią LAB 05 (gdy nie robi go cały zespół). */
    static final String DECLARATION = "DEKLARACJA-LAB05.txt";

    /**
     * Liczba osób, które robią LAB 05: z pliku {@link #DECLARATION}, a bez niego cały zespół z wersji w pom.xml.
     * Od tej liczby zależą R5.03 (GET na osobę), R5.06 (części na 4) i R5.08 (Pull Requesty).
     */
    static int declaredTeamSize() {
        java.nio.file.Path file = Project.file(DECLARATION);
        String declaration = null;
        if (java.nio.file.Files.exists(file)) {
            try {
                declaration = java.nio.file.Files.readString(file);
            } catch (java.io.IOException e) {
                throw new AssertionError("Nie da się odczytać pliku " + DECLARATION + ": " + e.getMessage());
            }
        }
        return declaredTeamSize(Project.read("pom.xml"), declaration);
    }

    /** Jak {@link #declaredTeamSize()}, dla podanej treści pom.xml i deklaracji ({@code null}: brak pliku). */
    static int declaredTeamSize(String pom, String declaration) {
        int all = teamSize(pom);
        if (declaration == null) {
            return all;
        }
        Set<String> team = indices(pom);
        Set<String> declared = new LinkedHashSet<>();
        for (String line : declaration.split("\\R")) {
            String text = line.contains("#") ? line.substring(0, line.indexOf('#')) : line;
            java.util.regex.Matcher m = Pattern.compile("\\d{4,}").matcher(text);
            while (m.find()) {
                declared.add(m.group());
            }
        }
        assertThat(declared)
                .withFailMessage("Plik %s nie zawiera numerów indeksów. Wpiszcie po jednym numerze w linii (osoby, które robią LAB 05) "
                        + "albo usuńcie plik, jeśli LAB 05 robi cały zespół.", DECLARATION)
                .isNotEmpty();
        List<String> unknown = declared.stream().filter(i -> !team.isEmpty() && !team.contains(i)).toList();
        assertThat(unknown)
                .withFailMessage("W pliku %s są numery spoza zespołu: %s. Deklarować można tylko osoby z wersji projektu w pom.xml: %s.",
                        DECLARATION, unknown, team)
                .isEmpty();
        return declared.size();
    }

    /** Numery indeksów z wersji projektu w pom.xml: {@code 1.0.0-<indeks1>-<indeks2>-…}. */
    static Set<String> indices(String pom) {
        java.util.regex.Matcher m = Pattern.compile("<version>\\s*1\\.0\\.0-([0-9][0-9-]*)\\s*</version>").matcher(pom);
        Set<String> out = new LinkedHashSet<>();
        if (m.find()) {
            for (String part : m.group(1).split("-")) {
                if (!part.isBlank()) {
                    out.add(part);
                }
            }
        }
        return out;
    }

    /** Liczba osób w zespole z wersji projektu w pom.xml: {@code 1.0.0-<indeks1>-<indeks2>-…} (R1.05). */
    static int teamSize(String pom) {
        java.util.regex.Matcher m = Pattern.compile("<version>\\s*1\\.0\\.0-([0-9][0-9-]*)\\s*</version>").matcher(pom);
        if (!m.find()) {
            return 2;
        }
        return (int) java.util.Arrays.stream(m.group(1).split("-")).filter(p -> !p.isBlank()).count();
    }

    // ---------------------------------------------------------------- pomocnicze

    static List<JavaMethod> handlers(JavaClass controller) {
        return controller.getMethods().stream().filter(m -> !httpMethods(m).isEmpty())
                .sorted(Comparator.comparing(JavaMethod::getName)).toList();
    }

    /** Metody HTTP z adnotacji mapowania metody ({@code @GetMapping}, {@code @PostMapping}, {@code @RequestMapping(method = …)}). */
    static Set<String> httpMethods(JavaMethod m) {
        Set<String> out = new LinkedHashSet<>();
        for (String[] a : new String[][]{{GET, "GET"}, {POST, "POST"},
                {"org.springframework.web.bind.annotation.PutMapping", "PUT"},
                {"org.springframework.web.bind.annotation.PatchMapping", "PATCH"},
                {"org.springframework.web.bind.annotation.DeleteMapping", "DELETE"}}) {
            if (m.isAnnotatedWith(a[0])) {
                out.add(a[1]);
            }
        }
        if (m.isAnnotatedWith(REQUEST_MAPPING)) {
            Object methods = m.getAnnotationOfType(REQUEST_MAPPING).get("method").orElse(new Object[0]);
            if (methods instanceof Object[] array && array.length > 0) {
                for (Object o : array) {
                    out.add(o instanceof JavaEnumConstant e ? e.name() : String.valueOf(o));
                }
            } else {
                out.add("GET");
            }
        }
        return out;
    }

    static boolean hasPathVariable(JavaMethod m) {
        return m.getParameters().stream().anyMatch(p -> p.isAnnotatedWith(PATH_VARIABLE));
    }

    /** Typy występujące w typie (z argumentami generycznymi), np. {@code ResponseEntity<List<X>>} → ResponseEntity, List, X. */
    static List<JavaClass> typesIn(JavaType type) {
        List<JavaClass> out = new ArrayList<>();
        Deque<JavaType> todo = new ArrayDeque<>(List.of(type));
        while (!todo.isEmpty()) {
            JavaType t = todo.pop();
            JavaClass erasure = t.toErasure();
            out.add(erasure.isArray() ? erasure.getBaseComponentType() : erasure);
            if (t instanceof JavaParameterizedType p) {
                todo.addAll(p.getActualTypeArguments());
            }
        }
        return out;
    }

    /** DTO: własna klasa (zwykła klasa albo rekord), która nie jest encją, enumem ani interfejsem (np. projekcją z repozytorium). */
    static boolean isDto(JavaClass c) {
        return !c.isAnnotatedWith(ENTITY) && !c.isEnum() && !c.isInterface();
    }

    static boolean isRecord(JavaClass c) {
        return c.getRawSuperclass().map(s -> s.getName().equals(Record.class.getName())).orElse(false);
    }

    /** Pola rekordu (albo klasy) z adnotacją Bean Validation z pakietu jakarta.validation.constraints. */
    static boolean hasConstraints(JavaClass dto) {
        return dto.getFields().stream().flatMap(f -> f.getAnnotations().stream())
                .anyMatch(a -> a.getRawType().getName().startsWith(CONSTRAINTS))
                || dto.getMethods().stream().flatMap(m -> m.getAnnotations().stream())
                .anyMatch(a -> a.getRawType().getName().startsWith(CONSTRAINTS));
    }

    /** {@code @ResponseStatus(HttpStatus.CREATED)} na metodzie: odpowiedź 201 (bez nagłówka Location). */
    static boolean responseStatusCreated(JavaMethod m) {
        String rs = "org.springframework.web.bind.annotation.ResponseStatus";
        if (!m.isAnnotatedWith(rs)) {
            return false;
        }
        var a = m.getAnnotationOfType(rs);
        for (String key : List.of("value", "code")) {
            Object v = a.get(key).orElse(null);
            if (v instanceof JavaEnumConstant e && e.name().equals("CREATED")) {
                return true;
            }
        }
        return false;
    }

    static boolean callsCreated(JavaCodeUnit m) {
        return m.getMethodCallsFromSelf().stream()
                .anyMatch(c -> c.getTargetOwner().getName().equals(RESPONSE_ENTITY) && c.getName().equals("created"));
    }

    /** Typy obsługiwane przez {@code @ExceptionHandler}: z wartości adnotacji albo z typu parametru. */
    static Set<JavaClass> handledTypes(JavaMethod m) {
        Set<JavaClass> out = new HashSet<>();
        JavaAnnotation<JavaMethod> a = m.getAnnotationOfType(EXCEPTION_HANDLER);
        Object value = a.get("value").orElse(new Object[0]);
        if (value instanceof Object[] array) {
            for (Object o : array) {
                if (o instanceof JavaClass c) {
                    out.add(c);
                }
            }
        }
        m.getParameters().stream().map(JavaParameter::getRawType).filter(t -> t.isAssignableTo(Throwable.class)).forEach(out::add);
        return out;
    }

    /** Metody repozytoriów osiągalne z metody kontrolera przez wywołania klas projektu (do 4 kroków, np. kontroler → serwis → repozytorium). */
    static Set<JavaMethod> reachedRepositoryMethods(Code code, JavaMethod start) {
        Set<JavaMethod> found = new LinkedHashSet<>();
        Set<JavaCodeUnit> seen = new HashSet<>();
        List<JavaCodeUnit> level = List.of(start);
        for (int depth = 0; depth < 4 && !level.isEmpty(); depth++) {
            List<JavaCodeUnit> next = new ArrayList<>();
            for (JavaCodeUnit unit : level) {
                if (!seen.add(unit)) {
                    continue;
                }
                unit.getMethodCallsFromSelf().forEach(call -> call.getTarget().resolveMember().ifPresent(target -> {
                    if (code.isRepository(target.getOwner())) {
                        found.add(target);
                    } else if (code.own(target.getOwner())) {
                        next.add(target);
                        // wywołanie przez interfejs (np. fasada modułu): dalej idą implementacje tej metody
                        if (target.getOwner().isInterface() && target instanceof JavaMethod im) {
                            code.production().stream()
                                    .filter(c -> !c.isInterface() && c.isAssignableTo(im.getOwner().getName()))
                                    .flatMap(c -> c.getMethods().stream())
                                    .filter(cm -> cm.getName().equals(im.getName())
                                            && cm.getRawParameterTypes().equals(im.getRawParameterTypes()))
                                    .forEach(next::add);
                        }
                    }
                }));
                // wywołania w lambdach (np. stream().map(…)) są w syntetycznych metodach tej samej klasy
                unit.getOwner().getMethods().stream().filter(Lab05Checks::synthetic)
                        .filter(l -> l.getName().startsWith("lambda$" + unit.getName())).forEach(next::add);
            }
            level = next;
        }
        return found;
    }

    static boolean isGroupBy(JavaMethod repositoryMethod) {
        return repositoryMethod.isAnnotatedWith(QUERY)
                && repositoryMethod.getAnnotationOfType(QUERY).get("value").map(v -> GROUP_BY.matcher(String.valueOf(v)).find()).orElse(false);
    }



    /** Metoda wygenerowana przez kompilator, np. ciało lambdy {@code lambda$nazwa$0}. */
    static boolean synthetic(JavaMethod m) {
        return m.getModifiers().contains(JavaModifier.SYNTHETIC);
    }
}
