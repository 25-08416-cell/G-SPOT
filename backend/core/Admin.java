import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

class Admin extends User { Admin(String i, String n, String p) { super(i, n, p); } String role() { return "Admin"; } }
