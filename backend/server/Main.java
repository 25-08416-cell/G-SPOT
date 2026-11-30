import com.sun.net.httpserver.*; import java.io.IOException; import java.net.*; import java.nio.file.*; import java.time.LocalDate; import java.util.*;
import static java.nio.charset.StandardCharsets.UTF_8;
/** Controller layer: connects the web pages to the OOP classes (sessions + login included). */
public class Main {
    static final Map<String, String> sessions = new HashMap<>();
    public static void main(String[] a) throws Exception {
        Store.load(); HttpServer s = null; int port = 8080;
        while (s == null && port < 8100) { try { s = HttpServer.create(new InetSocketAddress(port), 0); } catch (java.net.BindException e) { port++; } }
        if (s == null) { System.out.println("No free port found between 8080 and 8099."); return; }
        s.createContext("/", Main::files); s.createContext("/api/", Main::api); s.start();
        System.out.println("G SPOT running at http://localhost:" + port);
        try { java.awt.Desktop.getDesktop().browse(URI.create("http://localhost:" + port)); } catch (Throwable e) { }
    }
    static void send(HttpExchange x, int code, String type, byte[] b) throws IOException { x.getResponseHeaders().set("Content-Type", type); x.sendResponseHeaders(code, b.length); x.getResponseBody().write(b); x.close(); }
    static void files(HttpExchange x) throws IOException {
        String p = x.getRequestURI().getPath(); if (p.equals("/")) p = "/index.html"; Path f = Path.of("frontend", p).normalize();
        if (!f.startsWith("frontend") || !Files.isRegularFile(f)) { send(x, 404, "text/plain", "Not found".getBytes()); return; }
        send(x, 200, (p.endsWith(".css") ? "text/css" : p.endsWith(".js") ? "text/javascript" : "text/html") + "; charset=utf-8", Files.readAllBytes(f));
    }
    static void api(HttpExchange x) throws IOException {
        String path = x.getRequestURI().getPath().substring(5), out; int code = 200;
        Map<String, String> q = new HashMap<>();
        for (String kv : new String(x.getRequestBody().readAllBytes(), UTF_8).split("&")) { String[] t = kv.split("=", 2); if (t.length == 2) q.put(URLDecoder.decode(t[0], UTF_8), URLDecoder.decode(t[1], UTF_8)); }
        try { synchronized (Store.class) { out = route(x, path, q); } }
        catch (InvalidInputException e) { code = 400; out = "{\"error\":" + q(e.getMessage()) + "}"; }
        catch (IllegalStateException e) { code = 401; out = "{\"error\":\"Please log in.\"}"; }
        catch (Exception e) { code = 500; out = "{\"error\":\"Something went wrong.\"}"; }
        send(x, code, "application/json; charset=utf-8", out.getBytes(UTF_8));
    }
    static String g(Map<String, String> q, String k) { return q.getOrDefault(k, "").trim(); }
    static String id() { return UUID.randomUUID().toString().substring(0, 8); }
    static LocalDate date(String s) { try { return LocalDate.parse(s); } catch (Exception e) { throw new InvalidInputException("Please enter a valid date."); } }
    static int age(String s) { try { return Integer.parseInt(s); } catch (Exception e) { throw new InvalidInputException("Age must be a number."); } }
    static String start(HttpExchange x, String uid) { String t = UUID.randomUUID().toString(); sessions.put(t, uid); x.getResponseHeaders().add("Set-Cookie", "sid=" + t + "; Path=/; HttpOnly"); return "{\"ok\":true}"; }
    static String sid(HttpExchange x) { String c = x.getRequestHeaders().getFirst("Cookie"); if (c != null) for (String s : c.split(";")) if (s.trim().startsWith("sid=")) return s.trim().substring(4); return ""; }
    static String route(HttpExchange x, String p, Map<String, String> q) {
        switch (p) {
            case "register": { String u = g(q, "username").toLowerCase();
                if (g(q, "name").isEmpty()) throw new InvalidInputException("Name cannot be empty.");
                if (!u.matches("[a-z0-9_]{3,20}")) throw new InvalidInputException("Username must be 3-20 letters, numbers or underscores.");
                if (Store.users.containsKey(u)) throw new InvalidInputException("That username is already taken.");
                if (g(q, "password").length() < 4) throw new InvalidInputException("Password must be at least 4 characters.");
                Store.users.put(u, new Mother(u, g(q, "name"), Store.hash(g(q, "password")), age(g(q, "age")), date(g(q, "lmp")))); Store.save(); return start(x, u); }
            case "login": { Mother m = Store.users.get(g(q, "username").toLowerCase()); if (m == null || !m.login(g(q, "password"))) throw new InvalidInputException("Wrong username or password."); return start(x, m.getUserId()); }
            case "logout": sessions.remove(sid(x)); return "{}";
            case "tips": { int w; try { w = Math.max(1, Math.min(42, (int) Double.parseDouble(g(q, "week")))); } catch (Exception e) { w = 1; }
                return "{\"tri\":" + Pregnancy.tri(w) + ",\"size\":" + q(Pregnancy.size(w)) + ",\"milestone\":" + q(Pregnancy.milestone(w)) + ",\"tips\":" + q(Pregnancy.tipsFor(Pregnancy.tri(w))) + "}"; }
            case "family": { Mother f = Store.users.get(g(q, "u").toLowerCase()); if (f == null) throw new InvalidInputException("No mother found with that username."); return json(f, false); }
        }
        String uid = sessions.get(sid(x)); Mother m = uid == null ? null : Store.users.get(uid); if (m == null) throw new IllegalStateException();
        Pregnancy g = m.getPregnancy();
        switch (p) {
            case "me": return json(m, true);
            case "addlog": g.addLog(LogEntry.create(id(), g(q, "type"), g(q, "date"), g(q, "value"), g(q, "notes"))); break;
            case "dellog": g.removeLog(g(q, "id")); break;
            case "addappt": g.addAppt(new Appointment(id(), g(q, "type"), g(q, "date"), g(q, "time"), g(q, "note"))); break;
            case "delappt": g.removeAppt(g(q, "id")); break;
            case "profile": m.setAge(age(g(q, "age"))); g.setLmp(date(g(q, "lmp"))); break;
            default: throw new InvalidInputException("Unknown request.");
        }
        Store.save(); return json(m, true);
    }
    static String q(String s) { return "\"" + s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", " ") + "\""; }
    static String json(Mother m, boolean full) {
        Pregnancy g = m.getPregnancy(); int w = g.getCurrentWeek();
        String s = "{\"name\":" + q(m.getName()) + ",\"username\":" + q(m.getUserId()) + ",\"age\":" + m.getAge() + ",\"lmp\":" + q("" + g.getLmp()) + ",\"due\":" + q("" + g.computeDueDate()) + ",\"week\":" + w + ",\"tri\":" + g.getTrimester() + ",\"size\":" + q(Pregnancy.size(w)) + ",\"tips\":" + q(g.getWeeklyTips());
        if (full) s += ",\"alerts\":[" + String.join(",", g.checkHealthAlert().stream().map(Main::q).toList()) + "],\"logs\":[" + String.join(",", g.getLogs().stream().map(l -> "{\"id\":" + q(l.getId()) + ",\"type\":" + q(l.type()) + ",\"date\":" + q("" + l.getDate()) + ",\"value\":" + q(l.value()) + ",\"notes\":" + q(l.getNotes()) + "}").toList()) + "]";
        return s + ",\"appts\":[" + String.join(",", g.getAppointments().stream().map(a -> "{\"id\":" + q(a.getId()) + ",\"type\":" + q(a.getType()) + ",\"date\":" + q("" + a.getDate()) + ",\"time\":" + q(a.getTime()) + ",\"note\":" + q(a.getNote()) + ",\"reminder\":" + q(a.generateReminder()) + "}").toList()) + "]}";
    }
}
