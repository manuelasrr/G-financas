import java.time.LocalDateTime;

public class SavingsAccount extends Account {
    private double monthlyInterestRate;

    public SavingsAccount(int id, String accountNumber, double currentBalance, LocalDateTime openingDate,
                          String agency, Client client, Bank bank, double monthlyInterestRate) {
        super(id, accountNumber, currentBalance, openingDate, agency, client, bank);
        this.monthlyInterestRate = monthlyInterestRate;
    }

    public void applyInterest() {
        double interest = getCurrentBalance() * monthlyInterestRate;
        setCurrentBalance(getCurrentBalance() + interest);
        System.out.println("Interest applied: " + interest);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be greater than zero.");
        }

        if (amount <= getCurrentBalance()) {
            setCurrentBalance(getCurrentBalance() - amount);
            System.out.println("Withdrawal successful from savings account: " + amount);
        } else {
            System.out.println("Insufficient balance.");
        }
    }
}