package Pet;
public class Dog extends Pet {
    private String favoriteToy;

    // Constructor
    public Dog(String name, int age, String favoriteToy) {
        super(name, "Dog", age);
        this.favoriteToy = favoriteToy;
    }

    // Override display method
    @Override
    public void displayDetails() {
        System.out.println("\n🐶 Dog Details:");
        System.out.println("Name: " + name);
        System.out.println("Species: " + species);
        System.out.println("Age: " + age + " years");
        System.out.println("Favorite Toy: " + favoriteToy);
        System.out.println("Human Age Equivalent: " + calculateHumanAge() + " years");
    }

    // Override human age calculation (dogs age faster)
    @Override
    public double calculateHumanAge() {
        if (age <= 2) {
            return age * 10.5; // first 2 years count as 10.5 human years each
        } else {
            return 21 + (age - 2) * 4; // every additional year adds 4 human years
        }
    }
}
