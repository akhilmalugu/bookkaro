# BookKaro

BookKaro is a Java and Spring Boot project for building a venue-booking backend. I am using it to deepen my backend engineering fundamentals while developing the practices needed to evolve a small application into a reliable, production-minded service.

The project is under active development. The current implemented catalog features include admin APIs for creating venues, screens, and seats; booking workflows and other capabilities are future work.

## Current features

- Create a venue through a REST endpoint.
- Create a screen associated with an existing venue.
- Create seats associated with an existing screen.
- Validate the request and persist venue data with Spring Data JPA.
- Store venue records in PostgreSQL.
- Inherit creation and update timestamps from a shared JPA base entity.
- Configure Spring Data JPA auditing, currently using `System` as the auditor.
- Run PostgreSQL and pgAdmin locally with Docker Compose.

## Technology

- Java 21
- Spring Boot
- Spring Web MVC and Jakarta Bean Validation
- Spring Data JPA / Hibernate
- PostgreSQL
- Maven
- Docker Compose and pgAdmin

## Run locally

Prerequisites: Java 21 and Docker with the Compose plugin.

1. Start PostgreSQL and pgAdmin:

   ```bash
   docker compose up -d
   ```

2. Ensure the datasource settings in `src/main/resources/application.properties` match the local PostgreSQL settings in `compose.yaml`.

3. Start the application:

   ```bash
   ./mvnw spring-boot:run
   ```

The API runs on port `8080`. pgAdmin is available at [http://localhost:5050](http://localhost:5050); its local development login defaults are configured in `compose.yaml` and can be overridden with `PGADMIN_DEFAULT_EMAIL` and `PGADMIN_DEFAULT_PASSWORD`.

## API

### Create a venue

`POST /api/admin/venues`

```http
Content-Type: application/json
```

```json
{
  "name": "Ak",
  "city": "TX",
  "address": "Example address"
}
```

The endpoint responds with `201 Created` and the saved venue, including its generated ID.

### Create a screen

`POST /admin/venues/{venueId}/screens`

```json
{
  "name": "Screen 1",
  "seatsPerRow": 20,
  "rowCount": 20
}
```

The venue must already exist. Screen names are unique within each venue. The endpoint responds with `201 Created` and the saved screen.

### Create a seat

`POST /admin/venues/{venueId}/screens/{screenId}/seats`

```json
{
  "rowLabel": "A",
  "number": 1,
  "category": "REGULAR"
}
```

The screen must belong to the specified venue. Seat numbers must be positive and no greater than the screen's `seatsPerRow`; seat positions must be unique within a screen. `category` accepts `REGULAR`, `PREMIUM`, or `RECLINER`; if omitted, it defaults to `REGULAR`.

## Project structure

```text
src/main/java/com/MyProject/bookkaro/
├── catalog/
│   ├── api/          # HTTP controllers and request/response DTOs
│   ├── domain/       # JPA entities and auditing configuration
│   ├── repository/   # Spring Data repositories
│   └── service/      # Application/business logic
└── common/domain/    # Shared persistence base classes
```

## Engineering goals

As the project grows, I plan to build out booking and availability workflows, authentication and authorization, stronger automated tests, database migrations, and operational documentation. These are goals, not features currently claimed as implemented.
