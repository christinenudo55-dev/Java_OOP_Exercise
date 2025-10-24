package Customer;
import java.util.ArrayList;
import java.util.List;

public class Customer {
    protected String name;
    protected String email;
    protected List<Double> purchaseHistory;

    // Constructor
    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
        this.purchaseHistory = new ArrayList<>();
    }

    // Method to add a purchase
    public void addPurchase(double amount) {
        if (amount > 0) {
            purchaseHistory.add(amount);
            System.out.println("🛒 Purchase of ₱" + amount + " added for " + name);
        } else {
            System.out.println("⚠️ Invalid purchase amount.");
        }
    }

    // Method to calculate total expenditure
    public double calculateTotalExpenditure() {
        double total = 0;
        for (double purchase : purchaseHistory) {
            total += purchase;
        }
        return total;
    }

    // Display customer information
    public void displayInfo() {
        System.out.println("\n👤 Customer Information:");
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Total Expenditure: ₱" + calculateTotalExpenditure());
    }
}

