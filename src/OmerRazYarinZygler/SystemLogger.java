package OmerRazYarinZygler;

//Omer Raz & Yarin Zygler

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * SystemLogger - Implements the Singleton design pattern.
 * FEATURE ADDED:
 * A system-wide action history log that records and displays every successful management action (e.g., adding staff or committees).
 * PROBLEM SOLVED:
 * Ensures only one shared history instance exists in memory across the entire system.
 * This guarantees that all actions are logged to the exact same list without needing to pass a logger object everywhere.
 */
public class SystemLogger {

    private static SystemLogger instance;
    private final List<String> history;

    private SystemLogger() {
        history = new ArrayList<>();
    }

    public static SystemLogger getInstance() {
        if (instance == null) {
            instance = new SystemLogger();
        }
        return instance;
    }

    public void log(String action) {
        history.add("[" + LocalDateTime.now() + "] " + action);
    }

    public void printHistory() {
        if (history.isEmpty()) {
            System.out.println("No actions have been logged yet.");
            return;
        }
        System.out.println("\nSystem Action History:");
        for (String entry : history) {
            System.out.println(entry);
        }
    }
}
