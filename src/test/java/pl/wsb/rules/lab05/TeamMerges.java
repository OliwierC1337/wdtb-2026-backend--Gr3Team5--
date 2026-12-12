package pl.wsb.rules.lab05;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;

/**
 * Historia Git projektu zespołu dla reguły R5.08: Pull Requesty scalone od początku LAB 05 i to, kto je scalił.
 * Osoba scalająca to autor commita „Merge pull request #…” (na GitHubie: kto kliknął „Merge”); autorzy gałęzi to autorzy
 * commitów, które scalenie wniosło do main. Czyta repozytorium poleceniem {@code git} w katalogu projektu.
 */
final class TeamMerges {

    /** Od tej chwili liczą się scalenia (dzień po terminie LAB 04). */
    static final String LAB05_START = "2026-12-07T00:00:00";
    static final String PULL_REQUEST_MERGE = "Merge pull request #";

    /** Jedno scalenie Pull Requesta: tytuł, osoba scalająca i autorzy commitów z gałęzi. */
    record Merge(String title, String merger, String mergerEmail, Set<String> branchAuthors, Set<String> branchEmails) {

        /** Scalił ktoś inny niż autorzy gałęzi (porównanie nazw i adresów e-mail bez wielkości liter). */
        boolean byAnotherPerson() {
            return !branchAuthors.isEmpty()
                    && !branchAuthors.contains(norm(merger))
                    && !branchEmails.contains(norm(mergerEmail));
        }
    }

    private final Path dir;
    private final Optional<String> problem;

    private TeamMerges(Path dir, Optional<String> problem) {
        this.dir = dir;
        this.problem = problem;
    }

    static TeamMerges of(Path dir) {
        Optional<String> inside = run(dir, "rev-parse", "--is-inside-work-tree");
        if (inside.isEmpty() || !inside.get().strip().equals("true")) {
            return new TeamMerges(dir, Optional.of("Brak historii Git w katalogu projektu (" + dir + "). Reguła czyta historię commitów, "
                    + "więc uruchamiajcie ją w sklonowanym repozytorium (IntelliJ: Get from VCS) albo w GitHub Actions."));
        }
        Optional<String> shallow = run(dir, "rev-parse", "--is-shallow-repository");
        if (shallow.isPresent() && shallow.get().strip().equals("true")) {
            return new TeamMerges(dir, Optional.of("Historia repozytorium jest niepełna (pobrany tylko ostatni commit). Zróbcie Sync fork: "
                    + "aktualny plik workflow pobiera w etapie „Ocena 5” pełną historię (fetch-depth: 0)."));
        }
        return new TeamMerges(dir, Optional.empty());
    }

    Optional<String> problem() {
        return problem;
    }

    /** Scalenia Pull Requestów w historii HEAD od początku LAB 05, od najnowszego. */
    List<Merge> merges() {
        List<Merge> out = new ArrayList<>();
        Optional<String> log = run(dir, "log", "--merges", "--since=" + LAB05_START, "--format=%H%x09%an%x09%ae%x09%s", "HEAD");
        if (log.isEmpty()) {
            return out;
        }
        for (String line : log.get().split("\n")) {
            String[] p = line.split("\t", 4);
            if (p.length < 4 || !p[3].startsWith(PULL_REQUEST_MERGE)) {
                continue;
            }
            Set<String> authors = new TreeSet<>();
            Set<String> emails = new TreeSet<>();
            run(dir, "log", "--format=%an%x09%ae", p[0] + "^1.." + p[0] + "^2").ifPresent(branch -> branch.lines().forEach(b -> {
                String[] a = b.split("\t", 2);
                authors.add(norm(a[0]));
                if (a.length > 1) {
                    emails.add(norm(a[1]));
                }
            }));
            out.add(new Merge(p[3], p[1], p[2], authors, emails));
        }
        return out;
    }

    static String norm(String s) {
        return s == null ? "" : s.strip().toLowerCase(Locale.ROOT);
    }

    private static Optional<String> run(Path dir, String... args) {
        List<String> command = new ArrayList<>();
        command.add("git");
        command.addAll(List.of(args));
        try {
            Process process = new ProcessBuilder(command).directory(dir.toFile()).redirectErrorStream(false).start();
            process.getOutputStream().close();
            String out = new String(process.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
            if (!process.waitFor(30, TimeUnit.SECONDS) || process.exitValue() != 0) {
                return Optional.empty();
            }
            return Optional.of(out);
        } catch (IOException e) {
            return Optional.empty();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return Optional.empty();
        }
    }
}
