package Library;
import java.util.ArrayList;

public class Library {
    // Attribute: collection of books
    private ArrayList<String> books;

    // Constructor
    public Library() {
        books = new ArrayList<>();
    }

    // Method to add a book
    public void addBook(String bookTitle) {
        books.add(bookTitle);
        System.out.println("\"" + bookTitle + "\" has been added to the library.");
    }

    // Method to remove a book
    public void removeBook(String bookTitle) {
        if (books.remove(bookTitle)) {
            System.out.println("\"" + bookTitle + "\" has been removed from the library.");
        } else {
            System.out.println("\"" + bookTitle + "\" was not found in the library.");
        }
    }

    // Method to display all books
    public void displayBooks() {
        System.out.println("\n--- Library Collection ---");
        if (books.isEmpty()) {
            System.out.println("The library is currently empty.");
        } else {
            for (String book : books) {
                System.out.println("- " + book);
            }
        }
        System.out.println("---------------------------");
    }
}
