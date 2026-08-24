# Issue Tracker

A small full-stack learning project built with **Spring Boot** and **Angular**.

The repository is intended both to become a working application and to act as revision material. The source contains more explanatory comments than would normally be appropriate in production code so that framework behaviour and design decisions remain visible while learning.

## Current milestone

This first slice supports:

- listing issues from a Spring REST API;
- creating a new issue;
- validating incoming API requests;
- returning appropriate HTTP responses;
- storing issues in memory instead of a database;
- displaying issues in Angular;
- creating issues with an Angular reactive form.

There is deliberately **no PostgreSQL, Docker, JPA or Hibernate**. The backend stores issues in a Java `ConcurrentHashMap`, so all changes disappear when Spring restarts.

This is an in-memory persistence implementation, not a Mockito mock. The HTTP/controller/service/JSON/validation path is real application code.

## Technology versions

- Java 21
- Spring Boot 4.1.0
- Maven
- Angular 21.2 (LTS)
- TypeScript 6
- RxJS

## Structure

```text
issue_tracker/
├── backend/     Spring Boot REST API
├── frontend/    Angular application
├── .gitignore
└── README.md
```

## Request flow

```text
Browser
  |
  | HTTP / JSON
  v
Angular component
  |
  v
Angular IssueService
  |
  | GET /api/issues
  | POST /api/issues
  v
Spring IssueController
  |
  v
IssueService
  |
  v
ConcurrentHashMap
```

The controller deals with HTTP concerns. The service owns application behaviour and temporary data access. When a real persistence layer is introduced later, the controller should not need to know whether data comes from memory or a database.

## Prerequisites

### Backend

Install JDK 21 and Maven 3.9+.

```bash
java -version
mvn -version
```

### Frontend

Angular 21 supports Node 20.19+ and supported Node 22 releases. Using an LTS Angular line keeps the learning project modern without requiring the newest Node runtime.

```bash
node --version
npm --version
```

## Run the backend

```bash
cd backend
mvn spring-boot:run
```

It runs at `http://localhost:8080`.

Endpoints:

```text
GET  /api/issues
GET  /api/issues/{id}
POST /api/issues
```

Example POST body:

```json
{
  "title": "Add issue filtering",
  "description": "Allow the UI to filter issues by status.",
  "priority": "MEDIUM"
}
```

The server assigns the ID, initial `TODO` status and timestamp.

## Run the frontend

In another terminal:

```bash
cd frontend
npm install
npm start
```

Open `http://localhost:4200`.

The Angular dev server calls Spring on port 8080. `WebConfig` permits the localhost:4200 origin for local development.

## Run backend tests

```bash
cd backend
mvn test
```

The initial test constructs `IssueService` directly rather than starting Spring. This is a useful reminder that a dependency-injection-friendly service should normally be unit-testable without an ApplicationContext.

## Spring concepts to study in this code

- `@SpringBootApplication`
- component scanning and auto-configuration
- `@RestController` and request mappings
- constructor injection
- `@Service`
- Java records
- request DTOs versus returned resources
- Jakarta Bean Validation and `@Valid`
- `ResponseEntity` and `201 Created`
- the `Location` response header
- `@RestControllerAdvice`
- `ProblemDetail`
- CORS
- plain unit testing with JUnit and AssertJ

## Angular concepts to study in this code

- standalone components
- `bootstrapApplication`
- dependency injection with `inject`
- `provideHttpClient`
- services as API boundaries
- TypeScript interfaces and union types
- Reactive Forms
- validators
- signals
- Observables and `subscribe`
- RxJS `finalize`
- `@if` and `@for` template syntax
- pipes (`date`)

## Sensible next milestones

1. Add status updates.
2. Add delete functionality.
3. Extract the issue form and issue list into separate Angular components.
4. Add Angular routing and an issue details page.
5. Introduce projects and relate issues to projects.
6. Add controller/integration tests.
7. Replace the in-memory store with PostgreSQL and Spring Data JPA when the environment is ready.
8. Add Spring Security after the basic domain and API behaviour are established.
