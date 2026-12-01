<p align="center">
  <img src="banner%20(1).svg" alt="G SPOT - Guided System for Pregnancy, Obstetric and Tracking" width="100%">
</p>

## **Guided System for Pregnancy, Obstetric & Tracking**

Guided System for Pregnancy, Obstetric & Tracking is a web-based system designed to help expectant mothers monitor their pregnancy, track their health, manage appointments, and stay informed about their baby's development.

</div>

<img src="divider.svg" alt="" width="100%">

## 💡 Overview

Many expectant mothers, especially first-time moms, keep track of their pregnancy using notebooks, phone notes, or scattered reminders. Checkup dates, symptoms, weight changes, and baby movements are easily forgotten, and mothers often feel unsure whether what they experience is normal.

**G SPOT** brings everything together in one organized system. It is a Java-based web application, built with Object-Oriented Programming, that helps expectant mothers record symptoms, appointments, and health data, and gives them weekly baby development guidance and reminders.

<img src="divider.svg" alt="" width="100%">

 ## ✨ Project Features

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

- `User` keeps its fields (`userId`, `name`, `password`) `private`, so no other class can change account data directly.
- Passwords are stored as SHA-256 hashes, and `login()` compares them inside the class so the password is never exposed.
- `Mother.setAge()` validates the value before saving it, and `Pregnancy.getLogs()` returns a defensive copy (`new ArrayList<>(logs)`) so outside code cannot modify the internal list.

Example (`backend/core/User.java`):

```java
abstract class User {
    private final String userId, name;
    private final String password; // stored as a SHA-256 hash

    User(String id, String name, String hashed) { userId = id; this.name = name; password = hashed; }

    String getUserId() { return userId; }
    String getName() { return name; }
    String getPassword() { return password; }
    boolean login(String plain) { return password.equals(Store.hash(plain)); }
}
```

Example (`backend/core/Mother.java`):

```java
private int age;

void setAge(int a) {
    if (a < 12 || a > 60) throw new InvalidInputException("Age must be between 12 and 60.");
    age = a;
}
```

#### 🧬 Inheritance

- `User` is the parent class of `Mother`, `Doctor` and `Admin`. All three share the same login system.
- `LogEntry` is the parent class of `SymptomLog`, `WeightLog`, `BPLog`, `WaterLog` and `KickLog`, so every log shares an id, a date, notes and a value.

Example (`backend/core/`, `backend/logs/`):

```java
class Mother extends User { ... }
class Doctor extends User { String role() { return "Doctor"; } }
class Admin  extends User { String role() { return "Admin"; } }

class SymptomLog extends LogEntry { ... }
class WeightLog  extends LogEntry { ... }
class BPLog      extends LogEntry { ... }
class WaterLog   extends LogEntry { ... }
class KickLog    extends LogEntry { ... }
```

#### 🎭 Polymorphism

- `alert()` has the same name in every log type but a different rule in each one: blood pressure, water intake and kick count are all checked differently.
- `HealthAlert` calls `alert()` on any `LogEntry` and Java runs the version of the real log type.
- `role()` also gives a different answer for `Mother`, `Doctor` and `Admin`.

Example (`backend/logs/BPLog.java`, `WaterLog.java`, `KickLog.java`):

```java
// BPLog
public String alert() {
    String[] p = value().split("/"); int s = Integer.parseInt(p[0]), d = Integer.parseInt(p[1]);
    if (s >= 140 || d >= 90) return "High blood pressure (" + value() + "). Please consult your doctor.";
    if (s < 90 || d < 60)    return "Low blood pressure (" + value() + "). Please consult your doctor.";
    return null;
}
// WaterLog
public String alert() {
    return Integer.parseInt(value()) < 4 ? "Low water intake (" + value() + " glasses). Drink more fluids." : null;
}
// KickLog
public String alert() {
    return Integer.parseInt(value()) < 10 ? "Only " + value() + " kicks logged. If movement stays low, consult your doctor." : null;
}
```

Example (`backend/logs/HealthAlert.java`):

```java
for (LogEntry l : logs) {
    String a = l.alert(); // runs the alert() of the actual log type
    if (a != null && !l.getDate().isBefore(cut)) r.add(l.getDate() + ": " + a);
}
```

