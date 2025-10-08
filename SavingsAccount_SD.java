public class SavingsAccount_SD extends BankAccount_SD {
    public SavingsAccount_SD(String firstName, String lastName, long accountNo, double openingBalance) {
        super(firstName, lastName, accountNo, openingBalance);
    }

    // Override: block if resulting balance < $50
    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        double projected = getBalance() - amount;
        if (projected < 50.0) {
            System.out.printf(
                "Withdrawal blocked: savings must keep at least $50. Current: $%.2f, Requested: $%.2f, Projected: $%.2f%n",
                getBalance(), amount, projected
            );
            return;
        }
        super.withdraw(amount);
    }
}
