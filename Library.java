import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Library {
    // Using a LinkedHashMap to maintain insertion order
    private final Map<String, Book> books = new LinkedHashMap<>();

    public boolean addBook(Book book) {
        if (book == null || book.getId() == null) return false;
        if (books.containsKey(book.getId())) return false;
        books.put(book.getId(), book);
        return true;
    }

    public boolean removeBookById(String id) {
        if (id == null) return false;
        return books.remove(id) != null;
    }

    public List<Book> listAvailableBooks() {
        List<Book> result = new ArrayList<>();
        for (Book b : books.values()) {
            if (b.isAvailable()) result.add(b);
        }
        return result;
    }

    public List<Book> search(String keyword) {
        List<Book> result = new ArrayList<>();
        if (keyword == null) return result;
        String k = keyword.trim().toLowerCase();
        for (Book b : books.values()) {
            if (b.getTitle().toLowerCase().contains(k) || b.getAuthor().toLowerCase().contains(k)) {
                result.add(b);
            }
        }
        return result;
    }

    public boolean checkoutBook(String id, String user) {
        Book b = books.get(id);
        if (b == null) return false;
        return b.checkout(user);
    }

    public boolean returnBook(String id, String user, boolean byLibrarian) {
        Book b = books.get(id);
        if (b == null) return false;
        if (b.isAvailable()) return false;
        if (byLibrarian) {
            b.returnBook();
            return true;
        }
        // allow only the same user to return
        String borrower = b.getBorrowedBy();
        if (borrower != null && borrower.equals(user)) {
            b.returnBook();
            return true;
        }
        return false;
    }

    public Book getBook(String id) {
        return books.get(id);
    }

    public Collection<Book> getAllBooks() {
        return books.values();
    }

    public void addInitialBooks() {
        addBook(new Book("B001", "The Hobbit", "J.R.R. Tolkien"));
        addBook(new Book("B002", "1984", "George Orwell"));
        addBook(new Book("B003", "To Kill a Mockingbird", "Harper Lee"));
        addBook(new Book("B004", "Fahrenheit 451", "Ray Bradbury"));
    }
}
