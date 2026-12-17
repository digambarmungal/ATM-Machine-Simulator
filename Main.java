import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static final int MAX_ATTEMPTS = 3;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ATMService atm = new ATMService();

        System.out.println("===================================");
        System.out.println("    WELCOME TO INTERMEDIATE ATM    ");
        System.out.println("===================================");

        Account currentUser = login(sc, atm);
        if (currentUser == null) {
            System.out.println("Too many failed attempts. Card temporarily blocked.");
            sc.close();
            return;
        }

        System.out.println("\nLogin successful! Welcome, " + currentUser.getHolderName() + ".");
        showMenu(sc, atm, currentUser);
        sc.close();
    }

    private static Account login(Scanner sc, ATMService atm) {
        int attempts = 0;
        while (attempts < MAX_ATTEMPTS) {
            System.out.print("\nEnter Account Number: ");
            String accNo = sc.next();
            System.out.print("Enter 4-digit PIN: ");
            int pin = readInt(sc);

            Account user = atm.authenticate(accNo, pin);
            if (user != null) {
                return user;
            }

            attempts++;
            System.out.println("Invalid credentials. Attempts left: " + (MAX_ATTEMPTS - attempts));
        }
        return null;
    }

    private static void showMenu(Scanner sc, ATMService atm, Account user) {
        int choice = 0;
        while (choice != 7) {
            System.out.println("\n--------- ATM MENU ---------");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transfer Funds");
            System.out.println("5. Mini Statement (Last 5)");
            System.out.println("6. Change PIN");
            System.out.println("7. Exit");
            System.out.print("Choose an option (1-7): ");

            choice = readInt(sc);

            switch (choice) {
                case 1:
                    System.out.println("Current Balance: Rs. " + user.getBalance());
                    break;

                case 2:
                    System.out.print("Enter deposit amount: Rs. ");
                    double depAmount = readDouble(sc);
                    if (user.deposit(depAmount)) {
                        System.out.println("Deposited successfully! New Balance: Rs. " + user.getBalance());
                    }
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: Rs. ");
                    double withAmount = readDouble(sc);
                    if (user.withdraw(withAmount)) {
                        System.out.println("Please collect your cash. New Balance: Rs. " + user.getBalance());
                    }
                    break;

                case 4:
                    System.out.print("Enter Receiver Account Number: ");
                    String receiverAcc = sc.next();
                    System.out.print("Enter transfer amount: Rs. ");
                    double transferAmt = readDouble(sc);
                    if (atm.transferFunds(user, receiverAcc, transferAmt)) {
                        System.out.println("Transfer successful! New Balance: Rs. " + user.getBalance());
                    }
                    break;

                case 5:
                    user.printMiniStatement();
                    break;

                case 6:
                    System.out.print("Enter current PIN: ");
                    int oldPin = readInt(sc);
                    System.out.print("Enter new 4-digit PIN: ");
                    int newPin = readInt(sc);
                    if (user.changePin(oldPin, newPin)) {
                        System.out.println("PIN updated successfully!");
                    } else {
                        System.out.println("PIN change failed. Check your current PIN.");
                    }
                    break;

                case 7:
                    System.out.println("Thank you for banking with us. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number from 1 to 7.");
            }
        }
    }

    // Safely reads an integer without crashing if the user types text
    private static int readInt(Scanner sc) {
        while (true) {
            try {
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.print("Invalid input. Please enter a valid whole number: ");
                sc.next(); // Clear the bad input
            }
        }
    }

    // Safely reads a decimal number without crashing if the user types text
    private static double readDouble(Scanner sc) {
        while (true) {
            try {
                return sc.nextDouble();
            } catch (InputMismatchException e) {
                System.out.print("Invalid input. Please enter a valid amount: ");
                sc.next(); // Clear the bad input
            }
        }
    }
}