package Inventory;
import java.util.ArrayList;

public class Inventory {
    // Attribute: collection of products
    private ArrayList<Product> products;

    // Constructor
    public Inventory() {
        products = new ArrayList<>();
    }

    // Method to add a product
    public void addProduct(Product product) {
        products.add(product);
        System.out.println(product.getName() + " has been added to inventory.");
    }

    // Method to remove a product
    public void removeProduct(String productName) {
        boolean removed = false;
        for (Product p : products) {
            if (p.getName().equalsIgnoreCase(productName)) {
                products.remove(p);
                System.out.println(productName + " has been removed from inventory.");
                removed = true;
                break;
            }
        }
        if (!removed) {
            System.out.println(productName + " not found in inventory.");
        }
    }

    // Method to check for low inventory
    public void checkLowInventory(int threshold) {
        System.out.println("\n--- Low Inventory Check (Threshold: " + threshold + ") ---");
        boolean foundLow = false;
        for (Product p : products) {
            if (p.getQuantity() <= threshold) {
                System.out.println("⚠️ " + p.getName() + " is low in stock! Quantity: " + p.getQuantity());
                foundLow = true;
            }
        }
        if (!foundLow) {
            System.out.println("All products are sufficiently stocked.");
        }
        System.out.println("--------------------------------------");
    }

    // Display all products
    public void displayInventory() {
        System.out.println("\n--- Current Inventory ---");
        if (products.isEmpty()) {
            System.out.println("Inventory is empty.");
        } else {
            for (Product p : products) {
                p.displayInfo();
            }
        }
        System.out.println("--------------------------");
    }
}
