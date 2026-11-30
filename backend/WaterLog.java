import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

class WaterLog extends LogEntry {
    WaterLog(String id, String d, String v, String n) { super(id, d, chk(v), n); }
    static String chk(String v) { double x = num(v, "Water intake"); if (x < 0 || x > 30) throw new InvalidInputException("Water intake must be 0-30 glasses."); return "" + (int) x; }
    String type() { return "Water"; }
    public String alert() { return Integer.parseInt(value()) < 4 ? "Low water intake (" + value() + " glasses). Drink more fluids." : null; }
}
