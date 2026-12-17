public class ATMService {
    private Account[] accounts;

    public ATMService() {
        // Plain array holding 2 pre-loaded accounts
        accounts = new Account[2];
        accounts[0] = new Account("1001", "Rahul Sharma", 1234, 10000.0);
        accounts[1] = new Account("1002", "Priya Verma", 5678, 5000.0);
    }

    // Searches the array for a matching account number
    private Account findAccount(String accountNumber) {
        for (int i = 0; i < accounts.length; i++) {
            if (accounts[i] != null && accounts[i].getAccountNumber().equals(accountNumber)) {
                return accounts[i];
            }
        }
        return null;
    }

    public Account authenticate(String accountNumber, int pin) {
        Account account = findAccount(accountNumber);
        if (account != null && account.verifyPin(pin)) {
            return account;
        }
        return null;
    }

    public boolean transferFunds(Account sender, String receiverAccNo, double amount) {
        if (sender.getAccountNumber().equals(receiverAccNo)) {
            System.out.println("Cannot transfer money to the same account.");
            return false;
        }

        Account receiver = findAccount(receiverAccNo);
        if (receiver == null) {
            System.out.println("Receiver account not found.");
            return false;
        }

        if (amount <= 0) {
            System.out.println("Transfer amount must be greater than zero.");
            return false;
        }

        if (amount > sender.getBalance()) {
            System.out.println("Insufficient balance for transfer.");
            return false;
        }

        // Perform the transfer
        sender.withdraw(amount);
        receiver.deposit(amount);
        sender.addTransaction("Transferred Rs. " + amount + " to Acc #" + receiverAccNo);
        receiver.addTransaction("Received Rs. " + amount + " from Acc #" + sender.getAccountNumber());
        return true;
    }
}