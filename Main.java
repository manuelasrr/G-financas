import java.time.LocalDate;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank(1, "Fintech Bank", "123");

        Client client = new Client(
                1,
                "John Vitor",
                new Cpf("123.456.789-00"),
                new Email("john@email.com"),
                new Phone("(11) 99999-9999"),
                LocalDateTime.now(),
                ClientStatus.ACTIVE,
                "hashed_password"
        );

        CheckingAccount checkingAccount = new CheckingAccount(
                1,
                "12345-6",
                1000.0,
                LocalDateTime.now(),
                "0001",
                client,
                bank,
                500.0
        );

        Category salaryCategory = new Category(1, "Salary", "Income", client);
        Category foodCategory = new Category(2, "Food", "Expense", client);

        Income income = new Income(
                1,
                2500.0,
                "Monthly salary",
                LocalDateTime.now(),
                "PIX",
                salaryCategory,
                checkingAccount
        );

        Expense expense = new Expense(
                2,
                120.0,
                "Supermarket purchase",
                LocalDateTime.now(),
                "Card",
                foodCategory,
                checkingAccount
        );

        FinancialGoal goal = new FinancialGoal(
                1,
                "Trip",
                5000.0,
                1000.0,
                LocalDate.now(),
                LocalDate.now().plusMonths(6),
                GoalStatus.IN_PROGRESS,
                client
        );

        MonthlyBudget budget = new MonthlyBudget(
                1,
                "March",
                800.0,
                200.0,
                client,
                foodCategory
        );

        System.out.println("=== CLIENT ===");
        client.displayClient();

        System.out.println("\n=== ACCOUNT ===");
        checkingAccount.displayAccount();

        System.out.println("\n=== INCOME ===");
        income.register();
        checkingAccount.displayAccount();

        System.out.println("\n=== EXPENSE ===");
        expense.register();
        checkingAccount.displayAccount();

        System.out.println("\n=== FINANCIAL GOAL ===");
        goal.addAmount(1500.0);
        goal.displayGoal();

        System.out.println("\n=== MONTHLY BUDGET ===");
        budget.addExpense(150.0);
        budget.displayBudget();
    }
}