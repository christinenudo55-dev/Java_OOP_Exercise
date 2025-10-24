package Reservations;
public class RailwayReservation extends Reservation {
    private String seatNumber;

    // Constructor
    public RailwayReservation(String reservationId, String customerName, String reservationDate, String seatNumber) {
        super(reservationId, customerName, reservationDate);
        this.seatNumber = seatNumber;
    }

    // Override display method
    @Override
    public void displayDetails() {
        System.out.println("\n🚆 Railway Reservation Details:");
        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Reservation Date: " + reservationDate);
        System.out.println("Seat Number: " + seatNumber);
        System.out.println("Status: " + status);
    }

    // Modify seat number
    public void modifySeat(String newSeat) {
        this.seatNumber = newSeat;
        System.out.println("💺 Seat number updated to: " + seatNumber);
    }
}
