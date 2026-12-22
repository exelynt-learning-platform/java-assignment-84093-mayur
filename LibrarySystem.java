
import libraryutils.Book;

// Main class to demonstrate package and import usage
public class LibrarySystem {

    public static void main(String[] args) {

        // Creating first Book object
        Book b1 = new Book("Java Programming", "James Gosling");
        b1.displayBookInfo();

        System.out.println("========================");

        // Creating second Book object
        Book b2 = new Book("Python Basics", "Eric Matthes");
        b2.displayBookInfo();

        System.out.println("========================");

        // Creating third Book object
        Book b3 = new Book("Clean Code", "Robert C. Martin");
        b3.displayBookInfo();
    }
}
