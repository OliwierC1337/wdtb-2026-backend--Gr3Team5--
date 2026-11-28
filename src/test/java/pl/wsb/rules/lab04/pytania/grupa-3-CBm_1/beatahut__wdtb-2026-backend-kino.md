# Pytania inwestora · Kino

Grupa 3 (CBm_1), zespół 10 · Repozytorium: BeataHut/WdTB-2026-Backend-kino · Pakiet: `pl.wsb.kino`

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
| P1 | 3 | ScreeningRepository | Jakie seanse mają filmy podanego gatunku (np. Sci-Fi)? Od najwcześniejszego. | screening, movie |
| P2 | 3 | MovieRepository | Które filmy mają co najmniej jeden seans rozpoczynający się w podanym okresie? Każdy film tylko raz. | movie, screening |
| P3 | 4 | ScreeningRepository | Jak wygląda repertuar według gatunków filmów? Wynik: gatunek, liczba seansów, średnia cena biletu, od największej liczby seansów. | screening, movie |

**Gdzie to piszecie.** Metoda w repozytorium, test w osobnej klasie, w tym samym pakiecie w `src/test/java`:

| Id | Metoda w | Test w |
|---|---|---|
| P1 | `src/main/java/pl/wsb/kino/screening/repository/ScreeningRepository.java` | `src/test/java/pl/wsb/kino/screening/repository/P1ScreeningRepositoryTest.java` |
| P2 | `src/main/java/pl/wsb/kino/movie/repository/MovieRepository.java` | `src/test/java/pl/wsb/kino/movie/repository/P2MovieRepositoryTest.java` |
| P3 | `src/main/java/pl/wsb/kino/screening/repository/ScreeningRepository.java` | `src/test/java/pl/wsb/kino/screening/repository/P3ScreeningRepositoryTest.java` |

**Podział pracy (rekomendacja).** Potrzebujecie co najmniej 4 repozytoriów (każde dla innej encji), w tym tych z tabeli, i trzech pytań.
Zalecamy podzielić to między siebie: każda osoba bierze jedno pytanie (razem z jego repozytorium) i robi je na własnej gałęzi `feature/…`
wychodzącej z `main`, potem Pull Request do `main`, który przegląda i scala inna osoba (instrukcja LAB 04, część B).
