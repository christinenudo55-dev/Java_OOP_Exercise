package Building;
public class CommercialBuilding extends Building {
    private double officeSpace; // in square meters
    private double rentPerSqm;  // rent per square meter

    // Constructor
    public CommercialBuilding(String address, int numberOfFloors, double totalArea, double officeSpace, double rentPerSqm) {
        super(address, numberOfFloors, totalArea);
        this.officeSpace = officeSpace;
        this.rentPerSqm = rentPerSqm;
    }

    // Override rent calculation
    @Override
    public double calculateTotalRent() {
        return officeSpace * rentPerSqm;
    }

    // Display commercial building details
    @Override
    public void displayDetails() {
        System.out.println("\n🏢 Commercial Building Details:");
        System.out.println("Address: " + address);
        System.out.println("Number of Floors: " + numberOfFloors);
        System.out.println("Total Area: " + totalArea + " sqm");
        System.out.println("Office Space: " + officeSpace + " sqm");
        System.out.println("Rent per sqm: ₱" + rentPerSqm);
        System.out.println("Total Rent: ₱" + calculateTotalRent());
    }
}
