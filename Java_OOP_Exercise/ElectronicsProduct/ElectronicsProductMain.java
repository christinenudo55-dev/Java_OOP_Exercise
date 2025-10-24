package ElectronicsProduct;
public class ElectronicsProductMain {
    public static void main(String[] args) {
        // Create an ElectronicsProduct object
        ElectronicsProduct laptop = new ElectronicsProduct("EP1001", "Dell Laptop", 45000);
        laptop.displayDetails();

        // Apply discount and show updated price
        System.out.println("\nApplying 10% discount...");
        laptop.applyDiscount(10);
        System.out.println("Final Price: ₱" + laptop.calculateFinalPrice());

        // Create a WashingMachine object
        WashingMachine wm = new WashingMachine("WM2001", "Sharp Washing", 32000, 2);
        wm.displayDetails();

        // Apply discount
        System.out.println("\nApplying 15% discount...");
        wm.applyDiscount(15);
        System.out.println("Final Price: ₱" + wm.calculateFinalPrice());

        // Extend warranty
        System.out.println("\nExtending warranty...");
        wm.extendWarranty(1);
        wm.displayDetails();
    }
}
