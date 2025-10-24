package Inventory;
public class InventoryMain {
    public static void main(String[] args) {
        // Create inventory object
        Inventory inventory = new Inventory();

        // Add products
        Product p1 = new Product("Fries", 5);
        Product p2 = new Product("Burger", 2);
        Product p3 = new Product("Sundae", 10);
        Product p4 = new Product("CokeFloat", 1);

        inventory.addProduct(p1);
        inventory.addProduct(p2);
        inventory.addProduct(p3);
        inventory.addProduct(p4);

        // Display all products
        inventory.displayInventory();

        // Check for low inventory (threshold = 3)
        inventory.checkLowInventory(3);

        // Remove a product
        inventory.removeProduct("CokeFloat");

        // Display updated inventory
        inventory.displayInventory();
    }
}
