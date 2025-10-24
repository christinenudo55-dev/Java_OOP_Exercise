package Airplane;
public class AirplaneMain {
    public static void main(String[] args) {
        // Create Airplane objects
        Airplane flight1 = new Airplane("PR123", "Manila", "10:30 AM");
        Airplane flight2 = new Airplane("CX987", "Hong Kong", "2:45 PM");

        // Display flight information
        flight1.displayFlightInfo();
        flight2.displayFlightInfo();

        // Check initial flight status
        System.out.println("\nChecking flight statuses:");
        flight1.checkStatus();
        flight2.checkStatus();

        // Simulate delay for one flight
        System.out.println("\nUpdating flight status...");
        flight1.delayFlight("12:00 PM");

        // Display updated flight information
        flight1.displayFlightInfo();
        flight2.displayFlightInfo();
    }
}
