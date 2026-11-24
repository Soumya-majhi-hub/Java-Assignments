
import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();


    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added successfully!");
    }


    public void borrowBook(String title) {

        for (Book book : books) {

            if (book.getTitle().equalsIgnoreCase(title)) {

                if (book.isAvailable()) {
                    book.borrow();
                    System.out.println("Book borrowed successfully!");
                } else {
                    System.out.println("Book is already borrowed!");
                }

                return;
            }
        }

        System.out.println("Book not found!");
    }


    public void returnBook(String title) {

        for (Book book : books) {

            if (book.getTitle().equalsIgnoreCase(title)) {

                if (!book.isAvailable()) {
                    book.returnBook();
                    System.out.println("Book returned successfully!");
                } else {
                    System.out.println("Book is already available!");
                }

                return;
            }
        }

        System.out.println("Book not found!");
    }


    public void displayBooks() {

        System.out.println("\nLibrary Books:");

        if (books.isEmpty()) {
            System.out.println("No books in library.");
            return;
        }

        for (Book book : books) {
            book.displayBook();
        }
    }
}
