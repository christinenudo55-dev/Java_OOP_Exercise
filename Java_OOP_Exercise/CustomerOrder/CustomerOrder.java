package CustomerOrder;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class CustomerOrder {
    protected String orderId;
    protected String customer;
    protected LocalDate orderDate;

    // Constructor
    public CustomerOrder(String orderId, String customer, String orderDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        this.orderId = orderId;
        this.customer = customer;
        this.orderDate = LocalDate.parse(orderDate, formatter);
    }

    // Display order details
    public void displayOrderDetails() {
        System.out.println("\n🧾 Order Details:");
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customer);
        System.out.println("Order Date: " + orderDate);
    }
}
