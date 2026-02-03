# Ecommerce Modular Monolith

A modular monolith application built with Spring Boot and Spring Modulith, demonstrating CQRS-style architecture for an ecommerce catalog system.

---

> WARNING!
> 
> Integration tests are going to be skipped if docker (or any other container tool that run testcontainers) is not configured

---

## Table of Contents

- [Architecture Overview](#architecture-overview)
- [Key Design Decisions](#key-design-decisions)
- [Tech Stack](#tech-stack)
- [Getting Started](#getting-started)
- [API Documentation](#api-documentation)
- [Testing](#testing)
- [Observability](#observability)
- [TODOs (Not Implemented Due to Time)](#todos-not-implemented-due-to-time)
- [Follow-ups (Production Enhancements)](#follow-ups-production-enhancements)

## Architecture Overview

This project follows a **Modular Monolith** architecture using Spring Modulith to enforce module boundaries while keeping a single deployable artifact. The application is structured around two main query modules:

```
ecommerce/
│
├── catalogquery/      # Item catalog queries
│   ├── domain/        # Ports & domain models
│   └── internal/      # Adapters (REST, persistence, driver adapters that may be used)
│
└── accountsquery/     # Accounts queries (only sellers by now)
    ├── domain/        # Ports & domain models
    └── internal/      # Adapters (REST, persistence, driver adapters that may be used)
```

### Architectural Patterns

- **Modular Monolith**: Using Spring Modulith for enforced module boundaries and future microservices readiness
- **CQRS Style**: Query-side only implementation with read-optimized models
- **Minimal Hexagonal Architecture**: Simple port-adapter pattern without over-abstraction
- **Read/Write Database Splitting**: Separate datasources for read and write operations, able to add command side easily.

## Key Design Decisions

All architectural decisions are documented in [Architecture Decision Records (ADRs)](docs/adr/README.md):

- [ADR-0001: Modular Monolith Architecture](docs/adr/0001-modular-monolith-architecture.md) - Why we chose Spring Modulith over microservices
- [ADR-0002: CQRS Style Modules](docs/adr/0002-cqrs-style-modules.md) - Separation of read concerns for scalability
- [ADR-0003: Minimal Hexagonal Structure](docs/adr/0003-minimal-hexagonal-structure.md) - Pragmatic ports-and-adapters without over-engineering
- [ADR-0004: PostgreSQL over H2](docs/adr/0004-dropping-in-memory-db-in-favor-of-pgsql.md) - Production-like development environment

## Tech Stack

### Core
- **Java 21** - LTS version
- **Spring Boot 4.0.0** - Framework foundation
- **Spring Modulith 2.0.0** - Modular monolith support
- **PostgreSQL 16** - Production database
- **Flyway** - Database migrations

### Observability
- **Micrometer** - Metrics instrumentation
- **OpenTelemetry** - Distributed tracing
- **Logstash Encoder** - Structured JSON logging
- **Prometheus** - Metrics endpoint exposure
- **Grafana LGTM** - Logs, graphs, traces, and metrics stack

### Testing
- **JUnit 5** - Test framework
- **Mockito** - Mocking library
- **TestContainers** - Integration testing with PostgreSQL
- **DataFaker** - Test data generation
- **JaCoCo** - Code coverage reporting

### Quality & Documentation
- **Spring Validation** - Input validation
- **SpringDoc OpenAPI** - API documentation
- **Hibernate Validator** - Bean validation

## Getting Started

### Prerequisites

- Java 21+ ([SDKMAN](https://sdkman.io/) recommended)
- Docker & Docker Compose
- Make (optional, for convenience commands)

### Quick Start

#### 1. Start dependencies and run migrations

```bash
make run-dev
```

This command will:
- Start PostgreSQL and OTEL collector via Docker Compose
- Run Flyway migrations
- Start the application with `dev` profile

#### 2. Alternative: Manual setup

```bash
# Start infrastructure
make compose-up

# Run migrations
make migrations-local

# Run application
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

### Available Make Commands

```bash
make compose-up         # Start PostgreSQL and OTEL collector
make compose-down       # Stop all containers
make migrations-local   # Run Flyway migrations (local setup)
make migrations         # Run Flyway migrations (custom DB - needs to export database writer variables)
make run-dev            # Start everything (infrastructure + migrations + app - using dev profile)
```

### Environment Variables

The application uses the following environment variables (defaults provided for local dev in .env.sample on repository root):

```bash
# Database
DB_READER_URL=jdbc:postgresql://localhost:5432/ecommerce
DB_READER_USERNAME=root
DB_READER_PASSWORD=root
DB_WRITER_URL=jdbc:postgresql://localhost:5432/ecommerce
DB_WRITER_USERNAME=root
DB_WRITER_PASSWORD=root

# Server
HTTP_PORT=8080

# CORS
CORS_ALLOWED_ORIGINS=http://localhost:8080,http://localhost:8081

# OpenTelemetry (disabled by default)
OTEL_EXPORTER_OTLP_ENABLED=false
OTEL_EXPORTER_OTLP_ENDPOINT=http://localhost:4318
```

## API Documentation

### Base URL

```
http://localhost:8080/api
```

### Endpoints

#### Get Item Details

**Example Request:**

```bash
curl --request GET \
  --url http://localhost:8080/api/v1/catalog/items/5c2e9dd7-f4ce-42c3-8142-e703d5560941
```

**Example Response:**

```json
{
  "id": "5c2e9dd7-f4ce-42c3-8142-e703d5560941",
  "seller": {
    "id": "7f0c20da-171e-47a3-b34d-2a24dc3c6d92",
    "nickname": "FashionHub",
    "reputationLevel": "PLATINUM"
  },
  "title": "Slim Fit Jeans",
  "description": "Modern slim fit jeans with stretch fabric for ultimate comfort. Classic 5-pocket design.",
  "basePrice": 59.99,
  "currency": "USD",
  "condition": "NEW",
  "variations": [
    {
      "id": "2647267b-f5ae-4429-aeb7-d6ab6828ccd3",
      "itemId": "5c2e9dd7-f4ce-42c3-8142-e703d5560941",
      "attributes": {
        "size": "30",
        "inseam": "30"
      },
      "price": 59.99,
      "quantity": 40,
      "sku": "JN-30-30",
      "gtin": "1234567890031"
    },
    {
      "id": "f0a3f64c-4c0b-4a49-9087-bf97e749ffa0",
      "itemId": "5c2e9dd7-f4ce-42c3-8142-e703d5560941",
      "attributes": {
        "size": "32",
        "inseam": "32"
      },
      "price": 59.99,
      "quantity": 60,
      "sku": "JN-32-32",
      "gtin": "1234567890032"
    },
    {
      "id": "e5131d40-66ae-47f4-857e-f2533db6f45b",
      "itemId": "5c2e9dd7-f4ce-42c3-8142-e703d5560941",
      "attributes": {
        "size": "34",
        "inseam": "32"
      },
      "price": 59.99,
      "quantity": 45,
      "sku": "JN-34-32",
      "gtin": "1234567890033"
    }
  ],
  "pictures": [
    {
      "id": "eee32c68-979b-496a-a246-ae0bea50b954",
      "itemId": "5c2e9dd7-f4ce-42c3-8142-e703d5560941",
      "url": "https://example.com/products/jeans-slim-fit.jpg",
      "isThumbnail": true
    },
    {
      "id": "d385378f-821e-4a4f-8816-a9013d4a51a5",
      "itemId": "5c2e9dd7-f4ce-42c3-8142-e703d5560941",
      "url": "https://example.com/products/jeans-detail.jpg",
      "isThumbnail": false
    }
  ]
}
```

### OpenAPI/Swagger UI

Interactive API documentation available at:

```
http://localhost:8080/api/swagger-ui.html
```

OpenAPI spec:

```
http://localhost:8080/api/api-docs
```

## Testing

### Run All Tests

```bash
./mvnw clean test
```

### Test Coverage Report

```bash
./mvnw test jacoco:report
```

View the report at: `target/customReports/index.html`

### Test Structure

- **Unit Tests**: Service layer with Mockito mocks
- **Integration Tests**: Repository layer with TestContainers (PostgreSQL)
- **E2E Tests**: REST API with MockMvc
- **Architecture Tests**: Spring Modulith boundary verification

## Observability

### Health Check

```bash
curl http://localhost:8080/api/actuator/health
```

### Prometheus Metrics

```bash
curl http://localhost:8080/api/actuator/metrics
```

Application metrics are exposed in Prometheus format and include:
- HTTP request metrics (`http.server.requests`)
- JVM metrics (memory, threads, GC)
- Database connection pool metrics
- Custom business metrics via `@Timed` and `@Counted`

### OpenTelemetry

Enable OTEL export to collector:

```bash
export OTEL_EXPORTER_OTLP_ENABLED=true # default to false in case not using compose
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

Access Grafana LGTM stack at: `http://localhost:3000`

### Structured Logging

Application uses structured JSON logging with trace ID propagation:

```json
{
  "@timestamp": "2025-12-19T10:30:00.000Z",
  "level": "INFO",
  "logger_name": "dev.diegolopes.ecommerce.catalogquery.internal.rest.ItemController",
  "message": "Item retrieved successfully",
  "item_id": "550e8400-e29b-41d4-a716-446655440000",
  "seller_id": "7c9e6679-7425-40de-944b-e07fc1f90ae7",
  "trace_id": "a1b2c3d4e5f6g7h8",
  "span_id": "1234567890abcdef"
}
```

### Available Actuator Endpoints

- `/api/actuator/health` - Application health status
- `/api/actuator/info` - Build and application info
- `/api/actuator/metrics` - Available metrics
- `/api/actuator/modulith` - Spring Modulith module information (dev profile)

## TODOs (Not Implemented Due to Time)

These items were planned but not implemented due to assessment time constraints:

### Performance
- [x] **Application Caching** - Caffeine for database calls
- [ ] **HTTP Caching Headers** - ETag and Cache-Control for client-side caching
 
### DevOps
- [ ] **Application Dockerfile** - Multi-stage build for optimized container images
- [ ] **CI/CD Pipeline** - GitHub Actions for automated testing and maybe deployment

### Security
- [ ] **Rate Limiting** - Bucket4j integration for API throttling and abuse prevention
- [ ] **Security Headers** - HSTS, CSP, X-Frame-Options, etc.

### Resilience 
- [ ] **Circuit Breakers** - Resilience4j for inter-module communication protection
- [ ] **Timeout Configuration** - Request-level timeout strategies

## Follow-ups (Production Enhancements)

These improvements would be valuable for a production-ready application, some could be done in dev but would make reviewer testing more complex (e.g. Security auth):

### Scalability
- **CDN Integration** - Serve static assets (images, thumbnails) via CDN
- **Read Replicas** - Additional read replicas with load balancing
- **Centralized Cache** - Instead of local cache used in this assessment
- **Command Side Implementation** - Add write operations with proper CQRS separation
- **Event Sourcing for command mutations** - Implement event log for audit trail and state reconstruction
- **Database Sharding (if application is going to have huge scale)** - Partition data for horizontal scaling

### Observability & Monitoring
- **Custom Business Metrics** - KPIs like items viewed per hour, popular items, popular sellers, etc
- **Distributed Tracing UI** - Jaeger or Zipkin integration for trace visualization
- **Alerting** - Prometheus AlertManager rules for production incidents
- **Log Aggregation** - ELK/EFK stack or cloud-based log management
- **APM Integration** - New Relic, Datadog, or Dynatrace for application performance monitoring

### Security Hardening
- **OAuth2/OIDC** - Integration with identity providers (Auth0, Keycloak)
- **API Gateway** - Centralized authentication, rate limiting, and routing
- **Secrets Management** - Vault or cloud-based secret stores
- **Security Scanning** - OWASP dependency check, container scanning
- **Penetration Testing** - Regular security audits

### Testing & Quality
- **Contract Testing** - Pact or Spring Cloud Contract for API compatibility
- **Performance Testing** - Gatling or JMeter load testing
- **Chaos Engineering** - Failure injection for resilience validation
- **Mutation Testing** - PIT for test effectiveness validation

---
