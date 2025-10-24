package Reservations;
public class ReservationMain {
    public static void main(String[] args) {
        // Create Resort Reservation
        ResortReservation resortRes = new ResortReservation(
            "RES1001",
            "Christine Nudo",
            "2025-12-15",
            204
        );

        // Create Railway Reservation
        RailwayReservation railwayRes = new RailwayReservation(
            "RAIL5678",
            "Christine Nudo",
            "2025-11-05",
            "B12"
        );

        // Display initial details
        resortRes.displayDetails();
        railwayRes.displayDetails();

        // Update and modify details
        System.out.println("\n🔧 Updating Reservation Details...");
        resortRes.updateStatus("Confirmed");
        resortRes.modifyRoom(301);
        resortRes.modifyReservation("2025-12-18");

        railwayRes.updateStatus("Checked-In");
        railwayRes.modifySeat("C10");

        // Display updated details
        System.out.println("\n✅ Updated Reservation Information:");
        resortRes.displayDetails();
        railwayRes.displayDetails();
    }
}

