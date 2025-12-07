public class Book {

    // Defining attributes
    private final String id;
    private final String title;
    private final String author;
    private String borrowedBy;

    public Book(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.borrowedBy = null;
    }

    // Defining getters and other methods
    
    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getBorrowedBy() {
        return borrowedBy;
    }

    public boolean isAvailable() {
        return borrowedBy == null;
    }

    public boolean checkout(String user) {
        if (!isAvailable() || user == null || user.isBlank()) return false;
        borrowedBy = user.trim();
        return true;
    }

    public boolean returnBook() {
        if (isAvailable()) return false;
        borrowedBy = null;
        return true;
    }

    @Override
    public String toString() {
        if (isAvailable()) {
            return String.format("[%s] \"%s\" by %s (Available)", id, title, author);
        } else {
            return String.format("[%s] \"%s\" by %s (Checked out by %s)", id, title, author, borrowedBy);
        }
    }
}
