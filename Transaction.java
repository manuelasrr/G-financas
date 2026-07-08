import java.time.LocalDateTime;

public abstract class Transaction {
    private int id;
    private double amount;
    private String description;
    private LocalDateTime transactionDate;
    private String paymentMethod;
    private Category category;
    private Account account;

    public Transaction(int id, double amount, String description, LocalDateTime transactionDate,
                       String paymentMethod, Category category, Account account) {
        this.id = id;
        this.amount = amount;
        this.description = description;
        this.transactionDate = transactionDate;
        this.paymentMethod = paymentMethod;
        this.category = category;
        this.account = account;
    }

    public int getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public Category getCategory() {
        return category;
    }

    public Account getAccount() {
        return account;
    }

    public abstract void register();

    public void displayTransaction() {
        System.out.println("Transaction ID: " + id);
        System.out.println("Amount: " + amount);
        System.out.println("Description: " + description);
        System.out.println("Date: " + transactionDate);
        System.out.println("Payment method: " + paymentMethod);
        System.out.println("Category: " + category.getName());
    }
}
