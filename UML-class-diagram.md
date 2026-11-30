# G SPOT UML Class Diagram (Recinto, Kenjan R.)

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
