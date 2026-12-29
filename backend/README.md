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
- `GET /api/students` — list all registered profiles (development endpoint; authentication is not implemented yet)
- `GET /api/students/{id}` — retrieve by numeric ID
- `PUT /api/students/{id}` — update profile details (email remains unchanged)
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

The create endpoint returns the saved profile with its generated ID and creation time. The update request uses the same JSON shape; the email field is validated but the stored email is not changed.

### Career analysis

- `POST /api/careers/analyze` — returns five rule-based career recommendations, matched interests and skills, missing skills, a match score, and one suggested next step.

Example request:

```json
{
  "interests": "backend, databases, web development",
  "currentSkills": "Java, SQL, MySQL",
  "targetRole": "Java Full Stack Developer"
}
```

The response identifies its method as keyword matching. Scores are based only on exact keyword overlap with the built-in career profiles; they are not verified skill ratings, aptitude results, or hiring probabilities. The target role is moved to the top when it matches a supported role name or career key.

Supported career keys: `java-full-stack`, `frontend-developer`, `data-analyst`, `ai-ml-engineer`, and `qa-engineer`.

## Run the automated tests

```bash
mvn test
```

The integration tests cover the health endpoint, profile registration and retrieval, duplicate email rejection, invalid email validation, career recommendation output, and empty-profile handling.

## Current limitations

This is an early backend milestone, not the complete platform. Authentication, real resume parsing, verified assessments, semantic job-description matching, persisted learning roadmaps and deployment are not implemented yet. Career recommendations currently use a small editable keyword catalogue and should be treated as guidance. The current website's browser-only tools remain separate until the API integration stage.