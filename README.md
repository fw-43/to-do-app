# To-Do App

A Spring Boot application for managing to-dos, organised by tag and priority.

## 1. Features
- Create tags with unique names
- Create a to-do with a tag, task and priority
- View a to-do’s details
- Update a to-do’s tag and task
- Raise or lower a to-do’s priority (1 - highest, 99 - lowest)
- Mark a to-do as finished
- Delete a to-do (soft delete: the row is kept and marked with `deletedAt` and `deletedBy`)

## 2. Stack
- Java 21
- Spring Boot 4.1.4
- Thymeleaf 4.1.4
- PostgreSQL 15
- Gradle 9.2.1 (wrapper, Groovy DSL)
- Spotless 8.6.0
- JUnit 5
- GNU Make 4.3

## 3. Run on Local
```bash
rm -rf gradle.lockfile
./gradlew dependencies --write-locks
./gradlew spotlessApply clean build bootRun
```

## 4. OSV-Scanning
```bash
rm -rf gradle.lockfile
./gradlew dependencies --write-locks
osv-scanner scan source -L gradle.lockfile
```

## 5. Project Structure
```
src/main/java/com/fw/todoapp
├── bootstrap       # Configs and main
├── constants       # Shared constants
├── domain
│   ├── dtos        # Response objects
│   └── entities    # JPA entities
├── repositories    # Data access
├── usecases        # One package per use case
├── utils           # Helpers such as entity-to-DTO mapping
└── web             # API and view controllers
```