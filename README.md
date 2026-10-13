# rudram
# Rudram

A speedcubing timer web app. Backend: Spring Boot (Java 25, Maven). Database: PostgreSQL (from Phase 2). Frontend: vanilla HTML/JS.

Run the server from the project root:

```powershell
.\mvnw spring-boot:run
```

---

## Phase 0: Environment and tooling

- [x] Java installed (OpenJDK 25.0.3, Temurin LTS)
- [x] Spring Boot project generated (Maven, Java 25, Spring Boot 4.1.1, Spring Web only)
- [x] Maven wrapper works (`.\mvnw spring-boot:run`)
- [x] Git repo initialized and connected to GitHub (`vedantavagisa/rudram`)
- [x] Initial commit pushed
- [x] Server starts and returns Whitelabel 404 at `http://localhost:8080`

### PostgreSQL (time-box: 8 minutes of setup, then stop)

- [x] Download the EDB installer for the current stable PostgreSQL major version from postgresql.org/download/windows
- [x] Run the installer with defaults (port 5432; Stack Builder can be unchecked)
- [x] Set the `postgres` superuser password and record it somewhere safe (not in the repo)
- [x] Open "SQL Shell (psql)" and log in; confirm the `postgres=#` prompt appears
- [x] Create the database: `CREATE DATABASE rudram;`
- [x] Confirm it exists with `\l`
- [x] Connect with `\c rudram`, then exit with `\q`
- [x] (Optional) Create an app user:
  - [x] `CREATE USER rudram_app WITH PASSWORD '...';`
  - [x] `GRANT ALL PRIVILEGES ON DATABASE rudram TO rudram_app;`
  - [x] While connected to `rudram`: `GRANT ALL ON SCHEMA public TO rudram_app;`
- [ ] Confirm `pom.xml` has **no** database dependencies (those belong to Phase 2)

If it is not working after the time box (usual causes: port 5432 conflict, Visual C++ redistributable hang), mark it skipped and move on. Phase 1 does not depend on it.

### Phase 0 wrap-up

- [x] Update this README to reflect PostgreSQL status (done / skipped)
- [x] Commit and push

---

## Phase 1: Vertical slice (one endpoint, one page)

Goal: a browser page that calls a Spring endpoint and displays the result. No database.

### Backend

- [x] Check the package name in your main application class (it must match the folder path)
- [x] Create `PingController.java` in that package with a `@RestController` and `@GetMapping("/api/ping")` returning `Map.of("status", "ok", "message", "Rudram is alive")`
- [x] Run `.\mvnw spring-boot:run`
- [x] Open `http://localhost:8080/api/ping` and confirm JSON is returned

### Frontend

- [x] Create `src/main/resources/static/index.html`
- [x] Add a heading, a "Ping server" button, and a `<pre id="output">` element
- [x] Add a script: on button click, `fetch("/api/ping")`, parse with `res.json()`, show the result in the `<pre>`
- [x] Restart the server, open `http://localhost:8080/`, click the button, and confirm the JSON appears

### Stretch

- [x] Display only the `message` field instead of the raw JSON
- [x] Show an error message if the fetch fails (wrap in `try/catch`, check `res.ok`)

### Phase 1 wrap-up

- [x] Commit and push (`git add .`, `git commit -m "Phase 1: ping endpoint and static page"`, `git push`)
- [x] Update this README with what was completed

---

## Next session: first action

Phase 2 begins with PostgreSQL connected to Spring. Before writing any code:

- [ ] Confirm the `rudram` database exists and you can log in with `psql`
- [ ] Add the Spring Data JPA and PostgreSQL driver dependencies to `pom.xml`
- [ ] Put credentials in environment variables or an untracked `application-local.properties` (add it to `.gitignore`). **Never commit passwords; the repo is public.**

---

## Notes

- Repo currently lives under OneDrive. If you see odd Maven or git file-lock errors, move it outside OneDrive.
- Docker can be added later; it does not conflict with a native PostgreSQL install, but both want port 5432, so stop one before running the other.
