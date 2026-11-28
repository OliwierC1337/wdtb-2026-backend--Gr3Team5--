# Pytania inwestora · Planszówki

Grupa 5 (SI_3m), zespół 6 · Repozytorium: nowakowski-m/WdTB-2026-Backend--Planszowki-- · Pakiet: `pl.wsb.planszowki`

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
| P1 | 3 | BoardGamesRepository | Jakie gry wydali wydawcy z podanego kraju? Od najnowszego roku wydania. | board_games, publishers |
| P2 | 3 | UserAccountRepository | Którzy klienci mają co najmniej jedno wypożyczenie gry o podanym statusie (np. ACTIVE)? Każdy klient tylko raz. | user_account, game_rentals |
| P3 | 4 | GameRentalRepository | Ile razy wypożyczono każdą grę i jaki przyniosła łączny przychód? Wynik: nazwa gry, liczba wypożyczeń, suma opłat, od największego przychodu. | game_rentals, board_games |

**Gdzie to piszecie.** Metoda w repozytorium, test w osobnej klasie, w tym samym pakiecie w `src/test/java`:

| Id | Metoda w | Test w |
|---|---|---|
| P1 | `src/main/java/pl/wsb/planszowki/game/repository/BoardGamesRepository.java` | `src/test/java/pl/wsb/planszowki/game/repository/P1BoardGamesRepositoryTest.java` |
| P2 | `src/main/java/pl/wsb/planszowki/account/repository/UserAccountRepository.java` | `src/test/java/pl/wsb/planszowki/account/repository/P2UserAccountRepositoryTest.java` |
| P3 | `src/main/java/pl/wsb/planszowki/rental/repository/GameRentalRepository.java` | `src/test/java/pl/wsb/planszowki/rental/repository/P3GameRentalRepositoryTest.java` |

**Podział pracy (rekomendacja).** Potrzebujecie co najmniej 4 repozytoriów (każde dla innej encji), w tym tych z tabeli, i trzech pytań.
Zalecamy podzielić to między siebie: każda osoba bierze jedno pytanie (razem z jego repozytorium) i robi je na własnej gałęzi `feature/…`
wychodzącej z `main`, potem Pull Request do `main`, który przegląda i scala inna osoba (instrukcja LAB 04, część B).
