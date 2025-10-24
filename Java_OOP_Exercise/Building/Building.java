package Building;
public class Building {
    protected String address;
    protected int numberOfFloors;
    protected double totalArea; // in square meters

    // Constructor
    public Building(String address, int numberOfFloors, double totalArea) {
        this.address = address;
        this.numberOfFloors = numberOfFloors;
        this.totalArea = totalArea;
    }

    // Method to display building details
    public void displayDetails() {
        System.out.println("\n🏗️ Building Details:");
        System.out.println("Address: " + address);
        System.out.println("Number of Floors: " + numberOfFloors);
        System.out.println("Total Area: " + totalArea + " sqm");
    }

    // Method to calculate total rent (to be overridden)
    public double calculateTotalRent() {
        return 0.0;
    }
}

