package Movie;
public class MovieMain {
    public static void main(String[] args) {
        // Create a Movie object
        Movie movie = new Movie("Inception", "Christopher Nolan");

        // Add actors
        movie.addActor("Leonardo DiCaprio");
        movie.addActor("Joseph Gordon-Levitt");
        movie.addActor("Elliot Page");

        // Add reviews
        movie.addReview("Amazing story and visuals!");
        movie.addReview("Mind-bending and thought-provoking!");
        movie.addReview("A masterpiece by Nolan.");

        // Display movie information
        movie.displayInfo();

        // Display all reviews
        System.out.println("\n⭐ Reviews:");
        for (String review : movie.getReviews()) {
            System.out.println("- " + review);
        }
    }
}
