package TravelBooking;
import java.util.ArrayList;
import java.util.List;

public class TravelBooking {
    private List<String> flights;
    private List<String> hotels;
    private List<String> reservations;

    // Constructor
    public TravelBooking() {
        flights = new ArrayList<>();
        hotels = new ArrayList<>();
        reservations = new ArrayList<>();

        // Add some sample data
        flights.add("Flight 101 - Manila to Cebu");
        flights.add("Flight 202 - Manila to Davao");
        flights.add("Flight 303 - Cebu to Boracay");

        hotels.add("Hotel Paradise - Cebu");
        hotels.add("Sunset Resort - Boracay");
        hotels.add("City Inn - Davao");
    }

    // Method to search for available flights
    public void searchFlights() {
        System.out.println("\n✈️ Available Flights:");
        for (String flight : flights) {
            System.out.println("- " + flight);
        }
    }

    // Method to search for available hotels
    public void searchHotels() {
        System.out.println("\n🏨 Available Hotels:");
        for (String hotel : hotels) {
            System.out.println("- " + hotel);
        }
    }

    // Method to book a reservation
    public void bookReservation(String reservation) {
        reservations.add(reservation);
        System.out.println("✅ Reservation booked: " + reservation);
    }

    // Method to cancel a reservation
    public void cancelReservation(String reservation) {
        if (reservations.remove(reservation)) {
            System.out.println("❌ Reservation cancelled: " + reservation);
        } else {
            System.out.println("⚠️ Reservation not found: " + reservation);
        }
    }

    // Display all reservations
    public void showReservations() {
        System.out.println("\n📋 Current Reservations:");
        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
        } else {
            for (String r : reservations) {
                System.out.println("- " + r);
            }
        }
    }
}
