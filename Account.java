import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Account {
    private String accountNumber;
    private String holderName;
    private int pin;
    private double balance;

    // Plain array to store up to 100 transactions
    private String[] transactions;
    private int transactionCount;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    public Account(String accountNumber, String holderName, int pin, double initialBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.pin = pin;
        this.balance = initialBalance;
        this.transactions = new String[100];
        this.transactionCount = 0;
        addTransaction("Account opened | Balance: Rs. " + initialBalance);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public boolean verifyPin(int enteredPin) {
        return this.pin == enteredPin;
    }

    public boolean changePin(int oldPin, int newPin) {
        if (this.pin != oldPin) {
            return false;
        }
        if (newPin < 1000 || newPin > 9999) {
            System.out.println("PIN must be a 4-digit number.");
            return false;
        }
        this.pin = newPin;
        addTransaction("PIN changed successfully");
        return true;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return false;
        }
        balance += amount;
        addTransaction("Deposited: +Rs. " + amount + " | Balance: Rs. " + balance);
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return false;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance! Available: Rs. " + balance);
            return false;
        }
        balance -= amount;
        addTransaction("Withdrawn: -Rs. " + amount + " | Balance: Rs. " + balance);
        return true;
    }

    public void addTransaction(String description) {
        if (transactionCount < transactions.length) {
            String timestamp = LocalDateTime.now().format(FORMATTER);
            transactions[transactionCount] = "[" + timestamp + "] " + description;
            transactionCount++;
        }
    }

    public void printMiniStatement() {
        System.out.println("\n===== MINI STATEMENT (" + holderName + ") =====");
        int start = Math.max(0, transactionCount - 5); // Show last 5 transactions
        for (int i = start; i < transactionCount; i++) {
            System.out.println(transactions[i]);
        }
        System.out.println("Current Balance: Rs. " + balance);
        System.out.println("==========================================");
    }
}