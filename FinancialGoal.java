import java.time.LocalDate;

public class FinancialGoal {
    private int id;
    private String name;
    private double targetValue;
    private double currentValue;
    private LocalDate startDate;
    private LocalDate endDate;
    private GoalStatus status;
    private Client client;

    public FinancialGoal(int id, String name, double targetValue, double currentValue,
                         LocalDate startDate, LocalDate endDate, GoalStatus status, Client client) {
        this.id = id;
        this.name = name;
        this.targetValue = targetValue;
        this.currentValue = currentValue;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
        this.client = client;
    }

    public void addAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }

        this.currentValue += amount;

        if (this.currentValue >= this.targetValue) {
            this.status = GoalStatus.COMPLETED;
        }
    }

    public double calculateProgress() {
        if (targetValue == 0) {
            return 0;
        }
        return (currentValue / targetValue) * 100.0;
    }

    public void displayGoal() {
        System.out.println("Goal: " + name);
        System.out.println("Target value: " + targetValue);
        System.out.println("Current value: " + currentValue);
        System.out.println("Progress: " + calculateProgress() + "%");
        System.out.println("Status: " + status.getLabel());
    }
}