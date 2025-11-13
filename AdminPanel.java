import java.util.*;

public class AdminPanel {
    static List<String> books = new ArrayList<>();

    public static void adminMenu(Scanner scanner) {
        int option;
        do {
            System.out.println("\n--- Admin Panel ---");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. View Books");
            System.out.println("4. Back");
            System.out.print("Enter your option: ");
            option = scanner.nextInt();
            scanner.nextLine(); 

            switch (option) {
                case 1 -> {
                    System.out.print("Enter book name to add: ");
                    String book = scanner.nextLine();
                    books.add(book);
                    System.out.println("Book added successfully.");
                }
                case 2 -> {
                    System.out.print("Enter book name to remove: ");
                    String book = scanner.nextLine();
                    if (books.remove(book)) {
                        System.out.println("Book removed.");
                    } else {
                        System.out.println("Book not found.");
                    }
                }
                case 3 -> {
                    System.out.println("Books in Library:");
                    if (books.isEmpty()) {
                        System.out.println("No books available.");
                    } else {
                        books.forEach(System.out::println);
                    }
                }
                case 4 -> System.out.println("Returning to main menu...");
                default -> System.out.println("Invalid option.");
            }
        } while (option != 4);
    }
}
