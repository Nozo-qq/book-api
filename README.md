# Book API

A RESTful API for managing books, built with Java, Spring Boot, and Maven.

## Requirements

- Java 21
- Maven
- Docker
- Docker Compose

## Running the Application with Docker

1. Clone the repository:

   ```bash
   git clone https://github.com/Nozo-qq/book-api.git
   ```

2. Navigate to the project directory:

   ```bash
   cd book-api
   ```

3. Build and start the application:

   ```bash
   docker compose up --build
   ```

4. The application will be available at:

   ```text
   http://localhost:8080
   ```

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/books` | Get all books |
| POST | `/api/books` | Add a new book |
| DELETE | `/api/books/{id}` | Delete a book |

## Continuous Integration (CI)

This project uses **GitHub Actions** for Continuous Integration.

The workflow is configured in `.github/workflows/maven.yml`.

It runs automatically on every push to the repository and performs these steps:

1. Checks out the repository.
2. Sets up Java 21.
3. Builds the application using Maven:

   ```bash
   mvn -B package
   ```

If the build succeeds, the workflow finishes successfully. If an error occurs, GitHub Actions reports a failed workflow.

You can view the workflow results in the **Actions** tab of the GitHub repository.

## Stopping the Application

Press `Ctrl + C` in the terminal, then run:

```bash
docker compose down
```
