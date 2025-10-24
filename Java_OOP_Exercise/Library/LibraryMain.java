package Library;
public class LibraryMain {
    public static void main(String[] args) {
        // Create a Library object
        Library library = new Library();

        // Add books to the library
        library.addBook("I love Since 1982");
        library.addBook("The Run Away Bride");
        library.addBook("The Great Gatsby");

        // Display all books
        library.displayBooks();

        // Remove a book
        library.removeBook("The Great Gatsby");

        // Display updated collection
        library.displayBooks();
    }
}

