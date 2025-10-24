package CustomerOrder;


public class OnlineOrder extends CustomerOrder {
    private String deliveryAddress;
    private String trackingNumber;
    private String trackingStatus;

    // Constructor
    public OnlineOrder(String orderId, String customer, String orderDate, String deliveryAddress, String trackingNumber) {
        super(orderId, customer, orderDate);
        this.deliveryAddress = deliveryAddress;
        this.trackingNumber = trackingNumber;
        this.trackingStatus = "Order Placed";
    }

    // Method to calculate delivery time based on address (simple logic)
    public int calculateDeliveryTime() {
        if (deliveryAddress.toLowerCase().contains("manila")) {
            return 2; // 2 days for local delivery
        } else if (deliveryAddress.toLowerCase().contains("luzon")) {
            return 4; // 4 days for nearby regions
        } else if (deliveryAddress.toLowerCase().contains("visayas")) {
            return 6; // 6 days for mid-distance
        } else if (deliveryAddress.toLowerCase().contains("mindanao")) {
            return 8; // 8 days for far regions
        } else {
            return 10; // default for unknown addresses
        }
    }

    // Method to update tracking status
    public void updateTrackingStatus(String newStatus) {
        this.trackingStatus = newStatus;
        System.out.println("📦 Tracking status updated to: " + trackingStatus);
    }

    // Display online order details
    @Override
    public void displayOrderDetails() {
        super.displayOrderDetails();
        System.out.println("Delivery Address: " + deliveryAddress);
        System.out.println("Tracking Number: " + trackingNumber);
        System.out.println("Current Tracking Status: " + trackingStatus);
        System.out.println("Estimated Delivery Time: " + calculateDeliveryTime() + " days");
    }
}

