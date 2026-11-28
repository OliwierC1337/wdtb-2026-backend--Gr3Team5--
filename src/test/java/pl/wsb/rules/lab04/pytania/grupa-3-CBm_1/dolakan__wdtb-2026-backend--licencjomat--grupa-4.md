# Pytania inwestora · Licencjomat

Grupa 3 (CBm_1), zespół 4 · Repozytorium: DoLaKaN/WdTB-2026-Backend--licencjomat--Grupa-4 · Pakiet: `pl.wsb.licencjomat`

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
| P1 | 3 | PricingRuleRepository | Jakie reguły rabatowe zdefiniowano dla produktu o podanej nazwie? Od reguły o najpóźniejszej dacie rozpoczęcia obowiązywania. | pricing_rule, product |
| P2 | 3 | CustomerRepository | Którzy klienci mają co najmniej jedną licencję wygasającą w podanym okresie? Każdy klient tylko raz. | customer, sale |
| P3 | 4 | SaleRepository | Które produkty przynoszą największy przychód? Wynik: nazwa produktu, liczba sprzedanych licencji, suma przychodu, od największej sumy. | sale, product |

**Gdzie to piszecie.** Metoda w repozytorium, test w osobnej klasie, w tym samym pakiecie w `src/test/java`:

| Id | Metoda w | Test w |
|---|---|---|
| P1 | `src/main/java/pl/wsb/licencjomat/pricing/repository/PricingRuleRepository.java` | `src/test/java/pl/wsb/licencjomat/pricing/repository/P1PricingRuleRepositoryTest.java` |
| P2 | `src/main/java/pl/wsb/licencjomat/customer/repository/CustomerRepository.java` | `src/test/java/pl/wsb/licencjomat/customer/repository/P2CustomerRepositoryTest.java` |
| P3 | `src/main/java/pl/wsb/licencjomat/sales/repository/SaleRepository.java` | `src/test/java/pl/wsb/licencjomat/sales/repository/P3SaleRepositoryTest.java` |

**Podział pracy (rekomendacja).** Potrzebujecie co najmniej 4 repozytoriów (każde dla innej encji), w tym tych z tabeli, i trzech pytań.
Zalecamy podzielić to między siebie: każda osoba bierze jedno pytanie (razem z jego repozytorium) i robi je na własnej gałęzi `feature/…`
wychodzącej z `main`, potem Pull Request do `main`, który przegląda i scala inna osoba (instrukcja LAB 04, część B).
