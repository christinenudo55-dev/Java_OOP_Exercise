package Event;
public class Seminar extends Event {
    private int numberOfSpeakers;
    private String topic;

    // Constructor
    public Seminar(String eventName, String eventDate, String location, int numberOfSpeakers, String topic) {
        super(eventName, eventDate, location);
        this.numberOfSpeakers = numberOfSpeakers;
        this.topic = topic;
    }

    // Display seminar details
    @Override
    public void displayDetails() {
        System.out.println("\n🎓 Seminar Details:");
        System.out.println("Title: " + eventName);
        System.out.println("Date: " + eventDate);
        System.out.println("Location: " + location);
        System.out.println("Topic: " + topic);
        System.out.println("Number of Speakers: " + numberOfSpeakers);
    }
}

