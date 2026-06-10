# Employee API

A RESTful API for managing employee records, built with Quarkus.

## Prerequisites

- Docker and Docker Compose installed.

## Getting Started

The recommended way to run this project is using Docker Compose to ensure all services (API and MySQL) are correctly configured and connected.

### Running with Docker Compose

1. **Build and start the containers:**
   ```shell
   docker compose -p employee-ch up -d --build
   ```

2. **Access the application:**
   The API will be available at `http://localhost:8080`.

To stop and remove the stack:
```shell
docker compose -p employee-ch down --volumes --remove-orphans
```

## API Documentation

The interactive API documentation (Swagger UI) is available at:
`http://localhost:8080/swagger`

> **Note:** Swagger UI is configured to be always available in this project.

## Authentication

The API uses Basic Authentication. You can use the following default credentials:
- **Username:** `admin`
- **Password:** `password`

## Testing

To run tests within a containerized environment or locally (requires Java 17+ and Maven):
```shell
mvn test
```

## Useful Endpoints

- **Health Check:** `http://localhost:8080/q/health`
- **OpenAPI Schema:** `http://localhost:8080/q/openapi`
  - This endpoint returns the raw OpenAPI document (JSON). In many browsers it will be downloaded as a file, which is expected.
