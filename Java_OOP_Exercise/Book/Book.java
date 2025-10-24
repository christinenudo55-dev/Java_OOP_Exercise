package Book;
import java.util.ArrayList;

public class Book {
    // Attributes
    private String title;
    private String author;
    private String isbn;

    // Static list to store all books
    private static ArrayList<Book> bookCollection = new ArrayList<>();

    // Constructor
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    // Getter methods
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    // Add a book to the collection
    public static void addBook(Book book) {
        bookCollection.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    // Remove a book from the collection using ISBN
    public static void removeBook(String isbn) {
        boolean removed = false;
        for (int i = 0; i < bookCollection.size(); i++) {
            if (bookCollection.get(i).getIsbn().equals(isbn)) {
                System.out.println("Book removed: " + bookCollection.get(i).getTitle());
                bookCollection.remove(i);
                removed = true;
                break;
            }
        }

        if (!removed) {
            System.out.println("No book found with ISBN: " + isbn);
        }
    }

    // Display all books
    public static void displayBooks() {
        if (bookCollection.isEmpty()) {
            System.out.println("No books in the collection.");
        } else {
            System.out.println("\nBook Collection:");
            for (Book book : bookCollection) {
                System.out.println("Title: " + book.getTitle() + ", Author: " + book.getAuthor() + ", ISBN: " + book.getIsbn());
            }
        }
    }
}