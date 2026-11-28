# Pytania inwestora · Spotify Tracker

Grupa 3 (CBm_1), zespół 8 · Repozytorium: Dver-gh/WdTB-2026-Backend-spotifytracker · Pakiet: `pl.wsb.spotifytracker`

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
| P1 | 3 | FavoriteTrackRepository | Jakie ulubione utwory ma słuchacz o podanym pseudonimie (np. damian_fm)? Od najczęściej odtwarzanego. | favorite_track, listener |
| P2 | 3 | ListenerRepository | Którzy słuchacze mają w ulubionych co najmniej jeden utwór odtworzony co najmniej podaną liczbę razy? Każdy słuchacz tylko raz. | listener, favorite_track |
| P3 | 4 | ArtistAlbumsRepository | Którzy wykonawcy wydali najwięcej muzyki? Wynik: nazwa wykonawcy, liczba wydawnictw, łączna liczba utworów na wydawnictwach, od największej liczby utworów. | artist_albums, artists |

> **Pola z podkreślnikiem.** W nazwie metody pochodnej (P1) Spring Data traktuje `_` jako przejście przez relację, więc pól takich jak `artist_name` nie da się tam użyć. W JPQL (P2, P3) działają bez zmian.

**Gdzie to piszecie.** Metoda w repozytorium, test w osobnej klasie, w tym samym pakiecie w `src/test/java`:

| Id | Metoda w | Test w |
|---|---|---|
| P1 | `src/main/java/pl/wsb/spotifytracker/listener/repository/FavoriteTrackRepository.java` | `src/test/java/pl/wsb/spotifytracker/listener/repository/P1FavoriteTrackRepositoryTest.java` |
| P2 | `src/main/java/pl/wsb/spotifytracker/listener/repository/ListenerRepository.java` | `src/test/java/pl/wsb/spotifytracker/listener/repository/P2ListenerRepositoryTest.java` |
| P3 | `src/main/java/pl/wsb/spotifytracker/ArtistAlbums/repository/ArtistAlbumsRepository.java` | `src/test/java/pl/wsb/spotifytracker/ArtistAlbums/repository/P3ArtistAlbumsRepositoryTest.java` |

**Podział pracy (rekomendacja).** Potrzebujecie co najmniej 4 repozytoriów (każde dla innej encji), w tym tych z tabeli, i trzech pytań.
Zalecamy podzielić to między siebie: każda osoba bierze jedno pytanie (razem z jego repozytorium) i robi je na własnej gałęzi `feature/…`
wychodzącej z `main`, potem Pull Request do `main`, który przegląda i scala inna osoba (instrukcja LAB 04, część B).
