# Pytania inwestora · FrontPro

Grupa 4 (SI_1m), zespół 5 · Repozytorium: goralczm/WdTB-2026-Backend-FrontPro · Pakiet: `pl.wsb.frontpro`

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

> **Schemat w repozytorium jest niepełny.** W schemacie brak relacji między tabelami. Pytania zakładają tabele guest, room i reservation, przy czym każda rezerwacja wskazuje jednego gościa (guest_id) i jeden pokój (room_id). Najpierw dokończcie LAB 03 (warunek przystąpienia).

| Id | Ocena | Repozytorium | Pytanie inwestora | Tabele |
|---|---|---|---|---|
| P1 | 3 | ReservationRepository | Jakie rezerwacje ma gość o podanym nazwisku? Od najnowszej daty przyjazdu. | reservation, guest |
| P2 | 3 | RoomRepository | Które pokoje mają co najmniej jedną rezerwację o podanym statusie (np. CHECKED_IN)? Każdy pokój tylko raz. | room, reservation |
| P3 | 4 | ReservationRepository | Ile zarabia każdy pokój? Wynik: numer pokoju, liczba rezerwacji, suma wartości rezerwacji, od największej sumy. | reservation, room |

**Gdzie to piszecie.** Metoda w repozytorium, test w osobnej klasie, w tym samym pakiecie w `src/test/java`:

| Id | Metoda w | Test w |
|---|---|---|
| P1 | `src/main/java/pl/wsb/frontpro/reservation/repository/ReservationRepository.java` | `src/test/java/pl/wsb/frontpro/reservation/repository/P1ReservationRepositoryTest.java` |
| P2 | `src/main/java/pl/wsb/frontpro/room/repository/RoomRepository.java` | `src/test/java/pl/wsb/frontpro/room/repository/P2RoomRepositoryTest.java` |
| P3 | `src/main/java/pl/wsb/frontpro/reservation/repository/ReservationRepository.java` | `src/test/java/pl/wsb/frontpro/reservation/repository/P3ReservationRepositoryTest.java` |

**Podział pracy (rekomendacja).** Potrzebujecie co najmniej 4 repozytoriów (każde dla innej encji), w tym tych z tabeli, i trzech pytań.
Zalecamy podzielić to między siebie: każda osoba bierze jedno pytanie (razem z jego repozytorium) i robi je na własnej gałęzi `feature/…`
wychodzącej z `main`, potem Pull Request do `main`, który przegląda i scala inna osoba (instrukcja LAB 04, część B).
