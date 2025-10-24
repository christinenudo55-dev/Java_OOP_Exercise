package ElectronicsProduct;
public class WashingMachine extends ElectronicsProduct {
    private int warrantyPeriod; // in years

    // Constructor
    public WashingMachine(String productID, String name, double price, int warrantyPeriod) {
        super(productID, name, price);
        this.warrantyPeriod = warrantyPeriod;
    }

    // Method to extend warranty
    public void extendWarranty(int extraYears) {
        if (extraYears > 0) {
            warrantyPeriod += extraYears;
            System.out.println("✅ Warranty extended by " + extraYears + " years. Total warranty: " + warrantyPeriod + " years.");
        } else {
            System.out.println("⚠️ Invalid extension period!");
        }
    }

    // Override displayDetails to include warranty info
    @Override
    public void displayDetails() {
        System.out.println("\n🧺 Washing Machine Details:");
        System.out.println("Product ID: " + productID);
        System.out.println("Name: " + name);
        System.out.println("Price: ₱" + price);
        System.out.println("Warranty Period: " + warrantyPeriod + " years");
    }
}

