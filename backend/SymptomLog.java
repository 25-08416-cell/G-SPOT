import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

class SymptomLog extends LogEntry {
    SymptomLog(String id, String d, String v, String n) { super(id, d, chk(v), n); }
    static String chk(String v) { if (v == null || v.isBlank()) throw new InvalidInputException("Symptom field cannot be empty."); return v; }
    String type() { return "Symptom"; }
    public String alert() { String s = value().toLowerCase(); for (String k : new String[]{"bleeding", "severe", "blurred", "leaking", "fever", "faint"}) if (s.contains(k)) return "Symptom \"" + value() + "\" may need attention. Please consult your doctor."; return null; }
}
