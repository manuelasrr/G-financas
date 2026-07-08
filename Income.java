import java.time.LocalDateTime;

public class Income extends Transaction {

    public Income(int id, double amount, String description, LocalDateTime transactionDate,
                  String paymentMethod, Category category, Account account) {
        super(id, amount, description, transactionDate, paymentMethod, category, account);
    }

    @Override
    public void register() {
        getAccount().deposit(getAmount());
        System.out.println("Income registered successfully.");
    }
}