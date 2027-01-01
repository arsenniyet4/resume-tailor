# Resume Tailor

[![CI](https://github.com/arsenniyet4/resume-tailor/actions/workflows/ci.yml/badge.svg)](https://github.com/arsenniyet4/resume-tailor/actions/workflows/ci.yml)

A web app that tailors your resume to a specific job posting.

You fill in your profile once: education, projects with bullet points and tags, skills, and a few summary variants. Then you paste a job description and get a one-page, ATS-friendly PDF built from the parts of your profile that best match the posting.

**Core principle:** the app never invents experience. It only selects, reorders, and fills in content you wrote yourself.

## Status

Work in progress. The MVP is under active development.

- [x] Project setup
- [ ] PostgreSQL + Flyway migrations
- [ ] Sign in with Google
- [ ] Profile editor
- [ ] Job posting → tailored PDF

## Tech stack

- **Backend:** Java 25, Spring Boot 4, Spring Data JPA, Spring Security (OAuth2 / Google)
- **Database:** PostgreSQL, Flyway
- **PDF:** OpenHTMLtoPDF
- **Frontend:** React, TypeScript, Vite, Tailwind
- **Testing:** JUnit 5, MockMvc, Testcontainers
- **CI/CD & hosting:** GitHub Actions, AWS EC2, Docker Compose

## Running locally

Requirements: JDK 25, Docker.

```bash
# 1. Create your local config (database credentials for Docker Compose and the app)
cp .env.example .env

# 2. Start PostgreSQL in Docker
docker compose up -d

# 3. Start the app (http://localhost:8080)
./mvnw spring-boot:run
```

Check that it is running:

```bash
curl localhost:8080/actuator/health   # {"status":"UP"}
```

Run the tests (Docker must be running; Testcontainers starts a throwaway PostgreSQL):

```bash
./mvnw test
```

Stop the database with `docker compose stop` (data is kept) or `docker compose down -v` (deletes all local data).
