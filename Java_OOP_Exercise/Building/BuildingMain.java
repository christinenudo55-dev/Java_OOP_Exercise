package Building;
public class BuildingMain {
    public static void main(String[] args) {
        // Create a Residential Building
        ResidentialBuilding residential = new ResidentialBuilding(
            "123 Maple Street", 5, 1200.0, 20, 15000.0
        );

        // Create a Commercial Building
        CommercialBuilding commercial = new CommercialBuilding(
            "456 Oak Avenue", 10, 5000.0, 4000.0, 300.0
        );

        // Display details
        residential.displayDetails();
        commercial.displayDetails();
    }
}

