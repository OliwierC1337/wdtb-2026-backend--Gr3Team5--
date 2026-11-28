# Pytania inwestora · ChessPair

Grupa 4 (SI_1m), zespół 4 · Repozytorium: MichalGrzegorski/WdTB-2026-Backend--ChessPair- · Pakiet: `pl.wsb.chesspair`

Każde pytanie to jedna metoda w repozytorium z kolumny „Repozytorium” i jedna klasa testowa `@DataJpaTest` z testem `@DisplayName("P1 …")` (P2, P3).
**To są propozycje, nie obowiązek.** Pytania przygotowano na podstawie Waszego kodu i danych z `data.sql` (stan repozytorium z 28 listopada 2026).
Możecie je zrealizować albo ułożyć własne pytania o Wasze dane i wpisać ich treść w `@DisplayName` testu. W obu przypadkach ocenę wystawia
pipeline (przebieg „Testy i reguły”), więc każde pytanie musi spełnić jego kryteria:
- **P1:** metoda bez `@Query`, której warunek w nazwie zaczyna się od pola relacji encji repozytorium, np. `findByGuest_FullNameOrderByStartsAtDesc`;
- **P2:** metoda z `@Query` w JPQL z `join`, bez `group by`;
- **P3:** metoda z `@Query` z `group by`, zwracająca listę projekcji (interfejs z getterami), a nie encję.

Gdy w `data.sql` jest tylko jeden pasujący wiersz, a test ma sprawdzić kolejność albo grupowanie, dopiszcie dane w `src/test/resources/sql/p1.sql`
(`p2.sql`, `p3.sql`) i dodajcie `@Sql("/sql/p1.sql")` przy teście; `data.sql` zostaje bez zmian (instrukcja LAB 04, część C).
Rodzaje zapytań, gałęzie i kryteria oceny: instrukcja LAB 04.

| Id | Ocena | Repozytorium | Pytanie inwestora | Tabele |
|---|---|---|---|---|
| P1 | 3 | TournamentRoundRepository | Jakie rundy obejmuje turniej o podanej nazwie? W kolejności numerów rund. | tournament_round, tournament |
| P2 | 3 | PlayerRepository | Którzy gracze mają co najmniej jedno zgłoszenie na turniej złożone w podanym okresie? Każdy gracz tylko raz. | player, tournament_registration |
| P3 | 4 | TournamentRegistrationRepository | Ile zgłoszeń graczy wpłynęło na każdy turniej? Wynik: nazwa turnieju, liczba zgłoszeń, od największej liczby zgłoszeń. | tournament_registration, tournament |

**Gdzie to piszecie.** Metoda w repozytorium, test w osobnej klasie, w tym samym pakiecie w `src/test/java`:

| Id | Metoda w | Test w |
|---|---|---|
| P1 | `src/main/java/pl/wsb/chesspair/tournament/repository/TournamentRoundRepository.java` | `src/test/java/pl/wsb/chesspair/tournament/repository/P1TournamentRoundRepositoryTest.java` |
| P2 | `src/main/java/pl/wsb/chesspair/player/repository/PlayerRepository.java` | `src/test/java/pl/wsb/chesspair/player/repository/P2PlayerRepositoryTest.java` |
| P3 | `src/main/java/pl/wsb/chesspair/tournament/repository/TournamentRegistrationRepository.java` | `src/test/java/pl/wsb/chesspair/tournament/repository/P3TournamentRegistrationRepositoryTest.java` |

**Podział pracy (rekomendacja).** Potrzebujecie co najmniej 4 repozytoriów (każde dla innej encji), w tym tych z tabeli, i trzech pytań.
Zalecamy podzielić to między siebie: każda osoba bierze jedno pytanie (razem z jego repozytorium) i robi je na własnej gałęzi `feature/…`
wychodzącej z `main`, potem Pull Request do `main`, który przegląda i scala inna osoba (instrukcja LAB 04, część B).
