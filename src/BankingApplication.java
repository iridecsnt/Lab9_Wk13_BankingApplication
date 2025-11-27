import java.util.HashSet;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankingApplication {

    // ======= Transaction class =======
    static class Transaction {
        private String type;        // "CREDIT" or "DEBIT"
        private double amount;
        private double balanceAfter;

        public Transaction(String type, double amount, double balanceAfter) {
            this.type = type;
            this.amount = amount;
            this.balanceAfter = balanceAfter;
        }

        public String getType() {
            return type;
        }

        public double getAmount() {
            return amount;
        }

        public double getBalanceAfter() {
            return balanceAfter;
        }

        @Override
        public String toString() {
            return "Transaction{" +
                    "type='" + type + '\'' +
                    ", amount=" + amount +
                    ", balanceAfter=" + balanceAfter +
                    '}';
        }
    }

    // ======= BankAccount class =======
    static class BankAccount {
        private String accountNumber;
        private String ownerName;
        private double balance;
        private List<Transaction> transactions;

        public BankAccount(String accountNumber, String ownerName) {
            this.accountNumber = accountNumber;
            this.ownerName = ownerName;
            this.balance = 0.0;
            this.transactions = new ArrayList<>();
        }

        public String getAccountNumber() {
            return accountNumber;
        }

        public String getOwnerName() {
            return ownerName;
        }

        public double getBalance() {
            return balance;
        }

        public List<Transaction> getTransactions() {
            return transactions;
        }

        public void deposit(double amount) {
            if (amount <= 0) {
                System.out.println("Deposit amount must be positive.");
                return;
            }
            balance += amount;
            transactions.add(new Transaction("CREDIT", amount, balance));
            System.out.println("Deposited " + amount + ". New balance: " + balance);
        }

        public void withdraw(double amount) {
            if (amount <= 0) {
                System.out.println("Withdrawal amount must be positive.");
                return;
            }
            if (amount > balance) {
                System.out.println("Insufficient balance. Transaction cancelled.");
                return;
            }
            balance -= amount;
            transactions.add(new Transaction("DEBIT", amount, balance));
            System.out.println("Withdrew " + amount + ". New balance: " + balance);
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            BankAccount that = (BankAccount) obj;
            return accountNumber != null && accountNumber.equals(that.accountNumber);
        }

        @Override
        public int hashCode() {
            return accountNumber == null ? 0 : accountNumber.hashCode();
        }

        @Override
        public String toString() {
            return "BankAccount{" +
                    "accountNumber='" + accountNumber + '\'' +
                    ", ownerName='" + ownerName + '\'' +
                    ", balance=" + balance +
                    '}';
        }
    }

    // ======= MAIN METHOD =======
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Welcome to Your Banking App ===");
        System.out.print("Enter Account Number: ");
        String accountNumber = scanner.nextLine();

        System.out.print("Enter Account Holder Name: ");
        String ownerName = scanner.nextLine();

        BankAccount mainAccount = new BankAccount(accountNumber, ownerName);

        // HashSet for account information
        HashSet<BankAccount> accounts = new HashSet<>();

        // Add main account to HashSet
        accounts.add(mainAccount);

        // Try to add a duplicate account to demonstrate HashSet behaviour
        BankAccount duplicateAccount = new BankAccount(accountNumber, ownerName);
        boolean duplicateAdded = accounts.add(duplicateAccount);

        System.out.println("\nTrying to add a duplicate account with same account number...");
        if (duplicateAdded) {
            System.out.println("Duplicate account ADDED (this means hashCode might be wrong).");
        } else {
            System.out.println("Duplicate account NOT added. HashSet prevented duplicate.");
        }
        System.out.println("Number of unique accounts in HashSet: " + accounts.size());

        // Iterate using Iterator 
        System.out.println("\nIterating over accounts using Iterator:");
        Iterator<BankAccount> accountIterator = accounts.iterator();
        while (accountIterator.hasNext()) {
            BankAccount acc = accountIterator.next();
            System.out.println(acc);
        }

        System.out.println("5 CREDIT and 3 DEBIT transactions.");
        System.out.println("Current balance: " + mainAccount.getBalance());

        // 5 credit transactions
        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter amount to CREDIT #" + i + ": ");
            double amount = readDouble(scanner);
            mainAccount.deposit(amount);
        }

        // 3 debit transactions
        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter amount to DEBIT #" + i + ": ");
            double amount = readDouble(scanner);
            mainAccount.withdraw(amount);
        }

        // Show all transactions with Iterator
        System.out.println("\n=== Transaction History for Account " + mainAccount.getAccountNumber() + " ===");
        Iterator<Transaction> transactionIterator = mainAccount.getTransactions().iterator();
        while (transactionIterator.hasNext()) {
            System.out.println(transactionIterator.next());
        }

        // Show number of transactions (requirement)
        System.out.println("\nTotal number of transactions: " + mainAccount.getTransactions().size());

        // Show final balance (requirement)
        System.out.println("Final balance: " + mainAccount.getBalance());

        System.out.println("\n=== Thank you for using the Bank ===");
        scanner.close();
    }

    // Helper to safely read double values
    private static double readDouble(Scanner scanner) {
        while (true) {
            try {
                String input = scanner.nextLine();
                return Double.parseDouble(input);
            } catch (NumberFormatException ex) {
                System.out.print("Invalid number. Please enter again: ");
            }
        }
    }
}
