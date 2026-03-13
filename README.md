# Pet Manager API

A simple Spring Boot REST API for managing pet entities.

## Features

- Full CRUD operations for Pets.
- Input validation (e.g., age >= 0, mandatory name and species).
- In-memory data storage (easily interchangeable with other databases).
- Layered architecture (Controller, Service, Repository, DTO).
- Global Exception Handling with Problem Details (RFC 7807).
- Interactive API Documentation with Swagger UI / OpenAPI 3.

## Requirements

- Java 17 or higher (tested with Java 25).
- Maven 3.x.

## Getting Started

### 1. Build the project
```bash
./mvnw clean install
```

### 2. Run the application
```bash
./mvnw spring-boot:run
```

### 3. API Documentation
Once the application is running, you can access the Swagger UI at:
`http://localhost:8080/swagger-ui.html`

## Available Endpoints

- `GET /pets`: List all pets (optional `species` filter).
- `GET /pets/{id}`: Get pet by ID.
- `POST /pets`: Create a new pet.
- `PUT /pets/{id}`: Fully update a pet.
- `PATCH /pets/{id}`: Partially update a pet.
- `DELETE /pets/{id}`: Delete a pet.

## Design Decisions

- **Test Isolation**: Tests use `@DirtiesContext` to ensure a clean state for each test without bloating the production API with cleanup methods.
- **DTOs & Mappers**: Used to isolate external API contracts from internal storage models, facilitating future database swaps (e.g., to MongoDB as planned).
