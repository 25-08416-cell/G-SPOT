import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

class Appointment {
    private final String id; private final String type, time, note; private LocalDate date;
    Appointment(String id, String type, String date, String time, String note) {
        if (type == null || type.isBlank()) throw new InvalidInputException("Appointment type cannot be empty.");
        try { this.date = LocalDate.parse(date); } catch (Exception e) { throw new InvalidInputException("Please enter a valid date."); }
        this.id = id; this.type = type; this.time = time == null ? "" : time; this.note = note == null ? "" : note;
    }
    String getId() { return id; } String getType() { return type; } LocalDate getDate() { return date; } String getTime() { return time; } String getNote() { return note; }
    String generateReminder() { long d = ChronoUnit.DAYS.between(LocalDate.now(), date); return d < 0 ? "Past" : d == 0 ? "Today!" : d == 1 ? "Tomorrow" : "In " + d + " days"; }
}
