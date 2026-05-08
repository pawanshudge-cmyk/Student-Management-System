# How to Run - Student Management System

## Prerequisites

1. **Java 17** – Download and install from https://adoptium.net/
2. **Apache Maven** – Download from https://maven.apache.org/download.cgi (or use the included `mvnw` wrapper if available)
3. **MySQL Server** – Install MySQL 8.x and ensure it is running

---

## Step 1: Set Up MySQL Database

Open MySQL command line or MySQL Workbench and run:

```sql
CREATE DATABASE student_management;
```

---

## Step 2: Configure Database Connection

Create the file `src/main/resources/application.properties` with the following content:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_management
spring.datasource.username=root
spring.datasource.password=root

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```

---

## Step 3: Build the Project

Open a terminal/command prompt in the project root folder (`Student Management System`) and run:

```bash
mvn clean install
```

---

## Step 4: Run the Application

```bash
mvn spring-boot:run
```

---

## Step 5: Access the Application

Open a browser and go to:

```
http://localhost:8080
```

## Step 6: Login

Use the following credentials:

| Field    | Value      |
|----------|------------|
| Username | `admin`    |
| Password | `admin123` |

---

## Common Issues

| Issue | Solution |
|-------|----------|
| `java: command not found` | Install Java 17 and add it to system PATH |
| `mvn: command not found` | Install Maven and add its `bin` folder to system PATH |
| `Communications link failure` (MySQL) | Make sure MySQL is running on port 3306 |
| `Access denied for user 'root'` | Check username/password in `application.properties` |

---

## Tech Stack

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- Spring Security
- Thymeleaf (Template Engine)
- MySQL (Database)
