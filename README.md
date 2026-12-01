# Reading Tracker

A Spring Boot 4.2 application for tracking authors and books.

## Requirements

- Java 21
- Maven 3.9+ or the included Maven wrapper

## Run

```bash
./mvnw spring-boot:run
```

The application uses an in-memory H2 database. On an empty database, startup seeds 50 authors with three books each.

## Test

```bash
./mvnw test
```

## Package layout

- `author` contains the author entity and repository.
- `book` contains the book entity.
- `config` contains startup data initialization.
