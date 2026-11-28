# Pytania inwestora · Mapa scen filmowych

Grupa 6 (SI_2m), zespół 4 · Repozytorium: smarcinkowski/WdTB-2026-Backend-mapascenfilmowych · Pakiet: `pl.wsb.mapascenfilmowych`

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
| P1 | 3 | TravelerRepository | Którzy podróżnicy wskazali jako ulubiony film o podanym tytule? Alfabetycznie według pseudonimu. | traveler, movie |
| P2 | 3 | FilmingLocationRepository | Które miejsca kręcenia mają co najmniej jedną scenę nakręconą w podanym okresie? Każde miejsce tylko raz. | filming_location, scene |
| P3 | 4 | SceneRepository | Ile scen nakręcono w każdym kraju i jaki jest ich łączny czas trwania? Wynik: kraj, liczba scen, suma czasu trwania w sekundach, od największej liczby scen. | scene, filming_location |

**Gdzie to piszecie.** Metoda w repozytorium, test w osobnej klasie, w tym samym pakiecie w `src/test/java`:

| Id | Metoda w | Test w |
|---|---|---|
| P1 | `src/main/java/pl/wsb/mapascenfilmowych/traveler/repository/TravelerRepository.java` | `src/test/java/pl/wsb/mapascenfilmowych/traveler/repository/P1TravelerRepositoryTest.java` |
| P2 | `src/main/java/pl/wsb/mapascenfilmowych/location/repository/FilmingLocationRepository.java` | `src/test/java/pl/wsb/mapascenfilmowych/location/repository/P2FilmingLocationRepositoryTest.java` |
| P3 | `src/main/java/pl/wsb/mapascenfilmowych/scene/repository/SceneRepository.java` | `src/test/java/pl/wsb/mapascenfilmowych/scene/repository/P3SceneRepositoryTest.java` |

**Podział pracy (rekomendacja).** Potrzebujecie co najmniej 4 repozytoriów (każde dla innej encji), w tym tych z tabeli, i trzech pytań.
Zalecamy podzielić to między siebie: każda osoba bierze jedno pytanie (razem z jego repozytorium) i robi je na własnej gałęzi `feature/…`
wychodzącej z `main`, potem Pull Request do `main`, który przegląda i scala inna osoba (instrukcja LAB 04, część B).
