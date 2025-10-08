public class BankAccount_SD extends AbstractAccount_SD {
    private double balance;

    public BankAccount_SD(String firstName, String lastName, long accountNo, double openingBalance) {
        super(firstName, lastName, accountNo);
        if (openingBalance < 0) throw new IllegalArgumentException("Opening balance cannot be negative.");
        this.balance = openingBalance;
    }

    // Regular deposit
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        System.out.printf("Deposited $%.2f. New balance: $%.2f%n", amount, balance);
    }

    // Overloaded deposit with interest/bonus (e.g., 5.0 = +5%)
    public void deposit(double amount, double interestRatePercent) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        double credited = amount * (1.0 + (interestRatePercent / 100.0));
        balance += credited;
        System.out.printf(
            "Deposited $%.2f with %.2f%% bonus → credited $%.2f. New balance: $%.2f%n",
            amount, interestRatePercent, credited, balance
        );
    }

    // OPTIONAL static deposit helper
    public static void deposit(BankAccount_SD acct, double amount) {
        if (acct == null) {
            System.out.println("Account is null.");
            return;
        }
        acct.deposit(amount);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient funds.");
            return;
        }
        balance -= amount;
        System.out.printf("Withdrew $%.2f. New balance: $%.2f%n", amount, balance);
    }

    public double getBalance() { return balance; }
}
