package Reservations;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Reservation {
    protected String reservationId;
    protected String customerName;
    protected LocalDate reservationDate;
    protected String status;

    // Constructor
    public Reservation(String reservationId, String customerName, String reservationDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        this.reservationId = reservationId;
        this.customerName = customerName;
        this.reservationDate = LocalDate.parse(reservationDate, formatter);
        this.status = "Pending";
    }

    // Method to display reservation details
    public void displayDetails() {
        System.out.println("\n📅 Reservation Details:");
        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Reservation Date: " + reservationDate);
        System.out.println("Status: " + status);
    }

    // Method to check reservation status
    public void checkStatus() {
        System.out.println("Current Status: " + status);
    }

    // Method to modify reservation details
    public void modifyReservation(String newDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        this.reservationDate = LocalDate.parse(newDate, formatter);
        System.out.println("📆 Reservation date updated to: " + reservationDate);
    }

    // Method to update status
    public void updateStatus(String newStatus) {
        this.status = newStatus;
        System.out.println("🔄 Status updated to: " + status);
    }
}

