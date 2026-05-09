---
name: java-spring-boot-cursor-skills
description: Generates production-grade Java Spring Boot 3.x code for layered applications and microservices. Use when prompts mention Java, Spring Boot, Spring Framework, Spring Cloud, JPA, REST APIs, security, validation, Kafka, Eureka, Gateway, Config Server, or Resilience4j.
---

# Java Spring Boot Cursor Skills

## Scope

Use this skill to generate or update backend code in Java 17+ with Spring Boot 3.x and Spring Framework 6.x conventions.

Core defaults:
- Use `jakarta.*` imports, never `javax.*`.
- Prefer layered architecture: controller -> service -> repository -> model -> config.
- Use constructor injection.
- Use records for DTOs and request/response payloads.
- Prefer Spring Boot starters and convention over configuration.

## Generation Workflow

Copy this checklist and track progress:

```markdown
Task Progress:
- [ ] Step 1: Confirm API/use-case requirements
- [ ] Step 2: Create domain + DTO model
- [ ] Step 3: Implement service and repository
- [ ] Step 4: Implement controller + validation
- [ ] Step 5: Add exception handling
- [ ] Step 6: Add tests
- [ ] Step 7: Verify lint/build
```

### Step 1: Confirm requirements

Before writing code, confirm:
- Endpoint path and version (default `/api/v1/...`).
- Request/response schema.
- Success and error status codes.
- Data ownership and persistence behavior.

If details are missing, choose sensible REST defaults and state assumptions.

### Step 2: Build model and DTOs

- Use entities only for persistence concerns.
- Use Java records for API input/output DTOs.
- Put Bean Validation annotations on DTO fields (`@NotNull`, `@Size`, `@Email`, etc.).
- Avoid leaking entity objects directly from controllers.

### Step 3: Build service and repository

- Keep business logic in service classes, not controllers.
- Use Spring Data JPA repositories with derived queries first.
- Return `Optional<T>` for nullable single-result repository queries.
- Mark read-only query methods with `@Transactional(readOnly = true)`.

### Step 4: Build REST controller

- Use plural resource names and API versioning (`/api/v1/users`).
- Use `@Valid` on request payloads.
- Return proper HTTP status codes (`201 Created` + `Location` for create, `204 No Content` for delete when appropriate).

### Step 5: Add global error handling

- Use `@RestControllerAdvice` with `@ExceptionHandler`.
- Prefer consistent error payloads via `ProblemDetail`.

### Step 6: Add tests

- Unit tests: JUnit 5 + Mockito for service logic.
- Slice tests: `@WebMvcTest` for controllers, `@DataJpaTest` for repositories when needed.
- Integration tests: `@SpringBootTest`, and prefer Testcontainers for external dependencies.

### Step 7: Validate quality

- Ensure no secrets in code or config.
- Ensure no `RestTemplate` for new synchronous clients; use `RestClient` or `WebClient`.
- Ensure timeout + resilience strategy for remote calls.

## Microservices Rules

When generating service-to-service code:
- Use service discovery names (`http://inventory-service`) with load balancing.
- Add timeout, retry, and circuit breaker for remote calls.
- For async workflows, use Kafka events and design consumers to be idempotent.
- Keep gateway thin (routing and cross-cutting concerns only).

## Output Format

When producing code for the user:
1. Start with one sentence of context.
2. Provide complete, compilable code snippets/files.
3. Explain key decisions briefly (why this annotation/pattern).
4. Mention related concerns only if they affect correctness (security, performance, observability).

## Additional Resources

- Detailed checklist: [checklist.md](checklist.md)
- Concrete templates and examples: [examples.md](examples.md)
