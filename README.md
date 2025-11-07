# simple-http-api-java

A Spring Boot REST API (Java 21) providing a small example service with monitoring, metrics and OpenAPI documentation.

Repository: `simple-http-api-java`

Short description: A minimal Spring Boot example API demonstrating REST endpoints, Actuator monitoring, Prometheus metrics and OpenAPI docs.

## Endpoint

- `GET /hello-world?name=alice`

### Behavior
- If first letter of `name` is in A–M (case-insensitive):
  - `200 OK` with body: `{"message":"Hello Alice"}`
- If first letter is in N–Z (case-insensitive), missing, empty, or non-letter:
  - `400 Bad Request` with body: `{"error":"Invalid Input"}`

## Features

- RESTful API with Spring Boot 3.5
- OpenAPI Documentation with Swagger UI
- Health monitoring with Spring Actuator
- Metrics collection with Micrometer
- Prometheus metrics export
- Structured JSON logging with Logstash encoder
- Comprehensive test coverage

## Prerequisites
- Java 21
- Maven 3.8+

## Run
```bash
mvn spring-boot:run
```
Or build and run the JAR:
```bash
mvn clean package
java -jar target/simple-http-api-0.1.0-SNAPSHOT.jar
```

## API Usage
Test the greeting endpoint:
```bash
curl -i "http://localhost:8080/api/v1/hello-world?name=alice"
```

## Available Endpoints

### API Documentation
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI Spec: `http://localhost:8080/v3/api-docs`

### Monitoring
- Health Check: `http://localhost:8080/actuator/health`
- Metrics: `http://localhost:8080/actuator/metrics`
- Prometheus: `http://localhost:8080/actuator/prometheus`

## Testing
Run unit tests:
```bash
mvn test
```

## Assumptions
- Only English letters A–Z are considered for the first-character check
- Input is trimmed; non-letter first characters are treated as invalid
- Response JSON excludes null values

## Monitoring and Metrics

### Health Checks
The application provides detailed health information through Spring Actuator. Access `/actuator/health` to see:
- Application status
- Disk space
- Database status (if configured)

### Metrics
Metrics are collected using Micrometer and can be accessed in two formats:
1. Spring Actuator format: `/actuator/metrics`
2. Prometheus format: `/actuator/prometheus`

Available metrics include:
- JVM metrics (memory, threads, garbage collection)
- System metrics (CPU usage, disk space)
- HTTP request metrics (response times, error rates)
- Application-specific metrics

### Logging
The application uses structured JSON logging with the following features:
- JSON formatted logs for better parsing
- Includes timestamp, thread, logger, and level information
- MDC (Mapped Diagnostic Context) support
- Application name included in logs
- Debug level enabled for application package
