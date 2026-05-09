# Java Spring Boot Generation Checklist

Use this checklist when generating or reviewing Spring Boot code.

## Platform Baseline

- [ ] Java 17+ is used.
- [ ] Spring Boot 3.x / Spring Framework 6.x compatible APIs are used.
- [ ] `jakarta.*` imports are used where applicable.

## Architecture and Layering

- [ ] Controller, service, repository, and model responsibilities are separated.
- [ ] Constructor injection is used (no field injection).
- [ ] DTOs are records unless mutability is required.
- [ ] Persistence entities are not leaked in API contracts.

## REST API Design

- [ ] Routes are versioned and plural (for example `/api/v1/orders`).
- [ ] Correct HTTP methods and status codes are used.
- [ ] Create endpoints return `201 Created` with `Location` when appropriate.
- [ ] Validation is enforced with `@Valid` and Bean Validation annotations.

## Data Access

- [ ] Repository methods are clear and prefer derived queries first.
- [ ] `Optional<T>` is used for nullable single-result retrieval.
- [ ] Read-only operations use `@Transactional(readOnly = true)`.
- [ ] Potential N+1 query risk is considered for collection loading.

## Error Handling and Security

- [ ] `@RestControllerAdvice` centralizes exception mapping.
- [ ] Error responses are consistent (prefer `ProblemDetail`).
- [ ] No secrets/tokens/passwords are committed or logged.
- [ ] Password logic (if present) uses BCrypt hashing.

## Inter-Service Communication

- [ ] New synchronous clients use `RestClient` or `WebClient`.
- [ ] Remote calls have explicit timeouts.
- [ ] Resilience patterns (retry/circuit breaker) are present when needed.
- [ ] Kafka consumers are idempotent for at-least-once delivery.

## Test Coverage

- [ ] Unit tests cover business logic branches.
- [ ] Controller behavior is covered via `@WebMvcTest` or integration tests.
- [ ] Repository behavior is covered where query logic is non-trivial.
- [ ] Integration tests use Testcontainers for external systems.
