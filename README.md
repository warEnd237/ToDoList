# To-Do List API

A comprehensive REST API for managing to-do tasks built with Spring Boot, PostgreSQL, and documented with Swagger/OpenAPI.

## Features

- ✅ **Create tasks** with title, description, and status
- 📋 **Read all tasks** with optional status filtering
- ✏️ **Update tasks** (title, description, or status)
- 🗑️ **Delete tasks**
- 🔍 **Search tasks** by title keyword
- 📊 **Task statistics** by status
- 📚 **Comprehensive API documentation** with Swagger UI
- 🛡️ **Global exception handling**
- ✅ **Input validation**
- 🏗️ **Clean architecture** following SOLID principles

## Technology Stack

- **Spring Boot 3.5.6** - Main framework
- **Spring Data JPA** - Data persistence
- **PostgreSQL** - Database
- **Lombok** - Reduce boilerplate code
- **Swagger/OpenAPI 3** - API documentation
- **Jakarta Validation** - Input validation
- **Maven** - Dependency management
- **Java 21** - Programming language

## Project Structure

```
src/main/java/com/project/todolist/
├── ToDoListApplication.java          # Main application class
├── config/
│   └── OpenApiConfig.java           # Swagger configuration
├── controller/
│   └── TaskController.java          # REST endpoints
├── dto/
│   ├── TaskCreateRequest.java       # Create task DTO
│   ├── TaskUpdateRequest.java       # Update task DTO
│   └── TaskResponse.java            # Task response DTO
├── exception/
│   ├── ErrorResponse.java           # Error response structure
│   ├── GlobalExceptionHandler.java  # Global exception handling
│   └── TaskNotFoundException.java   # Custom exception
├── model/
│   ├── Task.java                    # Task entity
│   └── TaskStatus.java              # Task status enum
├── repository/
│   └── TaskRepository.java          # Data access layer
└── service/
    └── TaskService.java             # Business logic layer
```

## Prerequisites

- Java 21 or higher
- Maven 3.6+
- PostgreSQL 12+

## Database Setup

1. Install PostgreSQL and create a database:
```sql
CREATE DATABASE todolist_db;
```

2. Create a user (optional):
```sql
CREATE USER todolist_user WITH PASSWORD 'your_password';
GRANT ALL PRIVILEGES ON DATABASE todolist_db TO todolist_user;
```

3. Update `src/main/resources/application.properties` with your database credentials:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/todolist_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

## Running the Application

1. **Clone the repository:**
```bash
git clone <repository-url>
cd ToDoList
```

2. **Build the project:**
```bash
mvn clean compile
```

3. **Run the application:**
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Documentation

Once the application is running, you can access:

- **Swagger UI:** http://localhost:8080/swagger-ui.html
- **OpenAPI JSON:** http://localhost:8080/api-docs

## API Endpoints

### Tasks

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/tasks` | Create a new task |
| GET | `/api/tasks` | Get all tasks (optional status filter) |
| GET | `/api/tasks/{id}` | Get task by ID |
| PUT | `/api/tasks/{id}` | Update task |
| DELETE | `/api/tasks/{id}` | Delete task |
| GET | `/api/tasks/search` | Search tasks by title |
| GET | `/api/tasks/statistics` | Get task statistics |

### Task Status Values

- `TODO` - Task to be done
- `IN_PROGRESS` - Task in progress
- `COMPLETED` - Task completed

## Example Usage

### Create a Task
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Complete project documentation",
    "description": "Write comprehensive API documentation",
    "status": "TODO"
  }'
```

### Get All Tasks
```bash
curl http://localhost:8080/api/tasks
```

### Filter Tasks by Status
```bash
curl http://localhost:8080/api/tasks?status=TODO
```

### Update a Task
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Updated task title",
    "status": "IN_PROGRESS"
  }'
```

### Search Tasks
```bash
curl http://localhost:8080/api/tasks/search?keyword=documentation
```

### Delete a Task
```bash
curl -X DELETE http://localhost:8080/api/tasks/1
```

## Configuration

### Application Properties

Key configuration options in `application.properties`:

```properties
# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/todolist_db
spring.datasource.username=postgres
spring.datasource.password=password

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# Server
server.port=8080

# Swagger
springdoc.api-docs.path=/api-docs
springdoc.swagger-ui.path=/swagger-ui.html
```

## Error Handling

The API provides consistent error responses with the following structure:

```json
{
  "message": "Error description",
  "status": 404,
  "timestamp": "2024-01-15T10:30:00",
  "path": "/api/tasks/1"
}
```

## Validation

Input validation is implemented using Jakarta Validation annotations:

- **Title:** Required, max 255 characters
- **Description:** Optional, max 1000 characters
- **Status:** Must be valid TaskStatus enum value

## Development

### Running Tests
```bash
mvn test
```

### Building for Production
```bash
mvn clean package
java -jar target/ToDoList-0.0.1-SNAPSHOT.jar
```

### Code Style

The project follows:
- **KISS** (Keep It Simple, Stupid)
- **DRY** (Don't Repeat Yourself)
- **SOLID** principles
- Clean code practices
- Proper exception handling
- Comprehensive logging

## Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Support

For support or questions, please contact the development team or create an issue in the repository.
