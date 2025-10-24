package Inventory;
public class Product {
    // Attributes
    private String name;
    private int quantity;

    // Constructor
    public Product(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    // Getter and Setter methods
    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Display product info
    public void displayInfo() {
        System.out.println("Product: " + name + " | Quantity: " + quantity);
    }
}

