import java.util.Scanner;

public class UniversityInventorySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = -1;

        do {
            System.out.println("\n=== University Inventory Management System ===");
            System.out.println("1. Add new equipment");
            System.out.println("2. Register a new staff member");
            System.out.println("3. Assign equipment to staff");
            System.out.println("4. Return equipment");
            System.out.println("5. Search inventory (by name)");
            System.out.println("6. Generate reports");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            // Input validation
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine(); // Consume newline
            } else {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine(); // Consume invalid input
                continue; // Back to menu
            }

            switch (choice) {
                case 1:
                    System.out.println("Add equipment selected");
                    break;
                case 2:
                    System.out.println("Register staff selected");
                    break;
                case 3:
                    System.out.println("Assign equipment selected");
                    break;
                case 4:
                    System.out.println("Return equipment selected");
                    break;
                case 5:
                    System.out.println("Search inventory selected");
                    break;
                case 6:
                    System.out.println("Generate reports selected");
                    break;
                case 0:
                    System.out.println("Exiting system...");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }

        } while (choice != 0);

        sc.close();
    }
}
