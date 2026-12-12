# User CRUD API | Postman testing
A Spring Boot REST API for managing user records. The project demonstrates how to exercise a full create, read, update, and delete workflow in Postman and verify the results through HTTP status codes and subsequent requests.

## Tech stack

Java 17 (configured in Maven), Spring Boot 3.2.0, Spring Web, Spring Data JPA, H2, Maven, and Postman.

The controller handles HTTP requests, the service applies the requested changes, and the JPA repository stores records in an in-memory H2 database. Records reset when the application restarts.

## Run locally

From the directory containing `pom.xml`, run the following in PowerShell with JDK 17 installed.

```powershell
.\mvnw.cmd -Dmaven.test.skip=true org.springframework.boot:spring-boot-maven-plugin:3.2.0:run
```

The command starts the API at `http://localhost:8080/api/users` for manual testing.

## API endpoints

| Method | Path | Operation | Expected success |
| --- | --- | --- | --- |
| POST | `/api/users` | Create a user | `201 Created` with the saved user and generated ID |
| GET | `/api/users` | List users | `200 OK` with a JSON array |
| GET | `/api/users/{id}` | Read one user | `200 OK` with the matching user |
| PUT | `/api/users/{id}` | Update a user's name, email, and age | `200 OK` with the updated user |
| DELETE | `/api/users/{id}` | Delete a user | `204 No Content` |

A request to read, update, or delete a user with a missing numeric ID returns `404 Not Found`.

## Postman walkthrough

1. Send a `POST` to `http://localhost:8080/api/users`. In Postman, select **Body → raw → JSON** and use the example below. Check for `201 Created` and copy the generated `id`.
2. Send a `GET` to `/api/users` and confirm the new record appears. Send a `GET` to `/api/users/{id}` with the generated ID and confirm the returned fields match the request.
3. Send a `PUT` to `/api/users/{id}` with the same JSON fields and change `age` to `29`. Check for `200 OK`, then fetch the record again to confirm the change.
4. Send a `DELETE` to `/api/users/{id}` and check for `204 No Content`. Fetch the same ID again and check for `404 Not Found`.

```json
{
  "name": "Sample User",
  "email": "sample.user@example.com",
  "age": 28
}
```
