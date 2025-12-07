import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String LIB_PASSWORD = "libpass11";
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Library library = new Library();
        library.addInitialBooks();

        while (true) {
            System.out.println("\n-- Library Book Tracker --");
            System.out.println("1) Librarian");
            System.out.println("2) User");
            System.out.println("3) Exit");
            System.out.print("Choose role: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    librarianMenu(library);
                    break;
                case "2":
                    userMenu(library);
                    break;
                case "3": {
                    System.out.println("Thank you for using this system!");
                    return;
                }
                default:
                    System.out.println("Invalid option.");
                    break;
            }
        }
    }

    private static void librarianMenu(Library library) {
        System.out.print("Enter librarian password: ");
        String pw = scanner.nextLine().trim();
        if (!LIB_PASSWORD.equals(pw)) {
            System.out.println("Incorrect password.");
            return;
        }

        while (true) {
            System.out.println("\n-- Librarian Menu --");
            System.out.println("1) Add book");
            System.out.println("2) Remove book");
            System.out.println("3) View all books");
            System.out.println("4) Search books");
            System.out.println("5) Force return book");
            System.out.println("6) Back");
            System.out.print("Choose: ");
            String opt = scanner.nextLine().trim();
            switch (opt) {
                case "1":
                    addBookFlow(library);
                    break;
                case "2":
                    removeBookFlow(library);
                    break;
                case "3":
                    viewAllBooks(library);
                    break;
                case "4":
                    searchFlow(library);
                    break;
                case "5":
                    forceReturnFlow(library);
                    break;
                case "6":
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void userMenu(Library library) {
        while (true) {
            System.out.println("\n-- User Menu --");
            System.out.println("1) View available books");
            System.out.println("2) Search books");
            System.out.println("3) Check out book");
            System.out.println("4) Return book");
            System.out.println("5) Back");
            System.out.print("Choose: ");
            String opt = scanner.nextLine().trim();
            switch (opt) {
                case "1":
                    viewAvailableBooks(library);
                    break;
                case "2":
                    searchFlow(library);
                    break;
                case "3":
                    checkoutFlow(library);
                    break;
                case "4":
                    returnFlow(library);
                    break;
                case "5": {
                    return;
                }
                default:
                    System.out.println("Invalid option.");
                    break;
            }
        }
    }

    private static void addBookFlow(Library library) {
        System.out.print("Enter book ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Enter title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Enter author: ");
        String author = scanner.nextLine().trim();
        Book b = new Book(id, title, author);
        if (library.addBook(b)) {
            System.out.println("Book added.");
        } else {
            System.out.println("Failed to add book (ID may already exist).");
        }
    }

    private static void removeBookFlow(Library library) {
        System.out.print("Enter book ID to remove: ");
        String id = scanner.nextLine().trim();
        if (library.removeBookById(id)) {
            System.out.println("Book removed.");
        } else {
            System.out.println("No book found with that ID.");
        }
    }

    private static void viewAllBooks(Library library) {
        System.out.println("\nAll books in collection:");
        for (Book b : library.getAllBooks()) {
            System.out.println(b);
        }
    }

    private static void viewAvailableBooks(Library library) {
        System.out.println("\nAvailable books:");
        List<Book> avail = library.listAvailableBooks();
        if (avail.isEmpty()) {
            System.out.println("(no available books)");
        } else {
            for (Book b : avail)
                System.out.println(b);
        }
    }

    private static void searchFlow(Library library) {
        System.out.print("Enter title or author keyword: ");
        String q = scanner.nextLine().trim();
        List<Book> results = library.search(q);
        if (results.isEmpty()) {
            System.out.println("No matching books.");
        } else {
            System.out.println("Search results:");
            for (Book b : results)
                System.out.println(b);
        }
    }

    private static void checkoutFlow(Library library) {
        System.out.print("Enter book ID to check out: ");
        String id = scanner.nextLine().trim();
        System.out.print("Enter your name: ");
        String name = scanner.nextLine().trim();
        boolean ok = library.checkoutBook(id, name);
        if (ok)
            System.out.println("Checked out successfully.");
        else
            System.out.println("Unable to check out (not found or already checked out).");
    }

    private static void returnFlow(Library library) {
        System.out.print("Enter book ID to return: ");
        String id = scanner.nextLine().trim();
        System.out.print("Enter your name (the borrower): ");
        String name = scanner.nextLine().trim();
        boolean ok = library.returnBook(id, name, false);
        if (ok)
            System.out.println("Return successful! Thank you.");
        else
            System.out.println("Unable to return, check ID or borrower name.");
    }

    private static void forceReturnFlow(Library library) {
        // Librarian has the ability to force-return any book regardless of who borrowed it
        System.out.print("Enter book ID to force-return: ");
        String id = scanner.nextLine().trim();
        boolean ok = library.returnBook(id, null, true);
        if (ok)
            System.out.println("Book force-returned.");
        else
            System.out.println("Unable to force-return (not found or already available).");
    }
}
