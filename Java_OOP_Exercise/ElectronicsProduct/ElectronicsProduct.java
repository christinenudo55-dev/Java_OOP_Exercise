package ElectronicsProduct;
public class ElectronicsProduct {
    protected String productID;
    protected String name;
    protected double price;

    // Constructor
    public ElectronicsProduct(String productID, String name, double price) {
        this.productID = productID;
        this.name = name;
        this.price = price;
    }

    // Method to apply discount
    public double applyDiscount(double discountPercent) {
        if (discountPercent < 0 || discountPercent > 100) {
            System.out.println("⚠️ Invalid discount percentage!");
            return price;
        }
        double discountAmount = (price * discountPercent) / 100;
        price -= discountAmount;
        return price;
    }

    // Method to calculate final price
    public double calculateFinalPrice() {
        return price;
    }

    // Display product details
    public void displayDetails() {
        System.out.println("\n📦 Product Details:");
        System.out.println("Product ID: " + productID);
        System.out.println("Name: " + name);
        System.out.println("Price: ₱" + price);
    }
}

