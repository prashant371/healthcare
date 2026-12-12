# HomeCure Backend

Spring Boot REST API foundation for the HomeCure platform.

## Requirements
- Java 21
- Maven 3.9+
- Docker Desktop (for PostgreSQL)

## Start PostgreSQL
From the repository root:

```bash
docker compose -f infra/docker-compose.yml up -d postgres
```

## Run the API
From `backend/`:

```bash
mvn spring-boot:run
```

The API listens on `http://localhost:8080`.
- Health: `http://localhost:8080/actuator/health`
- OpenAPI UI: `http://localhost:8080/swagger-ui.html`
- Active catalogue: `http://localhost:8080/api/v1/services`

Flyway creates the initial service catalogue on first startup.

## Configuration
Use environment variables for deployment:
- `DATABASE_URL`
- `DATABASE_USERNAME`
- `DATABASE_PASSWORD`
- `PORT`

The fallback database password is for local development only. Never use it in staging or production.

## Current implementation boundary
This initial backend increment provides database-backed catalogue reads and health checks. Authentication, booking, matching, finance, messaging and admin APIs are subsequent milestones and must not be represented as production-ready yet.
