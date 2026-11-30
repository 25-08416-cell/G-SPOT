import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

/** Preset alert ranges live in each log's alert() (polymorphism); this class collects the recent ones. */
class HealthAlert {
    static List<String> check(List<LogEntry> logs) {
        List<String> r = new ArrayList<>(); LocalDate cut = LocalDate.now().minusDays(3);
        for (LogEntry l : logs) { String a = l.alert(); if (a != null && !l.getDate().isBefore(cut)) r.add(l.getDate() + ": " + a); }
        return r;
    }
}
