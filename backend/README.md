# Career Insight API

Spring Boot backend foundation for the Career Insight student platform.

## What is included

- Spring Boot 3.5 / Java 17 REST API
- Student profile registration and lookup
- Request validation and duplicate-email protection
- H2 in-memory database for the first local run
- Optional MySQL profile
- Local development CORS configuration

## Requirements

- JDK 17 or newer
- Maven 3.9+ (or use the Maven wrapper if you add one later)

## Run locally (no MySQL installation required)

From this `backend` folder:

```bash
mvn spring-boot:run
```

The API starts at `http://localhost:8080`.

Check health:

```bash
curl http://localhost:8080/api/health
```

Expected response:

```json
{"status":"UP","application":"Career Insight API"}
```

H2 is an in-memory database in this mode. Data is cleared when the application stops.

## Switch to MySQL

1. Install and start MySQL.
2. Create a database named `career_insight` (or allow the configured URL to create it).
3. Set environment variables in your terminal.

PowerShell:

```powershell
$env:SPRING_PROFILES_ACTIVE="mysql"
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your-local-mysql-password"
mvn spring-boot:run
```

Do not commit passwords or an `.env` file. The MySQL profile reads credentials from environment variables.

## API endpoints

### Health

- `GET /api/health`

### Student profiles

- `POST /api/students` — create a profile
- `GET /api/students/{id}` — retrieve by numeric ID
- `GET /api/students/lookup?email=student@example.com` — retrieve by email

Example request:

```json
{
  "fullName": "Asha Kumar",
  "email": "asha@example.com",
  "degree": "B.Tech AI & Data Science",
  "graduationYear": 2027,
  "careerGoal": "Java Full Stack Developer",
  "interests": "Backend development, problem solving",
  "currentSkills": "Java, SQL, Spring Boot basics"
}
```

The create endpoint returns the saved profile with its generated ID and creation time.

## Current limitations

This is the first backend milestone, not the complete platform. Authentication, resume parsing, assessments, job-description matching, roadmap persistence and deployment are not implemented yet. The current website's browser-only tools remain separate until the API integration stage.