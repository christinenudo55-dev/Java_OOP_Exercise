package Event;
import java.util.List;

public class MusicalPerformance extends Event {
    private List<String> performers;
    private String genre;

    // Constructor
    public MusicalPerformance(String eventName, String eventDate, String location, List<String> performers, String genre) {
        super(eventName, eventDate, location);
        this.performers = performers;
        this.genre = genre;
    }

    // Display performance details
    @Override
    public void displayDetails() {
        System.out.println("\n🎵 Musical Performance Details:");
        System.out.println("Event: " + eventName);
        System.out.println("Date: " + eventDate);
        System.out.println("Location: " + location);
        System.out.println("Genre: " + genre);
        System.out.println("Performers: " + String.join(", ", performers));
    }
}

