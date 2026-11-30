import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

/** LogEntry (abstract) is the parent of all logs; each subclass validates and alerts differently (polymorphism). */
abstract class LogEntry implements Trackable {
    private final String id, notes, value; private LocalDate date;
    LogEntry(String id, String date, String value, String notes) {
        try { this.date = LocalDate.parse(date); } catch (Exception e) { throw new InvalidInputException("Please enter a valid date."); }
        if (this.date.isAfter(LocalDate.now())) throw new InvalidInputException("Date cannot be in the future.");
        this.id = id; this.value = value; this.notes = notes == null ? "" : notes;
    }
    String getId() { return id; } LocalDate getDate() { return date; } String getNotes() { return notes; } String value() { return value; }
    abstract String type();
    public String displayLog() { return type() + ": " + value; }
    public String alert() { return null; }
    static double num(String s, String f) { try { return Double.parseDouble(s.trim()); } catch (Exception e) { throw new InvalidInputException(f + " must be a number."); } }
    static LogEntry create(String id, String type, String d, String v, String n) {
        switch (type) {
            case "Symptom": return new SymptomLog(id, d, v, n); case "Weight": return new WeightLog(id, d, v, n);
            case "Blood Pressure": return new BPLog(id, d, v, n); case "Water": return new WaterLog(id, d, v, n);
            case "Kicks": return new KickLog(id, d, v, n); default: throw new InvalidInputException("Unknown log type.");
        }
    }
}
