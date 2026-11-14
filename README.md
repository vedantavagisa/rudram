# Rudram

A speedcubing timer web app. Backend: Spring Boot (Java 25, Maven). Database: PostgreSQL (from Phase 2). Frontend: vanilla HTML/CSS/JS.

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
- [x] Confirm `pom.xml` has **no** database dependencies (those belong to Phase 2)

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

## Phase 2: Persistence (PostgreSQL + JPA)

Goal: Spring talks to the `rudram` database, and one entity can be saved and read back. No full CRUD or real UI yet.

### Setup

- [x] Confirm the `rudram` database exists and you can log in with `psql`
- [x] Add the Spring Data JPA and PostgreSQL driver dependencies to `pom.xml`
- [x] Put credentials in environment variables or an untracked `application-local.properties` (add it to `.gitignore`). **Never commit passwords; the repo is public.**
- [x] Configure the datasource (URL, username, password) from those external values
- [x] Start the server and confirm it connects without errors

### First entity

- [ ] Create a `Solve` entity (id, time in milliseconds, scramble, penalty, created-at timestamp)
- [ ] Create a `SolveRepository` extending `JpaRepository`
- [ ] Decide how the schema is managed for now (e.g. `spring.jpa.hibernate.ddl-auto=update`) and note the trade-off in the Notes section
- [ ] Temporarily save one solve on startup or through a throwaway endpoint
- [ ] Confirm the row exists using `psql` (`SELECT * FROM solve;`)
- [ ] Add a `GET` endpoint that returns all solves as JSON and check it in the browser

### Phase 2 wrap-up

- [ ] Confirm no secrets are tracked by git (`git status`, check `.gitignore`)
- [ ] Commit and push
- [ ] Update this README with what was completed

---

## Phase 3: Full CRUD (backend)

Goal: a complete, tested REST API for solves and sessions. Test it with a tool (browser, `curl`, or Postman/Insomnia) before touching the frontend.

### Solve endpoints

- [ ] `POST /api/solves` creates a solve
- [ ] `GET /api/solves` lists solves
- [ ] `GET /api/solves/{id}` returns one solve (404 if missing)
- [ ] `PUT /api/solves/{id}` updates a solve (e.g. penalty, notes)
- [ ] `DELETE /api/solves/{id}` deletes a solve

### Structure

- [ ] Separate controller, service, and repository layers
- [ ] Use request/response DTOs instead of exposing the entity directly
- [ ] Add basic validation (e.g. time must be positive, penalty must be one of the allowed values)

### Sessions

- [ ] Create a `Session` entity (id, name, created-at)
- [ ] Relate each solve to a session (`@ManyToOne` / `@OneToMany`)
- [ ] Add CRUD endpoints for sessions
- [ ] Filter solves by session (`GET /api/sessions/{id}/solves`)

### Phase 3 wrap-up

- [ ] Exercise every endpoint, including error cases (bad input, missing id)
- [ ] Commit and push
- [ ] Update this README with what was completed

---

## Phase 4: Frontend fundamentals (DOM, events, fetch)

Goal: a vanilla JS page that uses the Phase 3 API. Function over looks; styling comes in Phase 5.

### Page and structure

- [ ] Split the frontend into `index.html`, `style.css`, and `app.js` under `src/main/resources/static/`
- [ ] Build a page layout: timer area, solve list, session selector

### Data and DOM

- [ ] On page load, `fetch` the solves for the current session and render them as a list or table
- [ ] Add a form or controls to create a session and switch between sessions
- [ ] Add delete and penalty (+2 / DNF) buttons to each solve, calling the API and updating the DOM
- [ ] Handle loading and error states (failed fetch, non-OK responses)

### Basic timer

- [ ] Handle `keydown`/`keyup` on the spacebar: hold to arm, release to start, any key to stop
- [ ] Show elapsed time while running (use `performance.now()` with `requestAnimationFrame`, not `setInterval`)
- [ ] On stop, `POST` the solve to the API and refresh the list

### Phase 4 wrap-up

- [ ] Manually test the full loop: time a solve, see it saved, reload the page, see it persisted
- [ ] Commit and push
- [ ] Update this README with what was completed

---

## Phase 5: Full timer app features

Goal: the app is a usable cubing timer, not just a CRUD demo.

### Scrambles

- [ ] Generate a random-move 3x3 scramble (no repeated face moves in a row, no same-axis patterns that cancel)
- [ ] Display the scramble above the timer and generate a new one after each solve
- [ ] Store the scramble with each solve

### Statistics

- [ ] Compute best, mean, and current Ao5 / Ao12 per session (decide whether on the backend or frontend, and note why)
- [ ] Handle DNFs and +2 penalties correctly in averages (WCA rules: drop best and worst in an average of N)
- [ ] Show personal best highlights

### Timer polish

- [ ] Inspection time (optional 15-second countdown)
- [ ] Hold-to-ready colour feedback (red / green)
- [ ] Prevent page scrolling on spacebar
- [ ] Optional: hide the solve list while timing

### Styling

- [ ] Style the page with CSS (layout with Flexbox/Grid, readable large timer, responsive down to phone width)
- [ ] Consistent typography and colour scheme

### Phase 5 wrap-up

- [ ] Use the app for a real practice session and note any bugs or friction
- [ ] Commit and push
- [ ] Update this README with what was completed

---

## Phase 6: Polish and redeploy

Goal: the app is robust, configured properly for different environments, and running somewhere other than your laptop.

### Configuration

- [ ] Move all environment-specific values (database URL, credentials, port) to environment variables or profiles
- [ ] Add a separate `prod` profile and confirm `ddl-auto` is not left on `update` for production
- [ ] Review the repo for committed secrets (including git history) and rotate anything exposed

### Error handling

- [ ] Add a global exception handler (`@RestControllerAdvice`) returning consistent JSON errors
- [ ] Return correct HTTP status codes (400 for validation, 404 for missing, 500 for unexpected)
- [ ] Show friendly error messages in the frontend

### CORS and security basics

- [ ] Understand why CORS is not needed while the frontend is served from the same origin, and configure it only if the frontend is ever hosted separately
- [ ] Restrict allowed origins rather than using `*` if CORS is enabled
- [ ] Decide whether authentication is needed (out of scope unless the app becomes multi-user) and record the decision

### Deployment

- [ ] Choose a host (e.g. Render, Railway, Fly.io) and a managed PostgreSQL instance
- [ ] Build the jar (`.\mvnw clean package`) and run it locally with production settings
- [ ] Deploy, set environment variables on the host, and confirm the app works end to end
- [ ] Optional: add a `Dockerfile`

### Cleanup

- [ ] Remove the throwaway code from Phase 2 (startup seeding, test endpoints)
- [ ] Add basic tests for the service layer and at least one controller
- [ ] Write the final README sections: features, setup, deployment, known issues

### Phase 6 wrap-up

- [ ] Commit, push, and tag a release (e.g. `v1.0`)
- [ ] Update this README with what was completed

---

## Beyond Phase 6

Phase 7 (Sanskrit notation mapping and any schema changes it needs) does not start until Phases 0-6 are finished: CRUD and a working timer built **and deployed**.

---

## Notes

- Repo currently lives under OneDrive. If you see odd Maven or git file-lock errors, move it outside OneDrive.
- Docker can be added later; it does not conflict with a native PostgreSQL install, but both want port 5432, so stop one before running the other.