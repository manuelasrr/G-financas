import java.time.LocalDateTime;

public abstract class Account {
    private int id;
    private String accountNumber;
    private double currentBalance;
    private LocalDateTime openingDate;
    private String agency;
    private Client client;
    private Bank bank;

    public Account(int id, String accountNumber, double currentBalance, LocalDateTime openingDate,
                   String agency, Client client, Bank bank) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.currentBalance = currentBalance;
        this.openingDate = openingDate;
        this.agency = agency;
        this.client = client;
        this.bank = bank;
    }

    public int getId() {
        return id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getCurrentBalance() {
        return currentBalance;
    }

    protected void setCurrentBalance(double currentBalance) {
        this.currentBalance = currentBalance;
    }

    public LocalDateTime getOpeningDate() {
        return openingDate;
    }

    public String getAgency() {
        return agency;
    }

    public Client getClient() {
        return client;
    }

    public Bank getBank() {
        return bank;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }

        currentBalance += amount;
        System.out.println("Deposit successful: " + amount);
    }

    public abstract void withdraw(double amount);

    public void displayAccount() {
        System.out.println("Account number: " + accountNumber);
        System.out.println("Agency: " + agency);
        System.out.println("Balance: " + currentBalance);
        System.out.println("Client: " + client.getName());
        System.out.println("Bank: " + bank.getName());
    }
}
