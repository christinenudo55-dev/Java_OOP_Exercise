package Pet;
public class Pet {
    protected String name;
    protected String species;
    protected int age;

    // Constructor
    public Pet(String name, String species, int age) {
        this.name = name;
        this.species = species;
        this.age = age;
    }

    // Method to display pet details
    public void displayDetails() {
        System.out.println("\n🐾 Pet Details:");
        System.out.println("Name: " + name);
        System.out.println("Species: " + species);
        System.out.println("Age: " + age + " years");
    }

    // Method to calculate age in human years (default)
    public double calculateHumanAge() {
        return age * 7; // General assumption for pets
    }
}

