import java.util.ArrayList;

public class Library {
    ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added.");
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }
        for (Book b : books) {
            b.display();
        }
    }

    public void removeBook(int id) {
        boolean removed = books.removeIf(b -> b.id == id);
        if (removed) System.out.println("Book removed.");
        else System.out.println(" Book not found.");
    }

    public void searchBook(String keyword) {
        boolean found = false;
        for (Book b : books) {
            if (b.title.toLowerCase().contains(keyword.toLowerCase()) ||
                b.author.toLowerCase().contains(keyword.toLowerCase())) {
                b.display();
                found = true;
            }
        }
        if (!found) System.out.println(" No matching book found.");
    }

    public void borrowBook(int id) {
        for (Book b : books) {
            if (b.id == id && b.isAvailable) {
                b.isAvailable = false;
                System.out.println(" Book borrowed: " + b.title);
                return;
            }
        }
        System.out.println(" Book not available or not found.");
    }

    public void returnBook(int id) {
        for (Book b : books) {
            if (b.id == id && !b.isAvailable) {
                b.isAvailable = true;
                System.out.println("Book returned: " + b.title);
                return;
            }
        }
        System.out.println(" Book not found or already returned.");
    }
}
