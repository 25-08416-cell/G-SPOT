<div align="center">

<img src="banner.svg" alt="G SPOT - Guided System for Pregnancy, Obstetric and Tracking" width="100%">

<br>

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![HTML5](https://img.shields.io/badge/HTML5-E34F26?style=for-the-badge&logo=html5&logoColor=white)
![CSS3](https://img.shields.io/badge/CSS3-1572B6?style=for-the-badge&logo=css3&logoColor=white)
![JavaScript](https://img.shields.io/badge/JavaScript-F7DF1E?style=for-the-badge&logo=javascript&logoColor=black)
![OOP](https://img.shields.io/badge/OOP-101-E85D8E?style=for-the-badge)

**Batangas State University · College of Informatics and Computing Sciences**
OOP 101 – Object-Oriented Programming · Section 2106 · Team 2 (DREAM TEAM)

</div>

<img src="divider.svg" alt="" width="100%">

## 💡 Project Overview

Many expectant mothers, especially first-time moms, keep track of their pregnancy using notebooks, phone notes, or scattered reminders. Checkup dates, symptoms, weight changes, and baby movements are easily forgotten, and mothers often feel unsure whether what they experience is normal.

**G SPOT** brings everything together in one organized system. It is a Java-based web application, built with Object-Oriented Programming, that helps expectant mothers record symptoms, appointments, and health data, and gives them weekly baby development guidance and reminders.

> 🎯 **Goal:** Help mothers attend prenatal checkups on time, give doctors more accurate information, and notice early warning signs sooner.

<img src="divider.svg" alt="" width="100%">

## ✨ Project Features

| | Feature | Description |
|---|---|---|
| 👤 | **Registration and Profile** | Create an account with name, age, and last menstrual period (LMP) or due date |
| 📅 | **Due Date and Week Calculator** | Automatically computes the estimated due date, current week, and trimester |
| 👶 | **Weekly Baby Development** | Baby size comparison (e.g., "size of a cantaloupe"), milestones, and weekly tips |
| 📝 | **Symptom and Health Logger** | Logs symptoms, weight, blood pressure, water intake, and baby kicks; view and delete entries |
| 🩺 | **Appointment Reminders** | Stores prenatal checkups, ultrasounds, and vaccines with dates and notes |
| 🚨 | **Health Alerts** | Advises users to consult a doctor when logged values fall outside preset ranges |
| 👨‍👩‍👧 | **Family View** | View-only page where partners and family follow baby updates and appointments |
| ⚠️ | **Clear Error Messages** | Invalid dates, negative values, and empty fields show a friendly message instead of crashing |

<img src="divider.svg" alt="" width="100%">

## 🧱 OOP Principles Applied

> The Java backend of G SPOT applies the following OOP principles.

### 🌳 Class Hierarchy

```
User ──────────── Mother ──owns──▶ Pregnancy ──stores──▶ LogEntry ─┬─ BPLog
                                        │                          ├─ WeightLog
                                        │                          ├─ KickLog
                                        │                          ├─ SymptomLog
                                        │                          └─ WaterLog
                                        └──stores──▶ Appointment
```

### 📋 Principles at a Glance

| | Principle | Where it is used |
|---|---|---|
| 🔒 | **Encapsulation** | `User`, `Mother`, `Pregnancy`, `Appointment`, `LogEntry` |
| 🧬 | **Inheritance** | `Mother` → `User`; five log types → `LogEntry` |
| 🎭 | **Polymorphism** | `LogEntry` subclasses, `HealthAlert` |
| 🎯 | **Abstraction** | `LogEntry`, `Store.java` |
| 🛡️ | **Exception Handling** *(extra)* | Input Validation Error, `Main.java` |
| 🧩 | **Composition** *(extra)* | `Mother` → `Pregnancy` → logs and appointments |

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

<img src="divider.svg" alt="" width="100%">

## 📁 Project Structure

| | Path | Description |
|---|---|---|
| 🗄️ | `DATABASE/` | Text-file storage written by the Java backend |
| ☕ | `backend/` | Java code split by member: `core/`, `logs/`, `server/` (see `MEMBERS.md`) |
| 📐 | `docs/` | UML class diagram |
| 🎨 | `frontend/` | Website: `index.html`, `style.css`, `app.js`, plus the standalone `G-SPOT-tracker.html` |
| 🪟 | `run.bat` | Windows: compiles and starts the server |
| 🐧 | `run.sh` | Linux / Mac: compiles and starts the server |

## 📐 UML Class Diagram

```mermaid
classDiagram
    direction TB

    class User {
        <<abstract>>
        -String userId
        -String name
        -String password
        +login() boolean
        +displayInfo() void
    }

    class Mother {
        -int age
        -Date lmp
        -Date dueDate
        -Pregnancy pregnancy
        +computeDueDate() Date
        +getCurrentWeek() int
        +addLog(LogEntry log) void
    }

    class Pregnancy {
        -Date startDate
        -int trimester
        -ArrayList~LogEntry~ logs
        -ArrayList~Appointment~ appointments
        +getTrimester() int
        +getWeeklyTips() String
        +viewLogs() void
    }

    class Appointment {
        -String type
        -Date date
        -String notes
        +generateReminder() String
    }

    class LogEntry {
        <<abstract>>
        -Date date
        -String notes
        +displayLog() void
        +validate() void
    }

    class BPLog
    class WeightLog
    class KickLog
    class SymptomLog
    class WaterLog

    class HealthAlert {
        +checkHealthAlert() String
    }

    class Store {
        +load() void
        +save() void
    }

    class Main {
        +handleRequest() void
    }

    class InputValidationError {
        <<exception>>
    }

    User <|-- Mother : extends
    Mother "1" *-- "1" Pregnancy : owns
    Pregnancy "1" *-- "0..*" LogEntry : stores
    Pregnancy "1" *-- "0..*" Appointment : stores

    LogEntry <|-- BPLog
    LogEntry <|-- WeightLog
    LogEntry <|-- KickLog
    LogEntry <|-- SymptomLog
    LogEntry <|-- WaterLog

    HealthAlert ..> Pregnancy : checks logs
    LogEntry ..> InputValidationError : throws

    Main ..> Store : loads and saves
    Main ..> User : authenticates
    Main ..> Mother : updates profile
    Main ..> Pregnancy : routes tracking
    Main ..> HealthAlert : returns alerts
    Store ..> Mother : loads and saves
    Store ..> Pregnancy : recreates logs and appointments
```

## 🚀 How to Run the Program

### 🧰 Requirements

- ☕ **JDK 17** or newer
- 🌐 A modern web browser

> 💡 The tracker loads the Plus Jakarta Sans font from Google Fonts when online.

### ▶️ Steps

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

<img src="divider.svg" alt="" width="100%">

## 📸 Sample Screenshots

| 🔐 Login | 🏠 Dashboard |
|:---:|:---:|
| ![Login](screenshots/login.png) | ![Dashboard](screenshots/dashboard.png) |

| 📝 Health and Symptom Logger | 🩺 Appointment Manager |
|:---:|:---:|
| ![Logger](screenshots/logger.png) | ![Appointments](screenshots/appointments.png) |

| 👶 Weekly Baby Development | 👨‍👩‍👧 Family View |
|:---:|:---:|
| ![Weekly Tips](screenshots/weekly-tips.png) | ![Family View](screenshots/family-view.png) |

| ⚠️ Clear Error Messages |
|:---:|
| ![Errors](screenshots/errors.png) |

<img src="divider.svg" alt="" width="100%">

## 💖 Thank You

Thank you for checking out **G SPOT**! We built this with every expectant mother in mind, because no mom should have to keep track of her pregnancy alone. We hope this project makes the journey a little calmer, a little more organized, and a lot more joyful. 🤍

> ⚕️ **Disclaimer:** G SPOT provides general information only and does not replace medical advice or diagnosis. Always consult a licensed doctor for medical concerns.

<img src="divider.svg" alt="" width="100%">

## 🧑‍💻 Team Members

**DREAM TEAM** · Team 2 · Section 2106

| SR-Code | Name | GitHub | Role |
|---|---|---|---|
| 25-07882 | De Leon, Yhioan C. | `DE LEON YHIOAN` | Front-End and Website Design |
| 25-06028 | Balan, John Eugene R. | `BalanJohnEugine` | Core OOP Classes and Pregnancy Features |
| 25-04071 | Panganiban, Jefferson B. | `PanganibanJefferson` | Logs, Appointments, and Health Alerts |
| 25-08416 | Recinto, Kenjan R. | `RECINTO, KENJAN` | Backend Integration, Data Storage, Testing, and Documentation |

<img src="divider.svg" alt="" width="100%">

## 🙏 Acknowledgment

We would like to thank:

- **Ms. Fatima Marie P. Agdon, MSCS**, our OOP 101 instructor, for her guidance and support throughout this project.
- **Batangas State University – College of Informatics and Computing Sciences**, for giving us the opportunity to learn and build.
- **Our families and friends**, for their patience and encouragement.

<div align="center">

*Leading Innovations, Transforming Lives, Building the Nation*

</div>
