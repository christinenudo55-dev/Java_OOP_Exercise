package Event;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Event {
    protected String eventName;
    protected LocalDate eventDate;
    protected String location;

    // Constructor
    public Event(String eventName, String eventDate, String location) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        this.eventName = eventName;
        this.eventDate = LocalDate.parse(eventDate, formatter);
        this.location = location;
    }

    // Display event details
    public void displayDetails() {
        System.out.println("\n📅 Event Details:");
        System.out.println("Event Name: " + eventName);
        System.out.println("Date: " + eventDate);
        System.out.println("Location: " + location);
    }

    // Check if two events conflict (same date and location)
    public boolean hasConflict(Event other) {
        return this.eventDate.equals(other.eventDate) && this.location.equalsIgnoreCase(other.location);
    }
}

