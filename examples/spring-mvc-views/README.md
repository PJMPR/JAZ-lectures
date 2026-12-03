# Spring MVC Views

Projekt demonstracyjny do wykładu 10. Pokazuje renderowanie widoków Thymeleaf, przekazywanie danych przez `Model`, nawigację między listą, szczegółami i formularzem, walidację oraz Post/Redirect/Get z komunikatem flash.

Uruchomienie:

```shell
mvn spring-boot:run
```

Aplikacja będzie dostępna pod adresem `http://localhost:8090`. Dane są przechowywane w pamięci i zerują się po restarcie.

Najważniejsze ścieżki:

- `GET /` — strona startowa;
- `GET /courses` — lista kursów;
- `GET /courses/{id}` — szczegóły kursu;
- `GET /courses/new` — formularz;
- `POST /courses` — walidacja, zapis i przekierowanie do szczegółów.
