import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private final String type;
    private final double amount;
    private final String note;
    private final double balanceAfter;
    private final LocalDateTime dateTime = LocalDateTime.now();

    public Transaction(String type, double amount, String note, double balanceAfter) {
        this.type = type;
        this.amount = amount;
        this.note = note == null ? "" : note;
        this.balanceAfter = balanceAfter;
    }

    public void display() {
        System.out.printf("%-20s Rs. %-10.2f %-25s Rs. %-10.2f %s%n",
                type, amount, note, balanceAfter,
                dateTime.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm")));
    }
}
