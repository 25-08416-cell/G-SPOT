import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

/** User (abstract) is the parent of Mother, Doctor and Admin: they share one login system. */
abstract class User {
    private final String userId, name; private final String password; // password is stored hashed
    User(String id, String name, String hashed) { userId = id; this.name = name; password = hashed; }
    String getUserId() { return userId; } String getName() { return name; } String getPassword() { return password; }
    boolean login(String plain) { return password.equals(Store.hash(plain)); }
    abstract String role();
    String displayInfo() { return role() + ": " + name; }
}
