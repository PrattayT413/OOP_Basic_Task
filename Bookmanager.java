import java.util.ArrayList;

class Book {
    // Attributes
    private String title;
    private String author;
    private String isbn;

    // Constructor
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    // Display book info
    public void displayInfo() {
        System.out.println("Title: " + title + ", Author: " + author + ", ISBN: " + isbn);
    }
}

class Library {
    // Collection of books
    private ArrayList<Book> books = new ArrayList<>();

    // Add a book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    // Remove a book by ISBN
    public void removeBook(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                books.remove(book);
                System.out.println("Book removed: " + book.getTitle());
                return;
            }
        }
        System.out.println("Book with ISBN " + isbn + " not found.");
    }

    // Display all books
    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
        } else {
            System.out.println("\nBooks in Library:");
            for (Book book : books) {
                book.displayInfo();
            }
        }
    }
}

public class Bookmanager {
    public static void main(String[] args) {
        Library library = new Library();

        // Create some books
        Book book1 = new Book("Java Programming", "James Gosling", "12345");
        Book book2 = new Book("Python Basics", "Guido van Rossum", "67890");
        Book book3 = new Book("C++ Fundamentals", "Bjarne Stroustrup", "11223");

        // Add books
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        // Display books
        library.displayBooks();

        // Remove a book
        library.removeBook("67890");

        // Display again
        library.displayBooks();
    }
}
