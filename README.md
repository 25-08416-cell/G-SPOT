<p align="center">
 <img src="banner.svg" alt="G-SPOT Banner" width="100%">
</p>

<h1 align="center">🤰 G-SPOT</h1>
# G SPOT: Guided System for Pregnancy, Obstetric & Tracking

OOP 101 project of Team 2 (Dream Team), BatStateU Alangilan.
## 🧱 OOP Concepts Demonstrated

> The Java backend of G SPOT applies the core OOP concepts below.

### 🌳 Class Hierarchy

```
User ──────────── Mother ──owns──▶ Pregnancy ──stores──▶ LogEntry ─┬─ BPLog
                                        │                          ├─ WeightLog
                                        │                          ├─ KickLog
                                        │                          ├─ SymptomLog
                                        │                          └─ WaterLog
                                        └──stores──▶ Appointment
```

### 📋 Concepts at a Glance

| | OOP Concept | Where it is used |
|---|---|---|
| 🔒 | **Encapsulation** | `User`, `Mother`, `Pregnancy`, `Appointment`, `LogEntry` |
| 🧬 | **Inheritance** | `Mother` → `User`; five log types → `LogEntry` |
| 🎭 | **Polymorphism** | `LogEntry` subclasses, `HealthAlert` |
| 🎯 | **Abstraction** | `LogEntry`, `Store.java` |
| 🛡️ | **Exception Handling** | Input Validation Error, `Main.java` |
| 🧩 | **Composition** | `Mother` → `Pregnancy` → logs and appointments |

### 🔍 Details

#### 🔒 Encapsulation
The attributes of `User`, `Mother`, `Pregnancy`, `Appointment`, and `LogEntry` are declared `private` and accessed only through getters and setters. `Main.java` (the HTTP API) never touches the data directly, and `User` stores only hashed passwords, so raw credentials are never exposed.

#### 🧬 Inheritance
`Mother` extends the parent class `User` and reuses its shared account and login features, calling the parent constructor with `super()`. `BPLog`, `WeightLog`, `KickLog`, `SymptomLog`, and `WaterLog` all extend `LogEntry`, so every log shares the same base attributes and methods and adds its own fields.

#### 🎭 Polymorphism
Each `LogEntry` subclass overrides the methods that differ by log type (such as `displayLog()` and `validate()`). A `LogEntry` reference can hold any of the five log types, and the correct version runs at runtime, so `Pregnancy` and `HealthAlert` can process all logs the same way.

#### 🎯 Abstraction
`LogEntry` defines what every log must do without saying how each type does it. `Store.java` hides how data is saved, so `Main.java` simply calls load and save without knowing the storage details.

#### 🛡️ Exception Handling
A custom Input Validation Error is thrown for invalid dates, negative values, empty fields, and non-numeric input. `Main.java` catches it and returns a clear error message to the page instead of crashing.

#### 🧩 Composition
`Mother` owns a `Pregnancy`, and `Pregnancy` stores its `LogEntry` and `Appointment` objects. `HealthAlert` checks these logs to produce alerts.

---

## 📁 Project Structure

| | Path | Description |
|---|---|---|
| 🗄️ | `DATABASE/` | Text-file storage written by the Java backend |
| ☕ | `backend/` | Java code split by member: `core/`, `logs/`, `server/` (see `MEMBERS.md`) |
| 📐 | `docs/` | UML class diagram |
| 🎨 | `frontend/` | Website: `index.html`, `style.css`, `app.js`, plus the standalone `G-SPOT-tracker.html` |
| 🪟 | `run.bat` | Windows: compiles and starts the server |
| 🐧 | `run.sh` | Linux / Mac: compiles and starts the server |

---

## 🧰 Requirements

- ☕ **JDK 17** or newer
- 🌐 A modern web browser

> 💡 The tracker loads the Plus Jakarta Sans font from Google Fonts when online.

---

## 🚀 How to Run

**Step 1: Start the server**

| Platform | Command |
|---|---|
| 🪟 Windows | Double-click `run.bat` |
| 🐧 Linux / 🍎 Mac | `chmod +x run.sh` then `./run.sh` |

**Step 2: Open the address printed in the terminal.**
It is usually `http://localhost:8080` and moves to 8081, 8082... if the port is busy. Keep the terminal open.

**Step 3: Choose a site**

| Site | Address | Notes |
|---|---|---|
| 🌸 **Main site** (cycle and pregnancy tracker design) | [http://localhost:8080](http://localhost:8080) | `frontend/index.html`, same file as `G-SPOT-tracker.html`. It also opens by double-clicking, no server needed. |
| ☕ **Java-backed pregnancy site** (OOP classes, API, DATABASE files) | [http://localhost:8080/java.html](http://localhost:8080/java.html) | Requires the server to be running. |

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


