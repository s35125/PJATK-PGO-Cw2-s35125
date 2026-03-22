# JUNIE.md

## Project Overview

PJATK PGO (Object-Oriented Programming) course assignment — a library management system with a REST API and web UI.

## Tech Stack

- **Backend**: Java 22 (standard library only, no external dependencies)
- **Frontend**: Single-file HTML/CSS/JavaScript (`frontend/index.html`)
- **Build**: IntelliJ IDEA (no Maven/Gradle)
- **HTTP Server**: `com.sun.net.httpserver.HttpServer` (built-in Java)
- **Data storage**: In-memory (no database)

## Project Structure

```
src/
  Main.java             # Console test scenario (entry point)
  Ksiazka.java          # Book entity (title, author, pages, availability)
  Czytelnik.java        # Reader entity (name, card number, borrowing count)
  Biblioteka.java       # Library service (book inventory, borrow/return logic)
  BibliotekaSerwer.java # HTTP server + REST API handlers
frontend/
  index.html            # Web dashboard (dark theme, vanilla JS)
```

## Build & Run

**Compile:**
```bash
javac -d out/production/PJATK-PGO-Cw2-s35125 src/*.java
```

**Run console demo:**
```bash
java -cp out/production/PJATK-PGO-Cw2-s35125 Main
```

**Run web server (port 8080):**
```bash
java -cp out/production/PJATK-PGO-Cw2-s35125 BibliotekaSerwer
# Open http://localhost:8080
```

## REST API Endpoints

| Method | Path                  | Description           |
|--------|-----------------------|-----------------------|
| GET    | `/`                   | Serve web UI          |
| GET    | `/api/ksiazki`        | List all books        |
| GET    | `/api/czytelnicy`     | List all readers      |
| POST   | `/api/wypozycz`       | Borrow a book         |
| POST   | `/api/zwroc`          | Return a book         |
| POST   | `/api/dodajKsiazke`   | Add a new book        |
| POST   | `/api/dodajCzytelnika`| Add a new reader      |

POST endpoints use URL-encoded form data. CORS is enabled (`Access-Control-Allow-Origin: *`).

## Key Design Notes

- `Biblioteka` uses a fixed-size array (capacity set in constructor)
- JSON is built via manual string concatenation — no JSON library
- All data is in-memory and lost on server restart
- Book search is case-insensitive (`equalsIgnoreCase`)
- No automated tests — `Main.java` provides a manual console scenario
