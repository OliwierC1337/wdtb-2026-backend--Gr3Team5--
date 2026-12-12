# WdTB-2026-Backend

Szablon projektu laboratoryjnego z przedmiotu **Wprowadzenie do technologii backendowych** (Uniwersytet WSB Merito Wrocław).

Materiały przygotował: **Wojciech Koszela**, prowadzący

[![LinkedIn](https://img.shields.io/badge/LinkedIn-Wojciech%20Koszela-0A66C2?logo=linkedin&logoColor=white)](https://www.linkedin.com/in/wkoszela/)
[![GitHub](https://img.shields.io/badge/GitHub-wkoszela-181717?logo=github&logoColor=white)](https://github.com/wkoszela)
[![E-mail](https://img.shields.io/badge/E--mail-wojciech.koszela%40wroclaw.merito.pl-C8102E)](mailto:wojciech.koszela@wroclaw.merito.pl)

**Dokumentacja: [wkoszela.github.io/WdTB-2026-Backend--projectname--](https://wkoszela.github.io/WdTB-2026-Backend--projectname--/)**
(instrukcje: [LAB 01](https://wkoszela.github.io/WdTB-2026-Backend--projectname--/lab01.html),
[LAB 02](https://wkoszela.github.io/WdTB-2026-Backend--projectname--/lab02.html),
[LAB 03](https://wkoszela.github.io/WdTB-2026-Backend--projectname--/lab03.html),
[LAB 04](https://wkoszela.github.io/WdTB-2026-Backend--projectname--/lab04.html),
[LAB 05](https://wkoszela.github.io/WdTB-2026-Backend--projectname--/lab05.html)).
Są tam instrukcje do zajęć, wymagania, zasady zaliczenia i opis reguł projektu.
**Arkusz zespołów (Excel): [otwórz w SharePoint](https://m365ht-my.sharepoint.com/:x:/g/personal/wojciech_koszela_wroclaw_merito_pl/IQCEEPWN_2owS6zMeDfSfeG-AXpOGAC7AgOlj9SAudd8Y0w?e=S2s4H9)**, zakładka Waszej grupy.
Te same strony znajdują się w katalogu [`docs/`](docs/index.html); po sklonowaniu repozytorium można je otworzyć lokalnie w przeglądarce.

## W skrócie

- Zespół 3 osoby, jedno repozytorium: **fork** tego szablonu przemianowany na **`WdTB-2026-Backend-<nazwaprojektu>`**.
- Każdy zespół buduje backend własnego projektu: encje i relacje, repozytoria i zapytania, serwisy, REST API.
- **Prezentacja na LAB 02, przy stanowisku:** zespół uruchamia aplikację i pokazuje prowadzącemu na http://localhost:8080 wypełnioną wizytówkę
  projektu (`src/main/resources/static/index.html`, bez `[uzupełnij]`). Wizytówkę wypełniacie na LAB 01.
- Wymagania każdego laboratorium sprawdzają automatyczne testy (reguły projektu) w GitHub Actions. Tag `lab-N` uruchamia reguły laboratorium N.

| Zajęcia | Temat |
|---|---|
| LAB 01 | Start: projekt, aplikacja i opis pomysłu (bez oceny) |
| LAB 02 | Encje JPA i dane startowe (ocena z pokazanego przebiegu w GitHub Actions) |
| LAB 03 | Relacje między tabelami, skończony schemat bazy (można dokończyć w domu; oddanie tagiem `lab-3` do niedzieli 22 listopada 2026, godz. 23:59) |
| LAB 04 | Zapytania: własne pytania inwestora zespołu, gałęzie i Pull Requesty (można dokończyć w domu; oddanie tagiem `lab-4` do niedzieli 6 grudnia 2026, godz. 23:59) |
| LAB 05 | Serwisy i kontrolery REST: API z raportem dla inwestora (oddanie na zajęciach albo tagiem `lab-5` do 3 stycznia 2027) |
| LAB 06 | Rozbudowa: zdarzenia, konfiguracja, zadania cykliczne |
| LAB 07 | Odrabianie |

## Fork: własne repozytorium zespołu

Robi to **jedna osoba z zespołu** (osoba hostująca), pozostałe osoby patrzą i dołączają w kroku 4.

1. **Fork.** Na stronie tego repozytorium kliknijcie **Fork** → *Owner*: Wasze konto → **Create fork**.
   Fork to Wasza kopia szablonu na Waszym koncie; w niej pracuje cały zespół.
2. **Zmiana nazwy.** W forku: *Settings → General → Repository name* → zamieńcie końcówkę `-projectname--`
   na nazwę projektu, np. `WdTB-2026-Backend-kawiarnia` → **Rename**. Nazwa projektu: jedno słowo, małe litery,
   bez polskich znaków. Fork możecie zrobić od razu, a nazwę zmieniacie, gdy zespół wybierze nazwę projektu (LAB 01, krok C3).
3. **Włączenie sprawdzania.** Zakładka **Actions** → *I understand my workflows, go ahead and enable them*.
   W forkach GitHub Actions jest domyślnie wyłączony; bez tego reguły nie będą się uruchamiać.
4. **Zespół.** *Settings → Collaborators → Add people*: pozostałe osoby z zespołu, żeby mogły wysyłać zmiany.
   Zaproszone osoby akceptują zaproszenie (e-mail albo https://github.com/notifications). Prowadzącego nie dodajecie:
   repozytorium jest publiczne, wystarczy link w arkuszu.
5. **[Arkusz zespołów](https://m365ht-my.sharepoint.com/:x:/g/personal/wojciech_koszela_wroclaw_merito_pl/IQCEEPWN_2owS6zMeDfSfeG-AXpOGAC7AgOlj9SAudd8Y0w?e=S2s4H9).** Jedna osoba wpisuje cały zespół w zakładce swojej grupy: nazwa projektu, link do repozytorium,
   **krótki opis** (1–2 zdania: jaki problem rozwiązujecie i dla kogo) i dane trzech osób.

O czym łatwo zapomnieć:

- **Nowe materiały.** Na początku każdych zajęć: na stronie forka **Sync fork → Update branch**, potem w IntelliJ
  *Git → Pull*.

## Projekt w IntelliJ IDEA

Wymagania: JDK 21 lub nowsze, IntelliJ IDEA (Maven i Git są wbudowane), konto na GitHubie. Docker nie jest potrzebny.

### Pobranie projektu

1. *File → New → Project from Version Control* (na ekranie powitalnym: **Clone Repository**).
2. URL: `https://github.com/<login>/WdTB-2026-Backend-<nazwaprojektu>.git` → **Clone** → **Trust Project**.
3. IntelliJ rozpozna projekt Maven i pobierze zależności (pasek postępu na dole okna, za pierwszym razem kilka minut).
4. Brak JDK? *File → Project Structure → Project → SDK → Download JDK* → wersja 21 lub nowsza.

### Uruchomienie aplikacji

1. Otwórzcie klasę `ProjektApplication` (po zmianie nazwy: `<NazwaProjektu>Application`).
2. Kliknijcie zieloną strzałkę obok metody `main` → *Run 'ProjektApplication'*.
3. W oknie *Run* na dole poczekajcie na `Started ProjektApplication in … seconds`.
4. Otwórzcie http://localhost:8080 (strona startowa) i http://localhost:8080/h2-console (baza danych:
   JDBC URL `jdbc:h2:file:./data/wdtb`, użytkownik `sa`, hasło puste).

Kolejne uruchomienia: przycisk *Run* (zielona strzałka) na górnym pasku. Po każdej zmianie w kodzie, `data.sql`
albo `application.properties` zrestartujcie aplikację: *Rerun* w oknie *Run*. Zatrzymanie: czerwony kwadrat.

Tabele tworzy Hibernate z encji przy każdym starcie, a potem wczytuje dane z `src/main/resources/data.sql`.
Dane dopisane ręcznie w konsoli H2 znikają po restarcie; to, co ma zostać, dopiszcie do `data.sql`.

| Problem | Rozwiązanie |
|---|---|
| `Port 8080 was already in use` | aplikacja już działa: zatrzymajcie poprzednie uruchomienie (czerwony kwadrat) |
| czerwone importy po zmianie `pom.xml` | panel *Maven* → *Reload All Maven Projects* (albo ikona *Load Maven Changes*) |
| po zmianie nazwy klasy startowej *Run* nie działa | uruchomcie nową klasę strzałką obok `main`; stara konfiguracja wskazuje nieistniejącą klasę |

### Testy i reguły projektu

| Co | Jak |
|---|---|
| testy i reguły dla laboratorium z `<lab>` w `pom.xml` | panel *Maven* (prawa krawędź okna) → *Lifecycle* → dwuklik na *verify* |

Wynik jest w oknie *Run*: przy każdej regule zielony albo czerwony znak, a przy czerwonej opis, co poprawić.
W GitHub Actions przebieg „Testy i reguły” ma etapy *Ocena 4 · reguły obowiązkowe* i *Ocena 5 · warunki dodatkowe*, a od LAB 03 także pierwszy etap *Ocena 3 · reguły podstawowe*.

## Co zmodyfikować na LAB 01

Nazwę projektu w repozytorium, pakiecie, klasie startowej i `artifactId` zmieniacie, gdy zespół wybierze nazwę (LAB 01, krok C3).

| Plik | Zmiana | Reguła |
|---|---|---|
| pakiet `systemobslugiautomyjni` | *Refactor → Rename* na pakiecie → `pl.wsb.<nazwaprojektu>` | R1.01 |
| `ProjektApplication.java` | *Refactor → Rename* na klasie → `<NazwaProjektu>Application` | R1.01 |
| `pom.xml`, `<artifactId>` | `wdtb-2026-backend-<nazwaprojektu>` | R1.01 |
| `pom.xml`, `<version>` | `1.0.0-<nrindeksu1>-<nrindeksu2>-<nrindeksu3>` | R1.05 |
| `src/main/resources/data.sql` | konta wszystkich osób z zespołu (wzór w komentarzu na końcu pliku) | R1.03 |
| `src/main/resources/static/index.html` | wizytówka projektu: zastąpcie wszystkie `[uzupełnij]` | R1.04 |

Na LAB 01 wystarczy, że zmiany zacommituje jedna osoba z zespołu. Zmiany wysyłacie bezpośrednio na `main`
(*Git → Commit*, potem *Push*); przed pracą zróbcie *Git → Pull*.
Nie zmieniajcie katalogu `src/test/java/pl/wsb/rules` ani `.github/workflows`: tam są reguły, którymi sprawdzamy projekt.

Szczegóły krok po kroku: `docs/lab01.html`.

## Co zmodyfikować na LAB 02

Instrukcja krok po kroku: `docs/lab02.html`. Zespół pracuje razem **na jednym laptopie**.

| Plik | Zmiana | Reguła |
|---|---|---|
| `pom.xml`, `<lab>` | `1` → `2` (od razu commit i push) | włącza R2.xx |
| `pl.wsb.<projekt>.<moduł>.entity` | 3 własne encje (`@Entity`) bez relacji; enumy i klasy `@Embeddable` w tych samych pakietach | R2.01–R2.02 |
| typy pól | kwoty w `BigDecimal` (zalecenie) | — |
| kolumny | co najmniej 4 kolumny poza `id` w każdej tabeli, w tym co najmniej jedna z `nullable = false` | R2.04–R2.05 |
| `src/main/resources/data.sql` | sekcja per tabela, co najmniej 3 wiersze w każdej tabeli; sprawdzenie w konsoli H2 | R2.03 |
| na ocenę 5 | kolumna typu enum z `@Enumerated(EnumType.STRING)` i klasa `@Embeddable` użyta przez `@Embedded` | R2.06–R2.07 |
| `src/main/resources/static/index.html` | w liście zmian: co powstało na LAB 02 | — |

Na koniec zajęć zespół pokazuje prowadzącemu przebieg „Testy i reguły” w zakładce *Actions* dla ostatniego commita na `main`.
Przebieg można uruchomić ręcznie: *Actions* → *Testy i reguły* → *Run workflow* → numer laboratorium `2`.
Opcjonalnie zespół tworzy tag `lab-2` (okno *Git* → *Log* → prawy przycisk na commicie → *New Tag…*, potem *Git → Push* z *Push Tags*).

## Co zmodyfikować na LAB 03

Instrukcja krok po kroku: `docs/lab03.html`. Warunek przystąpienia: skończone LAB 01 i LAB 02
(zielone reguły LAB 01 i LAB 02 z `<lab>2</lab>`).

| Plik | Zmiana | Reguła |
|---|---|---|
| `pom.xml`, `<lab>` | `2` → `3` (od razu commit i push) | włącza R3.xx |
| ocena 3 (minimum) | co najmniej 1 pole `@ManyToOne` z `@JoinColumn(name = "…_id")`; w `data.sql` kolumny kluczy obcych, sekcje tabel nadrzędnych przed podrzędnymi | R3.01–R3.02 |
| ocena 4: trzy rodzaje relacji | co najmniej 2 pola `@ManyToOne`, 1 pole `@OneToMany` z `mappedBy` albo `@JoinColumn`, 1 pole `@OneToOne` z `@JoinColumn` | R3.03–R3.05 |
| ocena 4: skończony schemat | co najmniej 5 własnych tabel, każda połączona relacją, jedna encja wskazuje na `UserAccount`, relacja wiele-do-wielu | R3.06–R3.09 |
| ocena 4: `SCHEMAT.md` | plik z diagramem schematu, generowany przez *Maven → verify*, dodany do commita | R3.10 |
| ocena 5 | `fetch = FetchType.LAZY` na każdej relacji, interfejs `JpaRepository` w `<moduł>.repository` z metodą np. `findByGuest_FullName` | R3.11–R3.12 |
| `src/main/resources/static/index.html` | w liście zmian: co powstało na LAB 03 | — |

Zadanie można oddać na zajęciach albo dokończyć w domu i oddać najpóźniej w niedzielę 22 listopada 2026 do godz. 23:59. Oddanie to tag `lab-3`
(okno *Git* → *Log* → prawy przycisk na commicie → *New Tag…*, potem *Git → Push* z *Push Tags*); ocena wynika z przebiegu
„Testy i reguły” dla tego tagu: zielony etap „Ocena 3” to 3, także „Ocena 4” to 4, wszystkie trzy to 5.

## Co zmodyfikować na LAB 04

Instrukcja krok po kroku: `docs/lab04.html`. Warunek przystąpienia: skończone LAB 01–03.
Propozycje pytań inwestora dla każdego zespołu są w `src/test/java/pl/wsb/rules/lab04/pytania/grupa-<N>-<kod>/<właściciel>__<repozytorium>.md`;
zespół może je zrealizować albo ułożyć własne pytania, a kryteria w obu przypadkach sprawdza pipeline.

| Plik | Zmiana | Reguła |
|---|---|---|
| `pom.xml`, `<lab>` | `3` → `4` (od razu commit i push) | włącza R4.xx |
| ocena 3 (minimum) | co najmniej 4 repozytoria `<Encja>Repository`, każde dla innej encji, w `<moduł>.repository`; pytania P1 (zapytanie pochodne przez relację) i P2 (`@Query` z `JOIN`) jako metody repozytoriów z testami `@DataJpaTest` z `@DisplayName("P1 …")` | R4.01–R4.03 |
| ocena 4 | także pytanie P3 (`GROUP BY` z projekcją) | R4.04 |
| ocena 5: Pull Request | podzielcie pracę: każda osoba swoją część (pytanie i repozytoria) na własnej gałęzi `feature/…` z `main`, scalanej do `main` Pull Requestem (*Create a merge commit*); co najmniej jeden scalony PR; dane testowe w `src/test/resources/sql/` z `@Sql`, nie w `data.sql` | R4.05 |
| `src/main/resources/static/index.html` | w liście zmian: co powstało na LAB 04 | — |

Oddanie tagiem `lab-4` najpóźniej w niedzielę 6 grudnia 2026 do godz. 23:59; ocena wynika z przebiegu „Testy i reguły” dla tego tagu,
tak samo jak w LAB 03.

## Co zmodyfikować na LAB 05

Instrukcja krok po kroku: `docs/lab05.html`. Warunek przystąpienia: skończone LAB 01–04. Wzór: przykład kawiarni w
`src/test/java/pl/wsb/rules/examples/cafe/booking/application`, `…/booking/dto` i `…/booking/web`.

| Plik | Zmiana | Reguła |
|---|---|---|
| `pom.xml`, `<lab>` | `4` → `5` (od razu commit i push) | włącza R5.xx |
| ocena 3 (minimum) | serwis `@Service` w `<moduł>.application` z repozytoriami w konstruktorze (bez `@Autowired` na polach); kontrolery `@RestController` w `<moduł>.web` z GET listy i GET po id, łącznie tyle GET, ile osób; odpowiedzi jako klasy DTO, bez encji; kontroler woła serwis, nie repozytorium | R5.01–R5.05 |
| ocena 4 | tyle części, ile osób (najwyżej trzy): POST z `@Valid @RequestBody` (klasa DTO z walidacją) i odpowiedź 201 (`ResponseEntity.created(…)` albo `@ResponseStatus(HttpStatus.CREATED)`); endpoint raportowy z pytaniem P3 z LAB 04; zmiana albo usunięcie elementu (`@PutMapping`, `@PatchMapping`, `@DeleteMapping`) | R5.06 |
| ocena 5 (integracja; gdy całość robi jedna osoba z zespołu, najwyżej 4; gdy na zajęciach jest tylko jedna osoba, robi swoją część i może otrzymać 5) | `@RestControllerAdvice` z `@ExceptionHandler` zwracającym `ProblemDetail` dla własnego wyjątku; tyle Pull Requestów, ile osób, każdy innego autora i scalony przez kogoś innego; rozmowa przy stanowisku | R5.07–R5.08 |
| `src/main/resources/static/index.html` | w liście zmian: co powstało na LAB 05 | — |

Ocena 5: wszystkie trzy etapy zielone, na zajęciach albo w domu. Pracę dokończoną w domu oddajecie tagiem `lab-5`
do 3 stycznia 2027 (godz. 23:59); obowiązuje ta sama skala ocen.

## Konwencja nazw

| Gdzie | Wzór |
|---|---|
| repozytorium (fork, po zmianie nazwy) | `WdTB-2026-Backend-<nazwaprojektu>` |
| pakiet Javy | `pl.wsb.<nazwaprojektu>` |
| `artifactId` w `pom.xml` | `wdtb-2026-backend-<nazwaprojektu>` |
| `version` w `pom.xml` | `1.0.0-<nrindeksu1>-<nrindeksu2>-<nrindeksu3>` |
