import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

class Pregnancy {
    private LocalDate lmp; private final List<LogEntry> logs = new ArrayList<>(); private final List<Appointment> appts = new ArrayList<>();
    private static final String[] SIZES = ("poppy seed,sesame seed,lentil,blueberry,raspberry,cherry,strawberry,fig,lime,lemon,peach,apple,avocado,pomegranate,bell pepper,mango,banana,carrot,papaya,grapefruit,cantaloupe,cauliflower,head of lettuce,cabbage,eggplant,butternut squash,large cabbage,coconut,jicama,pineapple,melon,honeydew,romaine bunch,winter melon,leek bunch,mini watermelon,pumpkin").split(",");
    Pregnancy(LocalDate lmp) { setLmp(lmp); }
    void setLmp(LocalDate d) { if (d == null || d.isAfter(LocalDate.now()) || d.isBefore(LocalDate.now().minusDays(294))) throw new InvalidInputException("LMP must be a valid date within the last 42 weeks."); lmp = d; }
    LocalDate getLmp() { return lmp; }
    LocalDate computeDueDate() { return lmp.plusDays(280); }
    int getCurrentWeek() { return (int) (ChronoUnit.DAYS.between(lmp, LocalDate.now()) / 7) + 1; }
    static int tri(int w) { return w <= 13 ? 1 : w <= 27 ? 2 : 3; }
    int getTrimester() { return tri(getCurrentWeek()); }
    static String size(int w) { return w < 4 ? "too small to see yet" : "a " + SIZES[Math.min(w, 40) - 4]; }
    static String milestone(int w) { return w <= 8 ? "Heart begins to beat and major organs start forming." : w <= 13 ? "Fingers and toes form and baby starts to move." : w <= 20 ? "Baby can hear sounds; you may feel first flutters." : w <= 27 ? "Lungs develop and baby responds to touch." : w <= 34 ? "Baby gains weight fast and eyes begin to open." : "Baby settles head-down and gets ready for birth."; }
    static String tipsFor(int t) { switch (t) { case 1: return "Take folic acid, rest well, eat small frequent meals and book your first prenatal checkup."; case 2: return "Stay hydrated, keep logging baby kicks daily and attend your scheduled checkup and ultrasound."; default: return "Pack your hospital bag, learn labor warning signs and keep your doctor's number handy."; } }
    String getWeeklyTips() { return tipsFor(getTrimester()); }
    void addLog(LogEntry e) { logs.add(e); } void removeLog(String id) { logs.removeIf(l -> l.getId().equals(id)); }
    void addAppt(Appointment a) { appts.add(a); } void removeAppt(String id) { appts.removeIf(a -> a.getId().equals(id)); }
    List<LogEntry> getLogs() { List<LogEntry> l = new ArrayList<>(logs); l.sort(Comparator.comparing(LogEntry::getDate).reversed()); return l; }
    List<Appointment> getAppointments() { List<Appointment> l = new ArrayList<>(appts); l.sort(Comparator.comparing(Appointment::getDate)); return l; }
    List<String> checkHealthAlert() { return HealthAlert.check(getLogs()); }
}
