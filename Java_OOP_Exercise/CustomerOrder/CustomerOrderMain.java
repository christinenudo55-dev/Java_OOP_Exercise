package CustomerOrder;
public class CustomerOrderMain {
    public static void main(String[] args) {
        // Create a sample online order
        OnlineOrder order = new OnlineOrder(
            "ORD-001",
            "Christine Nudo",
            "2025-10-23",
            "Cebu City, Visayas",
            "TRK123456PH"
        );

        // Display initial order details
        order.displayOrderDetails();

        // Update tracking status
        System.out.println("\n🚚 Updating Tracking Progress...");
        order.updateTrackingStatus("Shipped from Warehouse");
        order.updateTrackingStatus("Out for Delivery");
        order.updateTrackingStatus("Delivered Successfully");

        // Display final order details
        System.out.println("\n✅ Final Order Summary:");
        order.displayOrderDetails();
    }
}

