import java.time.LocalDateTime;

public class Expense extends Transaction {

    public Expense(int id, double amount, String description, LocalDateTime transactionDate,
                   String paymentMethod, Category category, Account account) {
        super(id, amount, description, transactionDate, paymentMethod, category, account);
    }

    @Override
    public void register() {
        getAccount().withdraw(getAmount());
        System.out.println("Expense registered successfully.");
    }
}