#### 🎯 Abstraction

- `User` and `LogEntry` are abstract classes with abstract methods (`role()` and `type()`) that each subclass must define.
- The `Trackable` interface defines the common behavior (`displayLog()` and `alert()`) without any code.
- `Store.java` hides how data is saved, so `Main.java` simply calls `load()` and `save()` without knowing the storage details.

Example (`backend/core/User.java`, `backend/logs/Trackable.java`, `backend/logs/LogEntry.java`):

```java
abstract class User {
    abstract String role();
    String displayInfo() { return role() + ": " + name; }
}

interface Trackable { String displayLog(); String alert(); }

abstract class LogEntry implements Trackable {
    abstract String type();
    public String displayLog() { return type() + ": " + value(); }
    public String alert() { return null; } // default: no alert
}
```

#### 🛡️ Exception Handling

- `InvalidInputException` is a custom exception thrown for invalid dates, negative weight, empty fields and non-numeric input.
- `Main.java` catches it and sends a clear error message to the web page instead of crashing.

Example (`backend/logs/WeightLog.java`):

```java
static String chk(String v) {
    double x = num(v, "Weight");
    if (x <= 0) throw new InvalidInputException("Weight cannot be negative.");
    if (x > 300) throw new InvalidInputException("Weight looks too large.");
    return "" + x;
}
```

Example (`backend/server/Main.java`):

```java
try { synchronized (Store.class) { out = route(x, path, q); } }
catch (InvalidInputException e) { code = 400; out = "{\"error\":" + q(e.getMessage()) + "}"; }
catch (Exception e) { code = 500; out = "{\"error\":\"Something went wrong.\"}"; }
```

#### 🧩 Composition

- `Mother` owns a `Pregnancy`, and `Pregnancy` stores its `LogEntry` and `Appointment` objects in `ArrayList`s.
- `HealthAlert` checks these logs to produce alerts.

Example (`backend/core/Pregnancy.java`):

```java
private final List<LogEntry> logs = new ArrayList<>();
private final List<Appointment> appts = new ArrayList<>();
```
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

| 🏡 Landing Page | 📝 Sign Up |
|:---:|:---:|
| <img src="screenshots/landing.png" alt="Landing Page" width="100%"> | <img src="screenshots/signup.png" alt="Sign Up" width="100%"> |

| 🔐 Login | 🏠 Dashboard |
|:---:|:---:|
| <img src="screenshots/login%20(2).png" alt="Login" width="100%"> | <img src="screenshots/dashboard%20(2).png" alt="Dashboard" width="100%"> |

| 📝 Health and Symptom Logger | 🩺 Appointment Manager |
|:---:|:---:|
| <img src="screenshots/health_logs%20(2).png" alt="Logger" width="100%"> | <img src="screenshots/appointments%20(2).png" alt="Appointments" width="100%"> |

| 👤 My Profile |
|:---:|
| <img src="screenshots/profile.png" alt="My Profile" width="50%"> |

<img src="divider.svg" alt="" width="100%">

## 💖 Thank You

Thank you for checking out **G SPOT**! We built this with every expectant mother in mind, because no mom should have to keep track of her pregnancy alone. We hope this project makes the journey a little calmer, a little more organized, and a lot more joyful. 🤍

> ⚕️ **Disclaimer:** G SPOT provides general information only and does not replace medical advice or diagnosis. Always consult a licensed doctor for medical concerns.

<img src="divider.svg" alt="" width="100%">

## 🧑‍💻 Team Members

**DREAM TEAM** · Team 2 · Section 2106
### 🎴 Meet the Hunters

<img width="960" height="766" alt="team" src="https://github.com/user-attachments/assets/1e9de75a-b89a-4045-b291-b51d567827b8" />


<img src="divider.svg" alt="" width="100%">

## 🙏 Acknowledgment

We would like to thank:

- **Ms. Fatima Marie P. Agdon, MSCS**, our OOP 101 instructor, for her guidance and support throughout this project.
- **Batangas State University – College of Informatics and Computing Sciences**, for giving us the opportunity to learn and build.
- **Our families and friends**, for their patience and encouragement.

<div align="center">


