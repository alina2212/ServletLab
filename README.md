# ServletLab - Sweets Shop

A Java Servlet-based web application for managing sweets and users.

## Features
- User Registration & Login
- Email Verification (Ethereal Email)
- Sweets CRUD (Create, Read, Update, Delete)
- Audit Logging
- Avatar Uploads
- Password Reset

## Tech Stack
- Java 21
- Jakarta EE Servlets & JSP
- PostgreSQL
- Docker & Docker Compose
- HikariCP, BCrypt, Commons Validator

## Quick Start

1.  Start Database:
    ```bash
    docker-compose up -d
    ```

2.  Build & Run:
    ```bash
    ./mvnw.cmd clean package
    run_docker.bat
    ```

3.  Access: [http://localhost:8085/sweets](http://localhost:8085/sweets)

See [walkthrough.md](file:///C:/Users/Alina/.gemini/antigravity/brain/af92f851-f323-43db-810b-ac295c6ec548/walkthrough.md) for more details.
