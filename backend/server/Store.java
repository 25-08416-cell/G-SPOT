import java.io.IOException; import java.nio.file.*; import java.security.MessageDigest; import java.time.LocalDate; import java.util.*;
/** File storage (tab-separated text) + ArrayList/Map data handling. */
class Store {
    static final Map<String, Mother> users = new LinkedHashMap<>(); static final Path D = Path.of("DATABASE");
    static String hash(String s) { try { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(s.getBytes())); } catch (Exception e) { return s; } }
    static String c(String s) { return s == null ? "" : s.replaceAll("[\\t\\r\\n]", " "); }
    static void save() {
        try { Files.createDirectories(D); StringBuilder u = new StringBuilder(), l = new StringBuilder(), a = new StringBuilder();
            for (Mother m : users.values()) { Pregnancy g = m.getPregnancy();
                u.append(String.join("\t", m.getUserId(), c(m.getName()), m.getPassword(), "" + m.getAge(), "" + g.getLmp())).append("\n");
                for (LogEntry e : g.getLogs()) l.append(String.join("\t", m.getUserId(), e.getId(), e.type(), "" + e.getDate(), c(e.value()), c(e.getNotes()))).append("\n");
                for (Appointment p : g.getAppointments()) a.append(String.join("\t", m.getUserId(), p.getId(), c(p.getType()), "" + p.getDate(), c(p.getTime()), c(p.getNote()))).append("\n"); }
            Files.writeString(D.resolve("users.txt"), u.toString()); Files.writeString(D.resolve("logs.txt"), l.toString()); Files.writeString(D.resolve("appts.txt"), a.toString());
        } catch (IOException e) { System.out.println("Save failed: " + e.getMessage()); }
    }
    static List<String[]> rows(String f) throws IOException { List<String[]> r = new ArrayList<>(); Path p = D.resolve(f); if (Files.exists(p)) for (String s : Files.readAllLines(p)) if (!s.isBlank()) r.add(s.split("\t", -1)); return r; }
    static void load() {
        try { for (String[] t : rows("users.txt")) try { users.put(t[0], new Mother(t[0], t[1], t[2], Integer.parseInt(t[3]), LocalDate.parse(t[4]))); } catch (Exception e) { }
            for (String[] t : rows("logs.txt")) try { users.get(t[0]).getPregnancy().addLog(LogEntry.create(t[1], t[2], t[3], t[4], t[5])); } catch (Exception e) { }
            for (String[] t : rows("appts.txt")) try { users.get(t[0]).getPregnancy().addAppt(new Appointment(t[1], t[2], t[3], t[4], t[5])); } catch (Exception e) { }
        } catch (IOException e) { System.out.println("Load failed: " + e.getMessage()); }
    }
}
