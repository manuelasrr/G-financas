public class MonthlyBudget {
    private int id;
    private String month;
    private double spendingLimit;
    private double currentSpending;
    private Client client;
    private Category category;

    public MonthlyBudget(int id, String month, double spendingLimit, double currentSpending,
                         Client client, Category category) {
        this.id = id;
        this.month = month;
        this.spendingLimit = spendingLimit;
        this.currentSpending = currentSpending;
        this.client = client;
        this.category = category;
    }

    public void addExpense(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
        this.currentSpending += amount;
    }

    public double calculateRemainingBudget() {
        return spendingLimit - currentSpending;
    }

    public void displayBudget() {
        System.out.println("Month: " + month);
        System.out.println("Category: " + category.getName());
        System.out.println("Limit: " + spendingLimit);
        System.out.println("Current spending: " + currentSpending);
        System.out.println("Remaining: " + calculateRemainingBudget());
    }
}