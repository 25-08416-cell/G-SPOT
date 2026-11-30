import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

class BPLog extends LogEntry {
    BPLog(String id, String d, String v, String n) { super(id, d, chk(v), n); }
    static String chk(String v) { String[] p = v == null ? new String[0] : v.split("/"); if (p.length != 2) throw new InvalidInputException("Blood pressure must look like 110/70.");
        double s = num(p[0], "Blood pressure"), d = num(p[1], "Blood pressure"); if (s < 60 || s > 250 || d < 30 || d > 150) throw new InvalidInputException("Blood pressure values look invalid."); return (int) s + "/" + (int) d; }
    String type() { return "Blood Pressure"; }
    public String alert() { String[] p = value().split("/"); int s = Integer.parseInt(p[0]), d = Integer.parseInt(p[1]);
        if (s >= 140 || d >= 90) return "High blood pressure (" + value() + "). Please consult your doctor."; if (s < 90 || d < 60) return "Low blood pressure (" + value() + "). Please consult your doctor."; return null; }
}
