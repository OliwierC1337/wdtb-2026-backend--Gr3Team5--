# Pytania inwestora · Magazynier

Grupa 4 (SI_1m), zespół 11 · Repozytorium: czerwonogrodzki/WdTB-2026-Backend--magazynier · Pakiet: `pl.wsb.magazynier`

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

> **Schemat w repozytorium jest niepełny.** W repozytorium jest tylko tabela user_account, brak własnych encji i relacji. Pytania zakładają trzy tabele wynikające z nazwy projektu i LAB 03: product (towar: nazwa, cena jednostkowa), warehouse (magazyn: nazwa, miasto) oraz stock_movement (ruch magazynowy: towar, magazyn, ilość, rodzaj ruchu przyjęcie/wydanie, data) z relacjami @ManyToOne stock_movement → product i stock_movement → warehouse. Najpierw dokończcie LAB 03 (warunek przystąpienia).

| Id | Ocena | Repozytorium | Pytanie inwestora | Tabele |
|---|---|---|---|---|
| P1 | 3 | StockMovementRepository | Jakie ruchy magazynowe dotyczyły towaru o podanej nazwie? Od najnowszego. | stock_movement, product |
| P2 | 3 | WarehouseRepository | Które magazyny zarejestrowały co najmniej jeden ruch magazynowy w podanym okresie? Każdy magazyn tylko raz. | warehouse, stock_movement |
| P3 | 4 | StockMovementRepository | Jak duży jest obrót każdym towarem? Wynik: nazwa towaru, liczba ruchów magazynowych, łączna przesunięta ilość, od największej ilości. | stock_movement, product |

**Gdzie to piszecie.** Metoda w repozytorium, test w osobnej klasie, w tym samym pakiecie w `src/test/java`:

| Id | Metoda w | Test w |
|---|---|---|
| P1 | `src/main/java/pl/wsb/magazynier/<moduł>/repository/StockMovementRepository.java` | `src/test/java/pl/wsb/magazynier/<moduł>/repository/P1StockMovementRepositoryTest.java` |
| P2 | `src/main/java/pl/wsb/magazynier/<moduł>/repository/WarehouseRepository.java` | `src/test/java/pl/wsb/magazynier/<moduł>/repository/P2WarehouseRepositoryTest.java` |
| P3 | `src/main/java/pl/wsb/magazynier/<moduł>/repository/StockMovementRepository.java` | `src/test/java/pl/wsb/magazynier/<moduł>/repository/P3StockMovementRepositoryTest.java` |

**Podział pracy (rekomendacja).** Potrzebujecie co najmniej 4 repozytoriów (każde dla innej encji), w tym tych z tabeli, i trzech pytań.
Zalecamy podzielić to między siebie: każda osoba bierze jedno pytanie (razem z jego repozytorium) i robi je na własnej gałęzi `feature/…`
wychodzącej z `main`, potem Pull Request do `main`, który przegląda i scala inna osoba (instrukcja LAB 04, część B).
