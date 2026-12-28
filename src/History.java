import java.util.ArrayList;
import java.util.List;

public class History {

    private List<String> entries;

    public History() {
        entries = new ArrayList<>();
    }

    public void addEntry(String status) {
        if (status == null || status.isBlank()) {
            throw new IllegalArgumentException("Status cannot be empty.");
        }

        entries.add("Incident status changed to: " + status);
    }

    public void addEntry() {
        entries.add("History entry recorded.");
    }

    public void updateStatus(String status) {
        addEntry(status);
    }

    public void displayHistory() {
        System.out.println("===== INCIDENT HISTORY =====");

        for (String entry : entries) {
            System.out.println(entry);
        }

        System.out.println("============================");
    }
}