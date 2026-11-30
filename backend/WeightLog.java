import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

class WeightLog extends LogEntry {
    WeightLog(String id, String d, String v, String n) { super(id, d, chk(v), n); }
    static String chk(String v) { double x = num(v, "Weight"); if (x <= 0) throw new InvalidInputException("Weight cannot be negative."); if (x > 300) throw new InvalidInputException("Weight looks too large."); return "" + x; }
    String type() { return "Weight"; }
}
