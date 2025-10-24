package Vehicle;
public class Truck extends Vehicle {
    private double payloadCapacity; // in kilograms

    // Constructor
    public Truck(String make, String model, int year, double payloadCapacity) {
        super(make, model, year);
        this.payloadCapacity = payloadCapacity;
    }

    // Override displayDetails() method
    @Override
    public void displayDetails() {
        System.out.println("\n🚚 Truck Details:");
        System.out.println("Make: " + make);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Payload Capacity: " + payloadCapacity + " kg");
    }
}

