import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

class Doctor extends User { Doctor(String i, String n, String p) { super(i, n, p); } String role() { return "Doctor"; } }
