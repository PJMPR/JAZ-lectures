# JAZ Lectures

Portal interaktywnych wykładów dla przedmiotu Java Zaawansowana.

Dostępne wykłady:

- „Generyki i wildcardy” — `lectures/generics/index.html`;
- „Wyrażenia lambda” — `lectures/lambdas/index.html`.
- „Stream API” — `lectures/streams/index.html`;
- „Refleksja i badanie definicji klas” — `lectures/reflection/index.html`.
- „Adnotacje w Javie” — `lectures/annotations/index.html`.
- „Wprowadzenie do Spring” — `lectures/spring-intro/index.html`.
- „DTO, record i klient HTTP” — `lectures/http-dto-records/index.html`.
- „ORM i Spring Data JPA” — `lectures/spring-data-jpa/index.html`.
- „Kontrolery w Spring” — `lectures/spring-controllers/index.html`.
- „Spring MVC i widoki” — `lectures/spring-mvc-views/index.html`.

## Uruchomienie strony

Strona nie wymaga procesu budowania. Otwórz główny `index.html` albo uruchom dowolny lokalny serwer HTTP,
np. z poziomu IDE. Nawigacja działa klawiszami strzałek, `Home`, `End`; klawisz `F` przełącza pełny ekran.

## Publikacja na GitHub Pages

Workflow `.github/workflows/deploy-pages.yml` publikuje stronę automatycznie po każdym wysłaniu
zmian na gałąź `main`. Można go również uruchomić ręcznie z zakładki **Actions**.

Przy pierwszym wdrożeniu wybierz w repozytorium **Settings → Pages → Source → GitHub Actions**.
Po zakończeniu akcji portal będzie dostępny pod adresem:

`https://pjmpr.github.io/JAZ-lectures/`

Pliki używają ścieżek względnych, więc strona działa również w repozytorium projektowym
pod adresem `https://<użytkownik>.github.io/<repozytorium>/`.

## Przykłady Java

Projekty Maven znajdują się w katalogu `examples`. Wymagają Java 21.

Projekt `examples/spring-intro` pokazuje kontener IoC i dependency injection bez Spring Boot.

Projekt `examples/http-client` pokazuje rekordy DTO, konfigurację, budowanie URI i klienta HTTP.

Projekt `examples/spring-data-jpa` pokazuje mapowanie encji, relację i repozytoria Spring Data JPA z PostgreSQL.

Projekt `examples/spring-controllers` pokazuje kontrolery REST, mapowanie URL, parametry żądania, rekordy DTO i walidację.

Projekt `examples/spring-mvc-views` pokazuje widoki Thymeleaf, przekazywanie modelu, formularze, walidację i nawigację z Post/Redirect/Get.
