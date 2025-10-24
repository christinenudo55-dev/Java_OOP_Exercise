package Customer;
public class LoyalCustomer extends Customer {
    private double discountRate; // percentage discount

    // Constructor
    public LoyalCustomer(String name, String email, double discountRate) {
        super(name, email);
        this.discountRate = discountRate;
    }

    // Method to apply discount
    public double applyDiscount(double amount) {
        double discountedAmount = amount - (amount * (discountRate / 100));
        System.out.println("💰 Discount applied! Original: ₱" + amount + " | After " + discountRate + "% discount: ₱" + discountedAmount);
        return discountedAmount;
    }

    // Override displayInfo to include discount rate
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Discount Rate: " + discountRate + "%");
    }
}

