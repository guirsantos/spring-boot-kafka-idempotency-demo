# spring-boot-sync-async-demo

Spring Boot + Kafka example showing **synchronous vs asynchronous** communication using a simple Orders API with Swagger.

## What this demo does

### Synchronous flow (`POST /orders/sync`)
1. API receives an order request
2. The service **processes payment immediately** (same HTTP request/response)
3. The API responds only after payment processing completes

**Pros:** simple, immediate result.  
**Cons:** request latency increases; failures/timeouts directly impact clients.

### Asynchronous flow (`POST /orders/async`)
1. API receives an order request
2. The service publishes an `OrderCreatedEvent` to Kafka topic `order-created`
3. The API responds immediately (order accepted)
4. A Kafka consumer receives the event and **processes payment in the background**

**Pros:** fast API response, better decoupling, smoother scaling.  
**Cons:** eventual consistency, more moving parts, harder end-to-end tracing.

## When to use which
- Use **sync** when the client needs an immediate, definitive result and the work is quick.
- Use **async** when work is slow/unreliable or you want to decouple services and tolerate spikes.

## Run with Docker

From `spring-boot-sync-async-demo/`:

```bash
docker compose up --build
```

- App: `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui/index.html`

## Test with Swagger

Use Swagger to call:
- `POST /orders/sync`
- `POST /orders/async`

Example request body:

```json
{
  "customerId": "cust-123",
  "productId": "prod-456",
  "quantity": 2,
  "amount": 19.99
}
```

Watch the application logs to see the flow:
- Sync: order -> payment (within the request)
- Async: order -> Kafka publish -> Kafka consume -> payment
