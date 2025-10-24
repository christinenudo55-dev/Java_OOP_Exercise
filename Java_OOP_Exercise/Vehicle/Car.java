package Vehicle;
public class Car extends Vehicle {
    private double trunkSize; // in liters

    // Constructor
    public Car(String make, String model, int year, double trunkSize) {
        super(make, model, year);
        this.trunkSize = trunkSize;
    }

    // Override displayDetails() method
    @Override
    public void displayDetails() {
        System.out.println("\n🚗 Car Details:");
        System.out.println("Make: " + make);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Trunk Size: " + trunkSize + " liters");
    }
}
