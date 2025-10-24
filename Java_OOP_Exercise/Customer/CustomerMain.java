package Customer;
public class CustomerMain {
    public static void main(String[] args) {
        // Create a regular customer
        Customer customer1 = new Customer("Christine Nudo", "christine.nudo@email.com");
        customer1.addPurchase(1500);
        customer1.addPurchase(2500);
        customer1.displayInfo();

        // Create a loyal customer
        LoyalCustomer loyalCustomer = new LoyalCustomer("Michelle Nudo", "mich.nudo@email.com", 10.0);
        loyalCustomer.addPurchase(5000);
        loyalCustomer.addPurchase(2000);

        // Apply discount to a new purchase
        double discountedPurchase = loyalCustomer.applyDiscount(3000);
        loyalCustomer.addPurchase(discountedPurchase);

        loyalCustomer.displayInfo();
    }
}

