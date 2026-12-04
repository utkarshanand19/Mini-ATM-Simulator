import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        ATM atm = new ATM("1234567890", "1234", 5000.00);

        System.out.println("================================");
        System.out.println("       MINI ATM SIMULATOR");
        System.out.println("================================");

        if (!atm.login(scanner)) {
            System.out.println("Too many incorrect attempts. Exiting...");
            return;
        }

        int choice;
        do {
            System.out.println("\n----------- ATM MENU -----------");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Mini Statement");
            System.out.println("5. Change ATM PIN");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    atm.checkBalance();
                    break;
                case 2:
                    System.out.print("Enter deposit amount: Rs. ");
                    atm.deposit(readDouble());
                    break;
                case 3:
                    System.out.print("Enter withdrawal amount: Rs. ");
                    atm.withdraw(readDouble());
                    break;
                case 4:
                    atm.showMiniStatement();
                    break;
                case 5:
                    System.out.print("Enter current PIN: ");
                    String currentPin = scanner.nextLine();
                    System.out.print("Enter new 4-digit PIN: ");
                    String newPin = scanner.nextLine();
                    atm.changePin(currentPin, newPin);
                    break;
                case 6:
                    System.out.println("Thank you for using Mini ATM Simulator!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 6);

        scanner.close();
    }

    private static int readInt() {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static double readDouble() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Please enter a valid amount: Rs. ");
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }
}

class ATM {
    private final String accountNumber;
    private String pin;
    private double balance;
    private final ArrayList<String> transactions = new ArrayList<>();

    public ATM(String accountNumber, String pin, double openingBalance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = openingBalance;
        transactions.add("Account opened with balance Rs. " + String.format("%.2f", openingBalance));
    }

    public boolean login(Scanner scanner) {
        System.out.print("Enter account number: ");
        String enteredAccount = scanner.nextLine();

        if (!accountNumber.equals(enteredAccount)) {
            System.out.println("Account not found.");
            return false;
        }

        for (int attempt = 1; attempt <= 3; attempt++) {
            System.out.print("Enter ATM PIN: ");
            String enteredPin = scanner.nextLine();

            if (pin.equals(enteredPin)) {
                System.out.println("\nLogin successful. Welcome!");
                return true;
            }

            System.out.println("Incorrect PIN. Attempts left: " + (3 - attempt));
        }
        return false;
    }

    public void checkBalance() {
        System.out.printf("Available balance: Rs. %.2f%n", balance);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return;
        }

        balance += amount;
        transactions.add("Deposited: Rs. " + String.format("%.2f", amount));
        System.out.printf("Deposit successful. New balance: Rs. %.2f%n", balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance -= amount;
            transactions.add("Withdrawn: Rs. " + String.format("%.2f", amount));
            System.out.printf("Please collect your cash. Remaining balance: Rs. %.2f%n", balance);
        }
    }

    public void showMiniStatement() {
        System.out.println("\n--------- MINI STATEMENT ---------");
        for (String transaction : transactions) {
            System.out.println(transaction);
        }
        System.out.printf("Current balance: Rs. %.2f%n", balance);
        System.out.println("----------------------------------");
    }

    public void changePin(String currentPin, String newPin) {
        if (!pin.equals(currentPin)) {
            System.out.println("Current PIN is incorrect.");
        } else if (!newPin.matches("\\d{4}")) {
            System.out.println("New PIN must contain exactly 4 digits.");
        } else {
            pin = newPin;
            System.out.println("ATM PIN changed successfully.");
        }
    }
}
