package Vehicle;
public class VehicleMain {
    public static void main(String[] args) {
        // Create a Car object
        Car car = new Car("Toyota", "Vios", 2023, 450.0);
        car.displayDetails();

        // Create a Truck object
        Truck truck = new Truck("Isuzu", "D-Max", 2022, 1200.0);
        truck.displayDetails();
    }
}

