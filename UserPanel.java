import java.util.*;

public class UserPanel {
    public static void userMenu(Scanner scanner) {
        int option;
        do {
            System.out.println("\n--- User Panel ---");
            System.out.println("1. View Available Books");
            System.out.println("2. Back");
            System.out.print("Enter your option: ");
            option = scanner.nextInt();

            switch (option) {
                case 1 -> {
                    System.out.println("Books in Library:");
                    if (AdminPanel.books.isEmpty()) {
                        System.out.println("No books available.");
                    } else {
                        AdminPanel.books.forEach(System.out::println);
                    }
                }
                case 2 -> System.out.println("Returning to main menu...");
                default -> System.out.println("Invalid option.");
            }
        } while (option != 2);
    }
}
