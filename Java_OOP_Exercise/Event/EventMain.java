package Event;
import java.util.Arrays;

public class EventMain {
    public static void main(String[] args) {
        // Create a Seminar
        Seminar seminar = new Seminar(
            "AI in Education",
            "2025-11-10",
            "Tech Convention Center",
            5,
            "Artificial Intelligence and Learning"
        );

        // Create a Musical Performance
        MusicalPerformance concert = new MusicalPerformance(
            "Rock Fest",
            "2025-11-10",
            "Tech Convention Center",
            Arrays.asList("The Soundwaves", "Electric Pulse"),
            "Rock"
        );

        // Display details
        seminar.displayDetails();
        concert.displayDetails();

        // Check for event conflict
        System.out.println("\n⚠️ Checking for conflicts...");
        if (seminar.hasConflict(concert)) {
            System.out.println("❌ Conflict detected: Both events are at the same location and date!");
        } else {
            System.out.println("✅ No conflicts found.");
        }
    }
}

