<div align="center">

<img src="banner.svg" alt="G SPOT - Guided System for Pregnancy, Obstetric and Tracking" width="100%">

<br>

## **Guided System for Pregnancy, Obstetric & Tracking**

Guided System for Pregnancy, Obstetric & Tracking is a web-based system designed to help expectant mothers monitor their pregnancy, track their health, manage appointments, and stay informed about their baby's development.

</div>

<img src="divider.svg" alt="" width="100%">

## 💡 Overview

Many expectant mothers, especially first-time moms, keep track of their pregnancy using notebooks, phone notes, or scattered reminders. Checkup dates, symptoms, weight changes, and baby movements are easily forgotten, and mothers often feel unsure whether what they experience is normal.

**G SPOT** brings everything together in one organized system. It is a Java-based web application, built with Object-Oriented Programming, that helps expectant mothers record symptoms, appointments, and health data, and gives them weekly baby development guidance and reminders.

<img src="divider.svg" alt="" width="100%">

 ## ✨ Main Features

| Feature | Description |
|---|---|
| **Registration and Profile** | Users create an account by choosing their role (tracking my cycle, expecting, or partner or family) and entering their name, username, password, and last menstrual period (LMP) or due date. This profile becomes the basis for every personalized date, weekly update, and record in the system. |
| **Due Date and Week Calculator** | Once the LMP is entered, the system automatically computes the estimated due date, the current week of pregnancy, the trimester, and the number of days to go. The results appear on the dashboard and profile, so mothers no longer have to count the weeks by hand. |
| **Weekly Baby Development** | Shows how the baby is developing in the current week, including a size comparison such as a cantaloupe, key milestones, and practical tips for the mother. The content changes as the pregnancy moves from one trimester to the next, so mothers know what to expect. |
| **Symptom and Health Logger** | Lets mothers record symptoms, weight, blood pressure, water intake, and baby kicks, each saved with a date and notes. Saved logs can be filtered by type, viewed in one list, and deleted when needed, giving doctors more accurate information during checkups. |
| **Appointment Reminders** | Keeps prenatal checkups, ultrasounds, and vaccines together with their dates, times, and notes in one organized list. Reminders for upcoming appointments help mothers attend their checkups on time instead of relying on notebooks or scattered phone notes. |
| **Health Alerts** | Compares logged values such as weight and blood pressure against preset ranges. When a value looks unusual, the system advises the user to consult a doctor so that early warning signs are noticed sooner. These alerts are general guides and do not replace medical advice. |
| **Family View** | Partners and family members sign up as Partner or family and enter the mother's username to follow along. They can see the current week, the baby's size, and upcoming appointments on a view-only page, and they cannot add, edit, or delete any records. |
| **Input Validation** | The Java backend uses try-catch exception handling to catch invalid dates, negative weight values, empty form fields, and non-numeric input. Instead of crashing, the website shows a clear and easy-to-understand error message right on the page. |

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

## 📐 G SPOT UML Class Diagram

```mermaid
classDiagram
    direction TB

    class User {
        <<abstract>>
        -userId
        -name
        -password
        +login()
        +displayInfo()
        +role()*
    }
    class Mother {
        -age
        -pregnancy
        +setAge()
        +role()
    }
    class Doctor {
        +role()
    }
    class Admin {
        +role()
    }
    class Pregnancy {
        -lmp
        -logs
        -appts
        +computeDueDate()
        +getCurrentWeek()
        +getTrimester()
        +getWeeklyTips()
        +checkHealthAlert()
        +addLog()
        +viewLogs()
    }
    class Trackable {
        <<interface>>
        +displayLog()
        +alert()
    }
    class LogEntry {
        <<abstract>>
        -id
        -date
        -notes
        -value
        +type()*
        +displayLog()
        +alert()
        +create()
    }
    class SymptomLog
    class WeightLog
    class BPLog
    class WaterLog
    class KickLog
    class Appointment {
        -type
        -date
        -time
        -note
        +generateReminder()
    }
    class HealthAlert {
        +check()
    }
    class InvalidInputException
    class Store {
        +save()
        +load()
        +hash()
    }
    class Main {
        +main()
        +route()
    }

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

## 📷 Sample Output

| 🔐 Login | 🏠 Dashboard |
|:---:|:---:|
| <img src="screenshots/login.png" alt="Login" width="100%"> | <img src="screenshots/dashboard.png" alt="Dashboard" width="100%"> |

| 📝 Health and Symptom Logger | 🩺 Appointment Manager |
|:---:|:---:|
| <img src="screenshots/health_logs.png" alt="Logger" width="100%"> | <img src="screenshots/appointments.png" alt="Appointments" width="100%"> |

| 👶 Weekly Baby Development | 👨‍👩‍👧 Family View |
|:---:|:---:|
| <img src="screenshots/weekly_tips.png" alt="Weekly Tips" width="100%"> | <img src="screenshots/family_view.png" alt="Family View" width="100%"> |

| ⚠️ Clear Error Messages |
|:---:|
| <img src="screenshots/errors.png" alt="Errors" width="50%"> |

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


