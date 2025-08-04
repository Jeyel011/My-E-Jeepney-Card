package ejeep.card;

import java.util.Scanner;

public class jeep {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ask user name, to register it
        System.out.print("Enter your name to register your QC E-Jeepney Card: ");
        String name = scanner.nextLine();

        // Putting together card number, and user name
        EJeepneyCard myCard = new EJeepneyCard("QCJEEP123", name);

        System.out.println("\n=== Welcome to QC E-Jeepney Card System ===");
        System.out.println("Card Number: " + myCard.getCardNumber());
        System.out.println("Cardholder: " + myCard.getCardHolderName());

        boolean exit = false;

        // options
        while (!exit) {
            System.out.println("\nMenu:");
            System.out.println("1. Load Money");
            System.out.println("2. Tap for Ride");
            System.out.println("3. Check Balance");
            System.out.println("4. View Card Details");
            System.out.println("5. Exit");
            System.out.print("Choose an option (1-5): ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to load: Php ");
                    double amount = scanner.nextDouble();
                    myCard.loadMoney(amount);
                    break;

                case 2:
                    System.out.print("Enter fare amount: Php ");
                    double fare = scanner.nextDouble();
                    myCard.tap(fare);
                    break;

                case 3:
                    System.out.println("Current balance: Php " + myCard.checkBalance());
                    break;

                case 4:
                    System.out.println(myCard); // uses toString()
                    break;

                case 5:
                    System.out.println("Exiting program. Thank you for using QC E-Jeepney Card!");
                    exit = true;
                    break;

                default:
                    System.out.println("Invalid choice. Please choose between 1 and 5.");
            }
        }

        scanner.close();
    }
}
