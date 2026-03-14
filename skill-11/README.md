# Skill 11 - Spring Boot API Integration

This project implements the Skill 11 requirements using Spring Boot. It provides REST APIs for:

- Local users (local data)
- Users list (JSONPlaceholder-like data)
- Fake posts (DummyJSON-like data)

## Running the project

1. Install Java 17 and Maven
2. Run:
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```
3. Visit:
   - http://localhost:8080/api/local-users
   - http://localhost:8080/api/users
   - http://localhost:8080/api/posts
