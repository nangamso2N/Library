
import static org.junit.Assert.*;
import org.junit.Test;
import org.example.Library;


public class LibraryTest {


    public void testAddBookAndSearch() {
        Library library = new Library("5");
        Books book = new FictionBook("Harry Potter", "J.K. Rowling", "12345", true, "Fantasy");

        library.addBook("book");

        getClass("Harry Potter", book.getTitle());
        getClass("J.K. Rowling", book.getAuthor());
    }
}

