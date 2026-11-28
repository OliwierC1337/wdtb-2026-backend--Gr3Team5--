# Pytania inwestora · System obsługi automyjni

Grupa 3 (CBm_1), zespół 5 · Repozytorium: OliwierC1337/wdtb-2026-backend--Gr3Team5-- · Pakiet: `pl.wsb.systemobslugiautomyjni`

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
| P1 | 3 | notificationsRepository | Jakie powiadomienia dotyczyły środka o podanej nazwie? Alfabetycznie według typu powiadomienia. | notifications, products |
| P2 | 3 | productsRepository | Które środki zostały co najmniej raz zużyte w podanym okresie? Każdy środek tylko raz. | products, usage |
| P3 | 4 | usageRepository | Jak intensywnie zużywane są poszczególne środki? Wynik: nazwa środka, liczba odnotowanych zużyć, łączna zużyta ilość, od największej ilości. | usage, products |

> **Pola z podkreślnikiem.** W nazwie metody pochodnej (P1) Spring Data traktuje `_` jako przejście przez relację, więc pól takich jak `created_at` nie da się tam użyć. W JPQL (P2, P3) działają bez zmian.

**Gdzie to piszecie.** Metoda w repozytorium, test w osobnej klasie, w tym samym pakiecie w `src/test/java`:

| Id | Metoda w | Test w |
|---|---|---|
| P1 | `src/main/java/pl/wsb/systemobslugiautomyjni/notifications/repository/notificationsRepository.java` | `src/test/java/pl/wsb/systemobslugiautomyjni/notifications/repository/P1notificationsRepositoryTest.java` |
| P2 | `src/main/java/pl/wsb/systemobslugiautomyjni/products/repository/productsRepository.java` | `src/test/java/pl/wsb/systemobslugiautomyjni/products/repository/P2productsRepositoryTest.java` |
| P3 | `src/main/java/pl/wsb/systemobslugiautomyjni/usage/repository/usageRepository.java` | `src/test/java/pl/wsb/systemobslugiautomyjni/usage/repository/P3usageRepositoryTest.java` |

**Podział pracy (rekomendacja).** Potrzebujecie co najmniej 4 repozytoriów (każde dla innej encji), w tym tych z tabeli, i trzech pytań.
Zalecamy podzielić to między siebie: każda osoba bierze jedno pytanie (razem z jego repozytorium) i robi je na własnej gałęzi `feature/…`
wychodzącej z `main`, potem Pull Request do `main`, który przegląda i scala inna osoba (instrukcja LAB 04, część B).
