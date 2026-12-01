# OOP Concepts in G SPOT

Every concept below is used in the Java backend (`backend/`). File paths point to the real source.

## Encapsulation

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

## Inheritance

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

## Polymorphism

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

## Abstraction

- `User` and `LogEntry` are abstract classes with abstract methods (`role()` and `type()`) that each subclass must define.
- The `Trackable` interface defines the common behavior (`displayLog()` and `alert()`) without any code.
- The web server only calls these methods and does not need to know how each log works internally.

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

## Exception Handling

- `InvalidInputException` is a custom exception thrown for invalid dates, negative weight, empty fields and non-numeric input.
- `Main` catches it and sends a clear error message to the web page instead of crashing.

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

## Arrays / Data Handling

- `ArrayList` stores logs and appointments in `Pregnancy`, and a `Map` stores the users while the server runs.
- `Store` saves everything to text files in `DATABASE/` so the data is still there after a restart.

Example (`backend/core/Pregnancy.java`):

```java
private final List<LogEntry> logs = new ArrayList<>();
private final List<Appointment> appts = new ArrayList<>();
```
