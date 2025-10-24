package Reservations;
public class ResortReservation extends Reservation {
    private int roomNumber;

    // Constructor
    public ResortReservation(String reservationId, String customerName, String reservationDate, int roomNumber) {
        super(reservationId, customerName, reservationDate);
        this.roomNumber = roomNumber;
    }

    // Override display method
    @Override
    public void displayDetails() {
        System.out.println("\n🏖️ Resort Reservation Details:");
        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Reservation Date: " + reservationDate);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Status: " + status);
    }

    // Modify room number
    public void modifyRoom(int newRoomNumber) {
        this.roomNumber = newRoomNumber;
        System.out.println("🏠 Room number updated to: " + roomNumber);
    }
}
