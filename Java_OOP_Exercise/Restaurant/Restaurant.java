package Restaurant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Restaurant {
    private Map<String, Double> menuItems; // Menu item and its price
    private List<Double> ratings;          // List of ratings

    // Constructor
    public Restaurant() {
        menuItems = new HashMap<>();
        ratings = new ArrayList<>();
    }

    // Method to add a menu item
    public void addMenuItem(String item, double price) {
        menuItems.put(item, price);
        System.out.println(item + " has been added to the menu at ₱" + price);
    }

    // Method to remove a menu item
    public void removeMenuItem(String item) {
        if (menuItems.containsKey(item)) {
            menuItems.remove(item);
            System.out.println(item + " has been removed from the menu.");
        } else {
            System.out.println(item + " is not found in the menu.");
        }
    }

    // Method to add a rating
    public void addRating(double rating) {
        if (rating >= 1 && rating <= 5) {
            ratings.add(rating);
            System.out.println("Thank you for rating us " + rating + " stars!");
        } else {
            System.out.println("Invalid rating. Please rate between 1 and 5.");
        }
    }

    // Method to calculate average rating
    public double calculateAverageRating() {
        if (ratings.isEmpty()) return 0.0;
        double total = 0;
        for (double rating : ratings) {
            total += rating;
        }
        return total / ratings.size();
    }

    // Method to display menu
    public void displayMenu() {
        System.out.println("\n🍽️ Restaurant Menu:");
        for (String item : menuItems.keySet()) {
            System.out.println("- " + item + " : ₱" + menuItems.get(item));
        }
    }
}

