package TravelBooking;
public class TravelBookingMain {
    public static void main(String[] args) {
        // Create a TravelBooking object
        TravelBooking bookingSystem = new TravelBooking();

        // Search for flights and hotels
        bookingSystem.searchFlights();
        bookingSystem.searchHotels();

        // Book reservations
        bookingSystem.bookReservation("Flight 101 - Manila to Cebu");
        bookingSystem.bookReservation("Hotel Paradise - Cebu");

        // Show all reservations
        bookingSystem.showReservations();

        // Cancel a reservation
        bookingSystem.cancelReservation("Hotel Paradise - Cebu");

        // Display updated reservations
        bookingSystem.showReservations();
    }
}

