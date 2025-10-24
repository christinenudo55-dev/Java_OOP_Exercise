package Dog;
public class DogMain {
    public static void main(String[] args) {
        // Create two Dog objects using the constructor
        Dog dog1 = new Dog("Molly", "Corgy");
        Dog dog2 = new Dog("Browny", "Aspin");

        // Modify attributes using setter methods
        dog1.setName("Molly");
        dog1.setBreed("Corgy");

        dog2.setName("Cookies");
        dog2.setBreed("Husky");

        // Print the updated values
        System.out.println("Dog 1: Name: " + dog1.getName() + ", Breed: " + dog1.getBreed());
        System.out.println("Dog 2: Name: " + dog2.getName() + ", Breed: " + dog2.getBreed());
    }
}
    

