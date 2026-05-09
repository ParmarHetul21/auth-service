# Java Spring Boot Skill Examples

## Example 1: Create endpoint with validation

### Input prompt

"Create a Spring Boot endpoint to create users with email validation."

### Expected output style

- Adds request/response records.
- Uses `@Valid` in controller.
- Returns `201 Created` with location.
- Routes under `/api/v1/users`.

## Example 2: Service with repository Optional handling

### Input prompt

"Add a service method to fetch user by id and return 404 when missing."

### Expected output style

- Repository returns `Optional<User>`.
- Service maps absence to domain exception.
- Global `@RestControllerAdvice` maps exception to `ProblemDetail` with `404`.

## Example 3: Inter-service call with resilience

### Input prompt

"Call inventory-service from order-service and handle downtime gracefully."

### Expected output style

- Uses load-balanced `RestClient.Builder`.
- Configures timeout and Resilience4j circuit breaker.
- Provides fallback response strategy.

## Example 4: Kafka event consumer

### Input prompt

"Consume order placed events and update inventory."

### Expected output style

- Uses `@KafkaListener`.
- Handles duplicate events safely (idempotency check).
- Uses stable event keys to preserve per-aggregate ordering.

## Example 5: Test-first controller change

### Input prompt

"Add PATCH user email endpoint with tests."

### Expected output style

- Adds `@WebMvcTest` for endpoint contract and validation behavior.
- Adds service unit tests for business rules.
- Uses clear status code behavior (`200` on success, `400/404` on invalid/missing).
