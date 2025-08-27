# World API (Spring Boot + PostgreSQL)

A minimal CRUD API for the classic **World** database entities: `Country`, `City`, and `CountryLanguage`.

## Stack
- Java 17, Spring Boot 3 (Web, Data JPA, Validation)
- Lombok
- PostgreSQL
- springdoc-openapi (Swagger UI)
- Docker & Compose

## Quick start (Docker)
```bash
docker compose up -d --build
# App: http://localhost:8080
# Swagger UI: http://localhost:8080/swagger-ui/index.html
```

The app connects to the `db` service (Postgres 16) with a database named `world` (user/pass `world`).
A tiny seed dataset is added via `data.sql` (USA, New York, English).

## Local dev (without Docker)
- Create a local Postgres `world` DB and user `world`/`world` (or override with env vars).
- Run `mvn spring-boot:run`.

## OpenAPI
An OpenAPI spec lives at `openapi/api.yml`. The app also serves live docs at `/swagger-ui/index.html`.

## Endpoints (examples)
- `GET /api/countries`
- `GET /api/countries/USA`
- `POST /api/countries` (JSON body of `Country`)
- `GET /api/cities`
- `GET /api/cities/by-country/USA`
- `GET /api/country-languages/by-country/USA`

## Notes
This is a simplified mapping of the famous sample schema. For brevity:
- `Country.capital` is stored as a city ID (integer) rather than a full relation.
- We use `ddl-auto=update` instead of migrations. For production, add Flyway/Liquibase.
