package model;

public class SavingsAccount extends Account implements InterestBearing {
    private static final double MONTHLY_RATE = 0.0005;  

    public SavingsAccount(String accountNumber, String branch, Customer owner) {
        super(accountNumber, branch, owner);
    }

    @Override public double getMonthlyRate() { return MONTHLY_RATE; }

    @Override public void payInterest() {
        double interest = Math.round(getBalance() * MONTHLY_RATE * 100) / 100.0; 
        if (interest > 0) deposit(interest, "Monthly interest");
    }

    @Override public String getAccountType() { return "Savings"; }
    
}
