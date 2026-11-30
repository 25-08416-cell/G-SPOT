import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

class KickLog extends LogEntry {
    KickLog(String id, String d, String v, String n) { super(id, d, chk(v), n); }
    static String chk(String v) { double x = num(v, "Kick count"); if (x < 0 || x > 200) throw new InvalidInputException("Kick count must be 0-200."); return "" + (int) x; }
    String type() { return "Kicks"; }
    public String alert() { return Integer.parseInt(value()) < 10 ? "Only " + value() + " kicks logged. If movement stays low, consult your doctor." : null; }
}
