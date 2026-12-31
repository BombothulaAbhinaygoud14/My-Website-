import java.util.List;
import java.util.Scanner;

public class Main {
    private static final BankService bank = new BankService();

    public static void main(String[] args) {
        loadSampleAccounts();
        try (Scanner sc = new Scanner(System.in)) {
            int choice;
            do {
                System.out.println("\\n===== BANKING MANAGEMENT SYSTEM =====");
                System.out.println("1. Create Account");
                System.out.println("2. Display All Accounts");
                System.out.println("3. Search Account");
                System.out.println("4. Deposit Money");
                System.out.println("5. Withdraw Money");
                System.out.println("6. Transfer Money");
                System.out.println("7. View Transaction History");
                System.out.println("0. Exit");
                choice = readInt(sc, "Enter your choice: ");
                switch (choice) {
                    case 1 -> createAccount(sc);
                    case 2 -> displayAccounts();
                    case 3 -> searchAccount(sc);
                    case 4 -> deposit(sc);
                    case 5 -> withdraw(sc);
                    case 6 -> transfer(sc);
                    case 7 -> history(sc);
                    case 0 -> System.out.println("Thank you for using the demo banking system.");
                    default -> System.out.println("Invalid choice. Please try again.");
                }
            } while (choice != 0);
        }
    }

    private static void loadSampleAccounts() {
        bank.createAccount(1001001L, "Abhinay", "Savings", 5000);
        bank.createAccount(1001002L, "Jahnavi", "Current", 8500);
        bank.createAccount(1001003L, "Sai Mahitha", "Savings", 12000);
    }

    private static void createAccount(Scanner sc) {
        long number = readLong(sc, "Enter new account number: ");
        System.out.print("Enter account holder name: ");
        String name = sc.nextLine().trim();
        System.out.print("Enter account type (Savings/Current): ");
        String type = sc.nextLine().trim();
        double opening = readDouble(sc, "Enter opening balance: ");
        if (bank.createAccount(number, name, type, opening))
            System.out.println("Account created successfully.");
        else System.out.println("Account creation failed. Check details or duplicate account number.");
    }

    private static void displayAccounts() {
        List<BankAccount> accounts = bank.getAllAccounts();
        System.out.println("\\n---------------- ACCOUNT LIST ----------------");
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }
        System.out.printf("%-12s %-22s %-12s %s%n", "Account No.", "Holder Name", "Type", "Balance");
        for (BankAccount account : accounts) System.out.println(account);
    }

    private static void searchAccount(Scanner sc) {
        BankAccount account = bank.findAccount(readLong(sc, "Enter account number: "));
        if (account == null) System.out.println("Account not found.");
        else {
            System.out.println("\\nAccount details:");
            System.out.println(account);
        }
    }

    private static void deposit(Scanner sc) {
        long number = readLong(sc, "Enter account number: ");
        double amount = readDouble(sc, "Enter deposit amount: ");
        System.out.println(bank.deposit(number, amount) ? "Deposit successful." : "Deposit failed. Check account and amount.");
    }

    private static void withdraw(Scanner sc) {
        long number = readLong(sc, "Enter account number: ");
        double amount = readDouble(sc, "Enter withdrawal amount: ");
        System.out.println(bank.withdraw(number, amount) ? "Withdrawal successful." : "Withdrawal failed. Check balance, account and amount.");
    }

    private static void transfer(Scanner sc) {
        long from = readLong(sc, "Enter sender account number: ");
        long to = readLong(sc, "Enter receiver account number: ");
        double amount = readDouble(sc, "Enter transfer amount: ");
        System.out.println(bank.transfer(from, to, amount) ? "Transfer successful." : "Transfer failed. Check accounts, balance and amount.");
    }

    private static void history(Scanner sc) {
        BankAccount account = bank.findAccount(readLong(sc, "Enter account number: "));
        if (account == null) {
            System.out.println("Account not found.");
            return;
        }
        System.out.println("\\n---------------- TRANSACTION HISTORY ----------------");
        if (account.getTransactions().isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        System.out.printf("%-20s %-15s %-25s %-15s %s%n",
                "Type", "Amount", "Note", "Balance After", "Date/Time");
        for (Transaction transaction : account.getTransactions()) transaction.display();
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                int value = sc.nextInt();
                sc.nextLine();
                return value;
            }
            System.out.println("Please enter a valid whole number.");
            sc.nextLine();
        }
    }

    private static long readLong(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextLong()) {
                long value = sc.nextLong();
                sc.nextLine();
                return value;
            }
            System.out.println("Please enter a valid account number.");
            sc.nextLine();
        }
    }

    private static double readDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextDouble()) {
                double value = sc.nextDouble();
                sc.nextLine();
                if (Double.isFinite(value)) return value;
            } else sc.nextLine();
            System.out.println("Please enter a valid amount.");
        }
    }
}
