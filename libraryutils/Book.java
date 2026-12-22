package libraryutils;


// Book class represents a book with its title and author.
public class Book {

    // Private instance variables
    private String title;
    private String author;

    // Constructor to initialize book details
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    // Method to display book information
    public void displayBookInfo() {
        System.out.println("Book Title : " + title);
        System.out.println("Author : " + author);
    }
}
