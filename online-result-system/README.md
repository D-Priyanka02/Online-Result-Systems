# Online Result System (Java Spring Boot)

This is a simple **Java Spring Boot** full-stack demo project: **Online Result System**.

## Features
- Admin can add students and results
- Student can view results by Roll No
- Simple admin login (demo)
- In-memory H2 database for easy testing
- Static frontend pages in `src/main/resources/static`

## How to run

### Prerequisites
- Java 11+
- Maven

### Run with embedded H2 (default)
```bash
cd online-result-system
mvn spring-boot:run
```
Open `http://localhost:8080` in your browser.
H2 console is available at `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:resultsdb`)

### Use MySQL (optional)
1. Create a database `resultsdb`.
2. Edit `src/main/resources/application.properties` and configure MySQL connection (uncomment and set username/password).
3. Run `mvn spring-boot:run`

### Demo Admin credentials
- username: `admin`
- password: `admin123`

## Project structure
- `src/main/java` — Java source
- `src/main/resources/static` — frontend files (HTML/CSS/JS)
- `src/main/resources/data.sql` — initial seed data

## Notes
- Passwords are stored plaintext for demo only. In production, always hash passwords.
- This project is intentionally simple so you can extend it:
  - Add JWT authentication
  - Add role-based access, paging, validation
  - Export PDF result cards, charts, csv export

Enjoy! — If you want, I can extend this with JWT auth, Angular/React frontend, or create unit tests.
