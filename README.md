
# Issue Tracking System — Microservices

A simple Spring Boot microservices backend based on the topics taught in week 3 of DTA Engineering Bootcamp for an Issue Tracking System: users create projects, create issues under those projects, and assign issues to users. Built with Spring Boot, Spring Cloud (Eureka + Gateway), and MySQL. No frontend.

## Services

| Service | Port | Purpose |
|---|---|---|
| `discovery-service` | 8761 | Eureka Server — service registry |
| `gateway-service` | 8080 | Spring Cloud Gateway — single entry point, routes to services |
| `user-service` | 8081 | Sign up, login, user lookup |
| `project-service` | 8082 | Create/update/delete/list projects |
| `issue-service` | 8083 | Create/update/list issues |

Each service (except the gateway and discovery server) has its own MySQL schema: `user_db`, `project_db`, `issue_db`. Schemas are auto-created on first run (`createDatabaseIfNotExist=true`)if not go through the SQL and create , tables are managed by Hibernate (`ddl-auto=update`).

## Architecture

```
REST Client → API Gateway (8080) → Eureka-discovered routes → user-service / project-service / issue-service
                                                                      ↓ (RestTemplate, load-balanced)
                                                              issue-service (inter-service calls)
```

- `user-service` and `project-service` call `issue-service` directly (via Eureka + `@LoadBalanced` `RestTemplate`) to fulfil endpoints like `/api/users/{userId}/issues` and `/api/projects/{projectId}/issues`.
- The gateway routes `/api/users/**`, `/api/projects/**`, `/api/issues/**` to the respective service by service name (`lb://USER-SERVICE`, etc.), resolved via Eureka — no hardcoded ports.

## Prerequisites

- Java 17
- Maven
- MySQL running locally on `3306` with user `root` / password `root` (or edit the `spring.datasource.*` properties in each service's `application.properties`)

## Running

```bash
Run in STS tool 
```

Confirm registration at the Eureka dashboard: `http://localhost:8761` should list `USER-SERVICE`, `PROJECT-SERVICE`, `ISSUE-SERVICE`, `GATEWAY-SERVICE`.

## API Documentation (Swagger)

Each service exposes its own Swagger UI directly:

- User Service: `http://localhost:8081/swagger-ui.html`
- Project Service: `http://localhost:8082/swagger-ui.html`
- Issue Service: `http://localhost:8083/swagger-ui.html`

## Endpoints

### User Service — `/api/users`
| Method | Path | Description |
|---|---|---|
| POST | `/api/users` | Sign up / create a new user |
| POST | `/api/users/login` | Login |
| GET | `/api/users` | List all users |
| GET | `/api/users/{userId}` | Get user by ID |
| GET | `/api/users/{userId}/issues` | Issues assigned to a user (inter-service call) |
| GET | `/api/users/username/{username}/issues` | Issues assigned to a user by name (inter-service call) |

### Project Service — `/api/projects`
| Method | Path | Description |
|---|---|---|
| POST | `/api/projects` | Create a project |
| GET | `/api/projects` | List all projects |
| GET | `/api/projects/{projectId}` | Get project by ID |
| PUT | `/api/projects/{projectId}` | Update a project |
| DELETE | `/api/projects/{projectId}` | Delete a project |
| GET | `/api/projects/owner/{ownerId}` | Projects owned by a user |
| GET | `/api/projects/{projectId}/issues` | Issues in a project (inter-service call) |
| GET | `/api/projects/projectName/{projectName}/issues` | Issues in a project by name (inter-service call) |

### Issue Service — `/api/issues`
| Method | Path | Description |
|---|---|---|
| POST | `/api/issues` | Create an issue |
| GET | `/api/issues` | List all issues |
| GET | `/api/issues/{id}` | Get issue by ID |
| PUT | `/api/issues/{id}` | Update an issue |
| GET | `/api/issues/project/{projectId}` | Issues within a project |
| GET | `/api/issues/owner/{ownerId}` | Issues created by a user |
| GET | `/api/issues/assignee/{assigneeId}` | Issues assigned to a user |

## Folder Structure

Each service follows the same layout:

```
<service-name>/
├── pom.xml
└── src/main/
    ├── java/com/deloitte/issuetracker/<service>/
    │   ├── <Service>Application.java
    │   ├── controller/
    │   ├── dto/
    │   ├── entity/
    │   ├── exception/
    │   ├── repository/
    │   └── service/
    └── resources/
        └── application.properties
```

## Tech Stack

- Spring Boot 3.2.5 / Java 17
- Spring Cloud 2023.0.1 (Eureka Server & Client, Gateway, LoadBalancer)
- Spring Data JPA + MySQL
- springdoc-openapi (Swagger UI)
- Lombok
README.md
Displaying README.md.
