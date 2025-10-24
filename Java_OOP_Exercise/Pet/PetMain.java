package Pet;
public class PetMain {
    public static void main(String[] args) {
        // Create Dog object
        Dog myDog = new Dog("Buddy", 5, "Rubber Ball");

        // Create Bird object
        Bird myBird = new Bird("Sky", 3, 25.4);

        // Display details
        myDog.displayDetails();
        myBird.displayDetails();
    }
}
