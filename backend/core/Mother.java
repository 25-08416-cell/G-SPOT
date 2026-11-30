import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

class Mother extends User {
    private int age; private final Pregnancy pregnancy;
    Mother(String id, String n, String p, int age, LocalDate lmp) { super(id, n, p); setAge(age); pregnancy = new Pregnancy(lmp); }
    void setAge(int a) { if (a < 12 || a > 60) throw new InvalidInputException("Age must be between 12 and 60."); age = a; }
    int getAge() { return age; } Pregnancy getPregnancy() { return pregnancy; }
    String role() { return "Mother"; }
}
