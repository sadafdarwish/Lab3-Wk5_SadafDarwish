public abstract class AbstractAccount_SD {
    private final String firstName;
    private final String lastName;
    private final long accountNo;

    protected AbstractAccount_SD(String firstName, String lastName, long accountNo) {
        if (firstName == null || firstName.isBlank())
            throw new IllegalArgumentException("First name cannot be empty.");
        if (lastName == null || lastName.isBlank())
            throw new IllegalArgumentException("Last name cannot be empty.");
        if (accountNo <= 0)
            throw new IllegalArgumentException("Account number must be positive.");
        this.firstName = firstName.trim();
        this.lastName  = lastName.trim();
        this.accountNo = accountNo;
    }

    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName; }
    public long getAccountNo()   { return accountNo; }

    @Override
    public String toString() {
        return String.format("%s %s (Acct #%d)", firstName, lastName, accountNo);
    }
}
