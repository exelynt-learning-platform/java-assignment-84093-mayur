
 // Importing Book class from libraryutils package
import libraryutils.Book;

public class LibrarySystem {

    public static void main(String[] args) {

        // Creating first Book object
        Book b1 = new Book();
        b1.title = "Java Programming";
        b1.author = "James Gosling";

        b1.displayBookInfo();

        System.out.println("========================");

        // Creating second Book object
        Book b2 = new Book();
        b2.title = "Python Basics";
        b2.author = "Eric Matthes";

        b2.displayBookInfo();

        System.out.println("========================");

        // Creating third Book object
        Book b3 = new Book();
        b3.title = "Clean Code";
        b3.author = "Robert C. Martin";

        b3.displayBookInfo();
    }
}
