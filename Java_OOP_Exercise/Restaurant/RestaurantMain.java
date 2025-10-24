package Restaurant;
public class RestaurantMain {
    public static void main(String[] args) {
        // Create a Restaurant object
        Restaurant restaurant = new Restaurant();

        // Add menu items
        restaurant.addMenuItem("Adobo", 120.00);
        restaurant.addMenuItem("Sinigang", 150.00);
        restaurant.addMenuItem("Kare-Kare", 180.00);

        // Display the menu
        restaurant.displayMenu();

        // Add some ratings
        restaurant.addRating(5);
        restaurant.addRating(4);
        restaurant.addRating(3.5);

        // Remove a menu item
        restaurant.removeMenuItem("Sinigang");

        // Display updated menu
        restaurant.displayMenu();

        // Calculate and display average rating
        double averageRating = restaurant.calculateAverageRating();
        System.out.printf("\n⭐ Average Rating: %.2f stars%n", averageRating);
    }
}
