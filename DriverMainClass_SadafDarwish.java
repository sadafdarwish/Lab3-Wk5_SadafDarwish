import java.util.Scanner;

public class DriverMainClass_SadafDarwish {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Create 3 Accounts (dynamic inputs) ===");

        // Account 1: BankAccount with fixed $1500 opening balance (per Run 1)
        System.out.println("\nAccount 1 (BankAccount, $1500 opening):");
        System.out.print("First Name: ");  String f1 = sc.nextLine();
        System.out.print("Last Name: ");   String l1 = sc.nextLine();
        System.out.print("Account Number (digits only): "); long a1 = readLong(sc);
        BankAccount_SD acct1 = new BankAccount_SD(f1, l1, a1, 1500.00);
        System.out.printf("Created: %s | Opening: $%.2f%n", acct1, acct1.getBalance());

        // Account 2: SavingsAccount (user opening balance)
        System.out.println("\nAccount 2 (SavingsAccount):");
        System.out.print("First Name: ");  String f2 = sc.nextLine();
        System.out.print("Last Name: ");   String l2 = sc.nextLine();
        System.out.print("Account Number (digits only): "); long a2 = readLong(sc);
        System.out.print("Opening Balance: $"); double b2 = readDouble(sc);
        SavingsAccount_SD acct2 = new SavingsAccount_SD(f2, l2, a2, b2);
        System.out.printf("Created: %s | Opening: $%.2f%n", acct2, acct2.getBalance());

        // Account 3: BankAccount (user opening balance)
        System.out.println("\nAccount 3 (BankAccount):");
        System.out.print("First Name: ");  String f3 = sc.nextLine();
        System.out.print("Last Name: ");   String l3 = sc.nextLine();
        System.out.print("Account Number (digits only): "); long a3 = readLong(sc);
        System.out.print("Opening Balance: $"); double b3 = readDouble(sc);
        BankAccount_SD acct3 = new BankAccount_SD(f3, l3, a3, b3);
        System.out.printf("Created: %s | Opening: $%.2f%n", acct3, acct3.getBalance());

        // === Run 1 ===
        System.out.println("\n=== Run 1 ===");
        System.out.println("Deposit $1000 into Account 1:");
        acct1.deposit(1000.00);
        System.out.printf("New balance after deposit: $%.2f%n", acct1.getBalance());

        System.out.println("Demo overloaded deposit with 5% bonus on $200:");
        acct1.deposit(200.00, 5.0);
        System.out.printf("Balance after bonus deposit: $%.2f%n", acct1.getBalance());

        // === Run 2 ===
        System.out.println("\n=== Run 2 ===");
        System.out.println("Withdraw $600 from Account 1:");
        acct1.withdraw(600.00);
        System.out.printf("New balance after withdrawal: $%.2f%n", acct1.getBalance());

        // === Run 3 ===
        System.out.println("\n=== Run 3 ===");
        System.out.println("Attempt to withdraw $2500 from Account 1:");
        acct1.withdraw(2500.00);
        System.out.printf("Balance after large-withdraw attempt: $%.2f%n", acct1.getBalance());

        // Savings override demo (min $50)
        System.out.println("\n=== SavingsAccount Override Demo (keep >= $50) ===");
        System.out.printf("Savings start: $%.2f%n", acct2.getBalance());
        System.out.println("Try to withdraw down to $49 → should be blocked:");
        acct2.withdraw(acct2.getBalance() - 49.00);
        System.out.printf("Savings after attempt: $%.2f%n", acct2.getBalance());

        // Optional static deposit
        System.out.println("\n=== Static deposit helper (optional) ===");
        BankAccount_SD.deposit(acct3, 123.45);
        System.out.printf("Account 3 after static deposit: $%.2f%n", acct3.getBalance());

        sc.close();
    }

    private static long readLong(Scanner sc) {
        while (true) {
            try { return Long.parseLong(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.print("Enter a valid whole number: "); }
        }
    }

    private static double readDouble(Scanner sc) {
        while (true) {
            try { return Double.parseDouble(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.print("Enter a valid number (e.g., 1000 or 1000.50): "); }
        }
    }
}
