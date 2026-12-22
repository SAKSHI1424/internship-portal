# Internship Management Portal

A web application for managing internship applications. Candidates register and apply; an admin reviews applicants and manages their status. Built for the InnovateHive pre-internship assessment. It uses dummy data only.

## Features

**Candidate**
- Register and log in
- Submit one internship application (domain, college, skills, resume link)
- View the status of the application (Pending, Shortlisted, Selected, Rejected)

**Admin**
- Dashboard listing all applicants
- Update an applicant's status from a dropdown
- Search by name, email, college or skills, and filter by status
- Export the currently shown applicants to CSV (bonus)
- Statistics cards with counts per status (bonus)

**General**
- Passwords hashed with BCrypt; JWT-based authentication with role-based access (Candidate / Admin)
- Responsive layout (desktop, tablet, mobile) using Bootstrap

## Tech stack

| Area | Technology |
|---|---|
| Language | Java 17 |
| Backend | Spring Boot, Spring Web (REST APIs) |
| Database | PostgreSQL, Spring Data JPA (Hibernate) |
| Security | Spring Security, JWT (jjwt), BCrypt |
| Frontend | HTML, CSS, JavaScript, Bootstrap 5 |
| Tools | Maven, Git, GitHub, VS Code, pgAdmin |

## Prerequisites

- Java 17
- PostgreSQL
- Git

Maven is not needed separately; the Maven wrapper (`mvnw`) is included.

## Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/SAKSHI1424/internship-portal.git
   cd internship-portal
   ```

2. **Create the database** (in pgAdmin or psql)
   ```sql
   CREATE DATABASE internship_portal;
   ```

3. **Create the secrets file** `src/main/resources/secrets.properties` (it is git-ignored, so it is not in the repository):
   ```properties
   spring.datasource.password=YOUR_POSTGRES_PASSWORD
   jwt.secret=any-long-random-text-at-least-32-characters
   ```
   The database username is `postgres` by default. If yours is different, change `spring.datasource.username` in `application.properties`.

4. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```
   On Windows PowerShell use `.\mvnw spring-boot:run`.

5. **Open the app** at http://localhost:8080/login.html

The tables (`users`, `applications`) are created automatically on the first run.

## Creating an admin account

Registration always creates a candidate. To create an admin:

1. Register a user at http://localhost:8080/register.html
2. Run this in pgAdmin or psql:
   ```sql
   UPDATE users SET role = 'ADMIN' WHERE email = 'your-admin-email@example.com';
   ```
3. Log in with that account to open the admin dashboard.

## API endpoints

| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/auth/register` | Public |
| POST | `/api/auth/login` | Public |
| POST | `/api/applications` | Logged-in candidate |
| GET | `/api/applications/mine` | Logged-in user |
| GET | `/api/admin/applications` | Admin |
| PUT | `/api/admin/applications/{id}/status` | Admin |

Protected endpoints expect the header `Authorization: Bearer <token>`, where the token is returned by the login endpoint.

## Project structure

```
src/main/java/com/innovatehive/portal
  entity/       User, Application, Role, Status
  repository/   UserRepository, ApplicationRepository
  service/      ApplicationService
  controller/   AuthController, ApplicationController, AdminController
  security/     JwtUtil, JwtFilter, SecurityConfig
  dto/          request and response classes
src/main/resources
  static/       register.html, login.html, apply.html, admin.html
  application.properties
```

## Design decisions

- **REST API + static frontend:** the backend only exposes data and logic; the frontend is plain HTML/CSS/JS calling the APIs. This keeps the two parts separate.
- **Layered structure** (controller, service, repository, entity) so each responsibility has one place.
- **DTOs** so the user entity (with the password hash) is never sent to the browser.
- **Stateless JWT authentication** with roles stored in the token.
- **Secrets kept out of Git** through a git-ignored `secrets.properties` file.

## Known limitations

- Search, filter, statistics and CSV export run in the browser on the loaded list; for large data these would move to the backend.
- One application per user; no editing or withdrawing after submission.
- No password reset or email verification.
- Admin accounts are created through the database.
- No automated tests; testing was done manually.