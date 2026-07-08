import java.time.LocalDateTime;

public class CheckingAccount extends Account {
    private double overdraftLimit;

    public CheckingAccount(int id, String accountNumber, double currentBalance, LocalDateTime openingDate,
                           String agency, Client client, Bank bank, double overdraftLimit) {
        super(id, accountNumber, currentBalance, openingDate, agency, client, bank);
        this.overdraftLimit = overdraftLimit;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be greater than zero.");
        }

        if (amount <= getCurrentBalance() + overdraftLimit) {
            setCurrentBalance(getCurrentBalance() - amount);
            System.out.println("Withdrawal successful from checking account: " + amount);
        } else {
            System.out.println("Insufficient balance and overdraft limit.");
        }
    }
}