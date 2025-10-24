package Building;
public class ResidentialBuilding extends Building {
    private int numberOfApartments;
    private double rentPerApartment; // monthly rent per apartment

    // Constructor
    public ResidentialBuilding(String address, int numberOfFloors, double totalArea, int numberOfApartments, double rentPerApartment) {
        super(address, numberOfFloors, totalArea);
        this.numberOfApartments = numberOfApartments;
        this.rentPerApartment = rentPerApartment;
    }

    // Override rent calculation
    @Override
    public double calculateTotalRent() {
        return numberOfApartments * rentPerApartment;
    }

    // Display residential building details
    @Override
    public void displayDetails() {
        System.out.println("\n🏠 Residential Building Details:");
        System.out.println("Address: " + address);
        System.out.println("Number of Floors: " + numberOfFloors);
        System.out.println("Total Area: " + totalArea + " sqm");
        System.out.println("Number of Apartments: " + numberOfApartments);
        System.out.println("Rent per Apartment: ₱" + rentPerApartment);
        System.out.println("Total Rent: ₱" + calculateTotalRent());
    }
}
