package Airplane;
public class Airplane {
    // Attributes
    private String flightNumber;
    private String destination;
    private String departureTime;
    private boolean isDelayed;

    // Constructor
    public Airplane(String flightNumber, String destination, String departureTime) {
        this.flightNumber = flightNumber;
        this.destination = destination;
        this.departureTime = departureTime;
        this.isDelayed = false; // default: flight is on time
    }

    // Getter and Setter methods
    public String getFlightNumber() {
        return flightNumber;
    }

    public String getDestination() {
        return destination;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public boolean isDelayed() {
        return isDelayed;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    // Method to check flight status
    public void checkStatus() {
        if (isDelayed) {
            System.out.println("Flight " + flightNumber + " to " + destination + " is delayed.");
        } else {
            System.out.println("Flight " + flightNumber + " to " + destination + " is on time.");
        }
    }

    // Method to delay the flight
    public void delayFlight(String newTime) {
        this.isDelayed = true;
        this.departureTime = newTime;
        System.out.println("Flight " + flightNumber + " has been delayed. New departure time: " + departureTime);
    }

    // Display flight information
    public void displayFlightInfo() {
        System.out.println("\n--- Flight Information ---");
        System.out.println("Flight Number: " + flightNumber);
        System.out.println("Destination: " + destination);
        System.out.println("Departure Time: " + departureTime);
        System.out.println("Status: " + (isDelayed ? "Delayed" : "On Time"));
        System.out.println("---------------------------");
    }
}
