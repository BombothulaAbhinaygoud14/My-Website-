import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BankService {
    private final Map<Long, BankAccount> accounts = new HashMap<>();

    public boolean createAccount(long number, String name, String type, double openingBalance) {
        if (accounts.containsKey(number)) return false;
        try {
            accounts.put(number, new BankAccount(number, name, type, openingBalance));
            return true;
        } catch (IllegalArgumentException ex) {
            return false;
        }
    }

    public BankAccount findAccount(long number) {
        return accounts.get(number);
    }

    public List<BankAccount> getAllAccounts() {
        List<BankAccount> result = new ArrayList<>(accounts.values());
        result.sort((a, b) -> Long.compare(a.getAccountNumber(), b.getAccountNumber()));
        return Collections.unmodifiableList(result);
    }

    public boolean deposit(long number, double amount) {
        BankAccount account = findAccount(number);
        return account != null && account.deposit(amount, "Cash deposit");
    }

    public boolean withdraw(long number, double amount) {
        BankAccount account = findAccount(number);
        return account != null && account.withdraw(amount, "Cash withdrawal");
    }

    public boolean transfer(long fromNumber, long toNumber, double amount) {
        BankAccount from = findAccount(fromNumber);
        BankAccount to = findAccount(toNumber);
        if (from == null || to == null || fromNumber == toNumber
                || !Double.isFinite(amount) || amount <= 0 || from.getBalance() < amount) {
            return false;
        }
        // Validate both accounts before changing either balance.
        if (!from.withdraw(amount, "Transfer to " + toNumber)) return false;
        if (!to.deposit(amount, "Transfer from " + fromNumber)) {
            from.deposit(amount, "Transfer reversal");
            return false;
        }
        return true;
    }
}
