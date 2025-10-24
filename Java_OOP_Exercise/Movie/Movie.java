package Movie;
import java.util.ArrayList;
import java.util.List;

public class Movie {
    private String title;
    private String director;
    private List<String> actors;
    private List<String> reviews;

    // Constructor
    public Movie(String title, String director) {
        this.title = title;
        this.director = director;
        this.actors = new ArrayList<>();
        this.reviews = new ArrayList<>();
    }

    // Method to add an actor
    public void addActor(String actor) {
        actors.add(actor);
    }

    // Method to add a review
    public void addReview(String review) {
        reviews.add(review);
    }

    // Method to get all reviews
    public List<String> getReviews() {
        return reviews;
    }

    // Display movie details
    public void displayInfo() {
        System.out.println("🎥 Movie Title: " + title);
        System.out.println("🎬 Director: " + director);
        System.out.println("👥 Actors: " + (actors.isEmpty() ? "No actors added yet" : String.join(", ", actors)));
    }
}

