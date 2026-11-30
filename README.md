<p align="center">
 <img src="banner.svg" alt="G-SPOT Banner" width="100%">
</p>

<h1 align="center">🤰 G-SPOT</h1>
# G SPOT: Guided System for Pregnancy, Obstetric & Tracking

OOP 101 project of Team 2 (Dream Team), BatStateU Alangilan.
## OOP Concepts Demonstrated

| OOP Concept | How it was demonstrated |
|---|---|
| **Encapsulation** | The attributes of `User`, `Mother`, `Pregnancy`, and `LogEntry` (such as weight, blood pressure, and personal details) are declared `private` and accessed only through getters and setters. The web pages cannot change this data directly, because every request goes through these methods. |
| **Inheritance** | `Mother`, `Doctor`, and `Admin` extend the parent class `User`. They reuse its shared methods (such as `login()` and `displayInfo()`) and add features and dashboards of their own, calling the parent constructor with `super()`. `SymptomLog`, `WeightLog`, and `KickLog` extend `LogEntry`, so all logs share a `date` and `notes`. |
| **Polymorphism** | Subclasses override the methods that differ by type. `getWeeklyTips()` returns different advice per trimester, and `displayLog()` and `generateReminder()` show different content depending on the type of log or appointment. The correct version runs at runtime. |
| **Abstraction** | The abstract classes `User` and `LogEntry`, along with the `Trackable` interface, define common behavior without saying how it works. The web pages only call these methods and do not need to know how they work internally. |
| **Exception Handling** | `try-catch` blocks on the server handle invalid dates, negative weight values, empty form fields, and non-numeric input. Instead of the website crashing, the user sees a clear error message on the page. |
## Project structure

- `DATABASE/`  text-file storage written by the Java backend.
- `backend/`   Java code split by member: `core/`, `logs/`, `server/` (see MEMBERS.md).
- `docs/`      UML class diagram.
- `frontend/`  website: `index.html`, `style.css`, `app.js`, plus the standalone `G-SPOT-tracker.html`.
- `run.bat`    Windows: compiles and starts the server.
- `run.sh`     Linux / Mac: compiles and starts the server.

## Requirements

JDK 17 or newer and a modern web browser. The tracker loads the Plus Jakarta Sans font from Google Fonts when online.

## How to run

Windows: double-click `run.bat`. Linux/Mac: `chmod +x run.sh` then `./run.sh`.
Open the address printed in the terminal (usually http://localhost:8080; it moves to 8081, 8082... if the port is busy). Keep the terminal open.

- Main site (cycle and pregnancy tracker design): http://localhost:8080 (`frontend/index.html`, same file as `G-SPOT-tracker.html`; it also opens by double-clicking, no server needed).
- Java-backed pregnancy site (OOP classes, API, DATABASE files): http://localhost:8080/java.html

## Notes

- Health alerts use simple preset ranges and are not medical advice.
- The tracker (index.html) stores data in browser `localStorage`. The Java-backed site (java.html) stores data in `DATABASE/` through the Java classes.

- # G SPOT UML Class Diagram (Recinto, Kenjan R.)

```mermaid
classDiagram
    class User { <<abstract>> -userId -name -password +login() +displayInfo() +role()* }
    class Mother { -age -pregnancy +setAge() +role() }
    class Doctor { +role() }
    class Admin { +role() }
    class Pregnancy { -lmp -logs -appts +computeDueDate() +getCurrentWeek() +getTrimester() +getWeeklyTips() +checkHealthAlert() +addLog() +viewLogs() }
    class Trackable { <<interface>> +displayLog() +alert() }
    class LogEntry { <<abstract>> -id -date -notes -value +type()* +displayLog() +alert() +create() }
    class SymptomLog
    class WeightLog
    class BPLog
    class WaterLog
    class KickLog
    class Appointment { -type -date -time -note +generateReminder() }
    class HealthAlert { +check() }
    class InvalidInputException
    class Store { +save() +load() +hash() }
    class Main { +main() +route() }
    User <|-- Mother
    User <|-- Doctor
    User <|-- Admin
    Mother "1" *-- "1" Pregnancy
    Pregnancy "1" o-- "*" LogEntry
    Pregnancy "1" o-- "*" Appointment
    Trackable <|.. LogEntry
    LogEntry <|-- SymptomLog
    LogEntry <|-- WeightLog
    LogEntry <|-- BPLog
    LogEntry <|-- WaterLog
    LogEntry <|-- KickLog
    Pregnancy ..> HealthAlert
    Main ..> Store
    Store ..> Mother
    LogEntry ..> InvalidInputException
```


