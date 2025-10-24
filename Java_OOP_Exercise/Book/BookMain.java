package Book;
public class BookMain {
    public static void main(String[] args) {
        // Create some book objects
        Book book1 = new Book("I love Since 1982", "Harper Lee", "678-66573592767");
        Book book2 = new Book("The Run Away Bride", "George Orwell", "102-9867543213");
        Book book3 = new Book("The Great Gatsby", "F. Scott Fitzgerald", "673-01234567");

        // Add books to the collection
        Book.addBook(book1);
        Book.addBook(book2);
        Book.addBook(book3);

        // Display all books
        Book.displayBooks();

        // Remove one book by ISBN
        System.out.println("\nThis Book is Remove:");
        Book.removeBook("102-9867543213");

        // Display updated collection
        Book.displayBooks();
    }
}
