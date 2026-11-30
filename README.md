<p align="center">
 <img src="banner.svg" alt="G-SPOT Banner" width="100%">
</p>

<h1 align="center">🤰 G-SPOT</h1>
# G SPOT: Guided System for Pregnancy, Obstetric & Tracking

OOP 101 project of Team 2 (Dream Team), BatStateU Alangilan.
## OOP Concepts Demonstrated

| OOP Concept | How it was demonstrated |
|---|---|
| **Encapsulation** | Ang attributes ng `User`, `Mother`, `Pregnancy`, at `LogEntry` (tulad ng weight, blood pressure, at personal details) ay declared `private` at ina-access lang sa pamamagitan ng getters at setters. Hindi direktang mababago ng web pages ang data, dahil ang bawat request ay dumadaan sa mga method na ito. |
| **Inheritance** | `Mother`, `Doctor`, at `Admin` ay nag-extend sa parent class na `User`. Ginagamit nila ang shared na `login()` at `displayInfo()` at may sarili silang features at dashboard. Ang `SymptomLog`, `WeightLog`, at `KickLog` naman ay nag-extend sa `LogEntry`, kaya pareho silang may `date` at `notes`. Tinatawag ang parent constructor gamit ang `super()`. |
| **Polymorphism** | Ina-override ng subclasses ang mga method na magkakaiba ang behavior. Ang `getWeeklyTips()` ay nagbibigay ng ibang payo kada trimester, at ang `displayLog()` at `generateReminder()` ay nagpapakita ng ibang content depende kung anong uri ng log o appointment. Ang tamang bersyon ay napipili sa runtime. |
| **Abstraction** | Ang abstract class na `LogEntry` at `User`, pati ang `Trackable` interface, ay nagde-define ng common behavior nang hindi sinasabi kung paano ito gumagana. Tinatawag lang ng web pages ang mga method na ito at hindi na kailangang malaman ang internal na detalye. |
| **Exception Handling** | Ang `try-catch` blocks sa server ang humahawak sa invalid dates, negative weight values, empty fields, at non-numeric input. Imbes na mag-crash ang website, may malinaw na error message na lumalabas sa page. |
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


