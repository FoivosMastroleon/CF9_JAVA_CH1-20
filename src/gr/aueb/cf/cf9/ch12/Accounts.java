package gr.aueb.cf.cf9.ch12;

public class Accounts {
    private long id;
    private String iban;
    private String firstname;
    private String lastname;
    private String ssn;
    private double balance;

    public Accounts() {

    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getSsn() {
        return ssn;
    }

    public void setSsn(String ssn) {
        this.ssn = ssn;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    /**
     * Deposits an amount of money in the account
     *
     * @param amount Amount of money
     * @throws Exception if the amount is negative
     */

    public void deposit(double amount) throws Exception {
        try {
            if (amount < 0) throw new Exception("The amount should be positive");
            balance += amount;


        } catch (Exception e) {
            System.err.println("Negative amount= " + amount + "is not allowed." + "\n" + e.getMessage());
            throw e;


        }
    }

    /**
     * Withdraws a certain amount of money
     *
     * @param amount amount for withdrawal
     * @param ssn
     * @throws Exception
     */

    public void withdraw(double amount, String ssn) throws Exception {
        try {
            if (amount < 0) throw new Exception("Negative amount");
            if (amount > balance) throw new Exception("Insufficient balance");
            if (!isSsnValid(ssn)) throw new Exception("The SSN does not match.");
            balance -= amount;

        } catch (Exception e) {
            System.err.println("Withdrawal failed: " + e.getMessage() + " ");
            throw e;
        }

    }

    /**
     * Returns the current balance
     *
     * @return current balance
     */

    public double getAccountBalance() {
        return getBalance();

    }

    /**
     * Returns the state of the acount as
     * a string
     *
     * @return
     */


    public String accountToString() {
        return "Account Id:" + id + "IBAN: " + iban + "Firstname: " +
                firstname + "Lastname" + lastname + "SSN: " + ssn + "Balance: " + balance;

    }

    private boolean isSsnValid(String ssn) {
        return this.ssn.equals(ssn);
        }
    }

