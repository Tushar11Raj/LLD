import java.util.Arrays;
import java.util.List;

public class IteratorDemo {
    public static void main(String[] args) {
        List<Book> bookList = Arrays.asList(
            new Book("ABC", 1),
            new Book("DEF", 2),
            new Book("XAW", 2)
        );

        Library lib = new Library(bookList);
        Iterator i = lib.createIterator();

        while(i.hasNext()){
            Book book = (Book) i.next();
            System.out.println(book);
        }
    }
}

