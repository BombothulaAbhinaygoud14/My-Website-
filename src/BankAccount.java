import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BankAccount {
    private final long accountNumber;
    private final String holderName;
    private final String accountType;
    private double balance;
    private final List<Transaction> transactions = new ArrayList<>();

    public BankAccount(long accountNumber, String holderName, String accountType, double openingBalance) {
        if (accountNumber <= 0 || holderName == null || holderName.isBlank()
                || accountType == null || accountType.isBlank() || openingBalance < 0) {
            throw new IllegalArgumentException("Invalid account details.");
        }
        this.accountNumber = accountNumber;
        this.holderName = holderName.trim();
        this.accountType = accountType.trim();
        this.balance = openingBalance;
        if (openingBalance > 0) {
            transactions.add(new Transaction("OPENING DEPOSIT", openingBalance,
                    "Account opened", balance));
        }
    }

    public long getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public String getAccountType() { return accountType; }
    public double getBalance() { return balance; }
    public List<Transaction> getTransactions() { return Collections.unmodifiableList(transactions); }

    public boolean deposit(double amount, String note) {
        if (!Double.isFinite(amount) || amount <= 0) return false;
        balance += amount;
        transactions.add(new Transaction("DEPOSIT", amount, note, balance));
        return true;
    }

    public boolean withdraw(double amount, String note) {
        if (!Double.isFinite(amount) || amount <= 0 || amount > balance) return false;
        balance -= amount;
        transactions.add(new Transaction("WITHDRAWAL", amount, note, balance));
        return true;
    }

    void recordTransfer(String type, double amount, String note) {
        transactions.add(new Transaction(type, amount, note, balance));
    }

    @Override
    public String toString() {
        return String.format("%-12d %-22s %-12s Rs. %.2f",
                accountNumber, holderName, accountType, balance);
    }
}
