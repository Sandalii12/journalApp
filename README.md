# Journal App

A modern end-to-end encrypted journal application built with **Spring Boot 3.4.7** and **MongoDB**, providing secure journaling functionality with user authentication and entry management.

## Overview

Journal App is a REST API-based journaling application that allows users to create, read, update, and delete personal journal entries. The application is built with Spring Boot and uses MongoDB as the database for storing user data and journal entries.

## Features

- **User Management**: Create and manage user accounts with username and password authentication
- **Journal Entry Management**: Create, retrieve, update, and delete journal entries
- **User-Entry Association**: Associate journal entries with specific users using database references
- **Transaction Support**: Transactional operations for data consistency across user and journal entry operations
- **Health Check**: Built-in health check endpoint for monitoring application status
- **MongoDB Integration**: NoSQL database with document-based storage and transaction support

## Technology Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| **Spring Boot** | 3.4.7 | Web framework and dependency injection |
| **Java** | 21 | Programming language |
| **MongoDB** | Latest | NoSQL document database |
| **Spring Data MongoDB** | Latest | MongoDB data access |
| **Lombok** | 1.18.38 | Boilerplate code generation |
| **Maven** | Latest | Build and dependency management |

## Project Structure

```
journalApp/
├── src/
│   ├── main/
│   │   ├── java/com/swan/journalApp/
│   │   │   ├── JournalApplication.java          # Main Spring Boot application class
│   │   │   ├── controller/
│   │   │   │   ├── HealthCheckController.java   # Health check endpoint
│   │   │   │   ├── UserController.java          # User CRUD operations
│   │   │   │   └── JournalEntryController.java  # Journal entry CRUD operations
│   │   │   ├── entity/
│   │   │   │   ├── User.java                    # User entity model
│   │   │   │   └── JournalEntry.java            # Journal entry entity model
│   │   │   ├── repository/
│   │   │   │   ├── UserRepository.java          # User data access layer
│   │   │   │   └── JournalEntryRepository.java  # Journal entry data access layer
│   │   │   └── service/
│   │   │       ├── UserService.java             # User business logic
│   │   │       └── JournalEntryService.java     # Journal entry business logic
│   │   └── resources/
│   │       ├── application.properties           # Application configuration
│   │       ├── static/                          # Static assets
│   │       └── templates/                       # Template files
│   └── test/
│       └── java/com/swan/journalApp/
│           └── JournalAppApplicationTests.java  # Integration tests
├── pom.xml                                      # Maven project configuration
├── mvnw, mvnw.cmd                               # Maven wrapper scripts
└── README.md                                    # This file
```

## Data Models

### User Entity
```java
{
  "_id": ObjectId,
  "userName": String (unique, required),
  "password": String (required),
  "journalEntries": [DBRef to JournalEntry]
}
```

### Journal Entry Entity
```java
{
  "_id": ObjectId,
  "title": String (required),
  "content": String,
  "date": LocalDateTime
}
```

## API Endpoints

### Health Check
- **GET** `/health-check` - Returns application health status
  - Response: `"ok"`

### User Management (`/user`)
- **GET** `/user` - Retrieve all users
  - Response: `List<User>`

- **POST** `/user` - Create a new user
  - Request Body: `User { userName, password }`
  - Response: `201 Created`

- **PUT** `/user/{userName}` - Update an existing user
  - Path Parameter: `userName`
  - Request Body: `User { userName, password }`
  - Response: `204 No Content`

### Journal Entry Management (`/journal`)
- **GET** `/journal/{userName}` - Retrieve all journal entries for a user
  - Path Parameter: `userName`
  - Response: `List<JournalEntry>`

- **POST** `/journal/{userName}` - Create a new journal entry for a user
  - Path Parameter: `userName`
  - Request Body: `JournalEntry { title, content }`
  - Response: `201 Created`

- **GET** `/journal/id/{myId}` - Retrieve a specific journal entry by ID
  - Path Parameter: `myId` (ObjectId)
  - Response: `JournalEntry`

- **PUT** `/journal/id/{userName}/{myId}` - Update a journal entry
  - Path Parameters: `userName`, `myId`
  - Request Body: `JournalEntry { title, content }`
  - Response: `200 OK`

