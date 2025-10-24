package Pet;
public class Bird extends Pet {
    private double wingspan; // in centimeters

    // Constructor
    public Bird(String name, int age, double wingspan) {
        super(name, "Bird", age);
        this.wingspan = wingspan;
    }

    // Override display method
    @Override
    public void displayDetails() {
        System.out.println("\n🕊️ Bird Details:");
        System.out.println("Name: " + name);
        System.out.println("Species: " + species);
        System.out.println("Age: " + age + " years");
        System.out.println("Wingspan: " + wingspan + " cm");
        System.out.println("Human Age Equivalent: " + calculateHumanAge() + " years");
    }

    // Override human age calculation for birds
    @Override
    public double calculateHumanAge() {
        return age * 5; // general approximation for birds
    }
}
