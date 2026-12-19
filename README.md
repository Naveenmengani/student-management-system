# Student management API

[![Build and tests](https://github.com/Naveenmengani/student-management-system/actions/workflows/checks.yml/badge.svg?branch=main)](https://github.com/Naveenmengani/student-management-system/actions/workflows/checks.yml)

Update a student’s email and department, then fetch the record again to verify the changes. The API checks email format and rejects future birth dates.

**Java 21 · Spring Boot · Spring Data JPA · Bean Validation · H2 / MySQL**

### What to check

A malformed email or a birth date of today or later returns `400`. A valid update keeps the same student ID. Deleting the record returns `204`. Reading the same ID afterwards returns `404`.

[Controller](src/main/java/com/tatastrive/student/StudentController.java) · [HTTP test](tests/http_flow.py) · [OpenAPI](openapi.json)

## Run locally

Use JDK 21 and Maven 3.9. You can also use the included Maven wrapper by replacing `mvn` with `./mvnw` on Linux or macOS, or `.\mvnw.cmd` on Windows. Run from the repository root.

```sh
mvn verify
mvn spring-boot:run
```

Open [the local application](http://127.0.0.1:8081/api/students).
The default H2 database starts empty and resets on restart. Tests use a separate in-memory database.

For an optional MySQL demo, create a new empty database and set `DB_URL`, `DB_USER` and `DB_PASSWORD` in your environment. The default schema mode is `update`. Use a dedicated development database and keep credentials out of Git.

### Run with Docker

Build and run the container from the repository root.

```sh
docker build -t naveen-students .
docker run --rm -p 127.0.0.1:8081:8081 naveen-students
```

Use fictional records for this local learning project. The workflow in `.github/workflows/checks.yml` runs the Maven build on pushes and pull requests.

## API reference

| Method | Route | Result |
| --- | --- | --- |
| POST | `/api/students` | 201 and the new record |
| GET | `/api/students` | 200 and a JSON array |
| GET | `/api/students/{id}` | 200 and one record |
| PUT | `/api/students/{id}` | 200 and the replacement |
| DELETE | `/api/students/{id}` | 204 with no response body |

Invalid data returns 400. A missing ID returns 404. The original `/api/Student/all` and `/api/Student/add` routes are retained.

### Try a request

```sh
curl -i http://127.0.0.1:8081/api/students -H 'Content-Type: application/json' -d '{"name": "Asha Rao", "dept": "Information Technology", "email": "asha@example.com", "dob": "2004-05-12"}'
curl http://127.0.0.1:8081/api/students
```

The controller validates request records, the service manages transactions and the repository persists entities. See `StudentFlowTest` for the complete create, update, read and delete sequence.

The [OpenAPI specification](openapi.json) documents the request and response types for the main routes. Import it into Swagger Editor or an API client to explore them.

## Verified builds

GitHub Actions builds the JAR, starts it with an empty H2 database and runs [HTTP checks](tests/http_flow.py) against it. The workflow saves the JAR after these checks pass. Open the [latest successful main run](https://github.com/Naveenmengani/student-management-system/actions/workflows/checks.yml?query=branch%3Amain+is%3Asuccess) while signed in to GitHub. Build downloads expire after seven days.
