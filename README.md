# Technical Test

## Requirements

* Java 17
* MySQL 8+
* Gradle

## Database Setup

Create a MySQL database:

```sql
CREATE DATABASE technical_test;
```

Update database configuration in `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/evd
spring.datasource.username=root
spring.datasource.password=your_password
```

## Run Application

Using Gradle:

```bash
./gradlew bootRun
```

Or build and run:

```bash
./gradlew build
java -jar build/libs/TechnicalTest-0.0.1-SNAPSHOT.jar
```

Application will start on:

```text
http://localhost:8080
```

## Initialize Default Users

Call the following endpoint once after startup:

```http
GET api/setup/init-users
```

Default accounts:

| Username | Password | Role  |
| -------- | -------- | ----- |
| admin    | admin123 | ADMIN |
| staff    | staff123 | STAFF |

## Authentication

Login endpoint:

```http
POST /api/login
```

Example request:

```json
{
  "username": "admin",
  "password": "admin123"
}
```

Use the returned JWT token in subsequent requests:

```http
Authorization: Bearer <token>
```

## Roles

### ADMIN

* Full CRUD on documents
* Manage users
* View document statistics

### STAFF

* Create documents
* View own documents
* Update own documents
* Cannot delete documents
* Cannot manage users

## Features

* JWT Authentication
* Role-based Authorization
* Document CRUD
* Pagination
* Filter by Status
* Filter by Category
* Search by Title / Code
* Sorting
* Aggregate statistics (document count by status)