- **DELETE** `/journal/id/{userName}/{myId}` - Delete a journal entry
  - Path Parameters: `userName`, `myId`
  - Response: `204 No Content`

## Prerequisites

- **Java 21** or higher
- **Maven 3.6+**
- **MongoDB** (local or cloud instance)

## Installation & Setup

### 1. Clone the Repository
```bash
git clone <repository-url>
cd journalApp
```

### 2. Configure MongoDB Connection
Edit `src/main/resources/application.properties` with your MongoDB credentials:
```properties
spring.data.mongodb.uri=mongodb+srv://<username>:<password>@<cluster-url>/?retryWrites=true&w=majority&appName=<app-name>
spring.data.mongodb.database=journaldb
spring.data.mongodb.auto-index-creations=true
```

### 3. Build the Project
```bash
mvn clean install
```

### 4. Run the Application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080` by default.

## Usage Examples

### Create a User
```bash
curl -X POST http://localhost:8080/user \
  -H "Content-Type: application/json" \
  -d '{"userName": "john_doe", "password": "secure_password"}'
```

### Create a Journal Entry
```bash
curl -X POST http://localhost:8080/journal/john_doe \
  -H "Content-Type: application/json" \
  -d '{"title": "My First Entry", "content": "This is my first journal entry."}'
```

### Retrieve All Entries for a User
```bash
curl -X GET http://localhost:8080/journal/john_doe
```

### Update a Journal Entry
```bash
curl -X PUT http://localhost:8080/journal/id/john_doe/<entry-id> \
  -H "Content-Type: application/json" \
  -d '{"title": "Updated Title", "content": "Updated content."}'
```

### Delete a Journal Entry
```bash
curl -X DELETE http://localhost:8080/journal/id/john_doe/<entry-id>
```

### Health Check
```bash
curl -X GET http://localhost:8080/health-check
```

## Key Features Explained

### Transaction Management
The application enables Spring Transaction Management with MongoDB support. The `JournalEntryService.saveEntry()` method uses `@Transactional` annotation to ensure atomicity when creating entries and updating user references.

### Database References
The `User` entity uses MongoDB `@DBRef` to maintain a relationship with `JournalEntry` documents, allowing efficient querying of a user's entries.

### Unique Constraints
The `userName` field in the User entity is indexed with a unique constraint to prevent duplicate usernames.

### Automatic Timestamps
Journal entries automatically capture the creation timestamp using `LocalDateTime.now()` when saved.

## Build & Deployment

### Using Maven Wrapper
```bash
# Windows
mvnw.cmd clean install
mvnw.cmd spring-boot:run

# Linux/Mac
./mvnw clean install
./mvnw spring-boot:run
```

### Create JAR Artifact
```bash
mvn clean package
java -jar target/journalApp-0.0.1-SNAPSHOT.jar
```

## Testing

Run the test suite:
```bash
mvn test
```

Test class: `JournalAppApplicationTests.java`

## Configuration

### Spring Boot Properties (`application.properties`)
- `spring.data.mongodb.uri` - MongoDB connection string
- `spring.data.mongodb.database` - Database name
- `spring.data.mongodb.auto-index-creations` - Enable automatic index creation

### Java Version
- Set to Java 21 in `pom.xml`

## Security Considerations

> **Note**: This is an E2EE (End-to-End Encrypted) Journal App in concept. Currently, the passwords are stored in plain text. For production use, implement:
> - Password hashing (bcrypt/PBKDF2)
> - JWT token-based authentication
> - Input validation and sanitization
> - HTTPS/TLS encryption
> - Rate limiting

## Development Roadmap

Potential future enhancements:
- [ ] User authentication and authorization
- [ ] Encryption for journal content
- [ ] Search functionality
- [ ] Tags and categories for entries
- [ ] Export entries to PDF/JSON
- [ ] User preferences and settings
- [ ] API documentation (Swagger/OpenAPI)

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Contact & Support

For issues, questions, or suggestions, please open an issue on the repository or contact the development team.

---

**Last Updated**: November 2025  
**Application Version**: 0.0.1-SNAPSHOT  
**Status**: Development
