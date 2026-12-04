package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Account {

    private final String accountNumber;
    private final String branch;
    private final Customer owner;
    private double balance;
    private final List<Transaction> transactions = new ArrayList<>();

    protected Account(String accountNumber, String branch, Customer owner) {
        if (owner == null) { 
            throw new IllegalArgumentException("An account must be held by a customer");
        }
        this.accountNumber = accountNumber;
        this.branch = branch;
        this.owner = owner;
        owner.addAccount(this); 
    }

    public String getAccountNumber() { return accountNumber; }
    public String getBranch()        { return branch; }
    public Customer getOwner()       { return owner; }
    public double getBalance()       { return balance; }
    public List<Transaction> getTransactions() { return Collections.unmodifiableList(transactions); }

    public void clearHistory() {
        transactions.clear();
    }

    public void deposit(double amount) {
        deposit(amount, "Deposit");
    }

    public void deposit(double amount, String description) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be more than zero");
        }
        balance += amount;
        transactions.add(new Transaction("DEPOSIT", amount, balance, description));
    }

    protected boolean debit(double amount, String description) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        transactions.add(new Transaction("WITHDRAWAL", amount, balance, description));
        return true;
    }

    public void restoreState(double balance, List<Transaction> history) {
        this.balance = balance;
        this.transactions.clear();
        this.transactions.addAll(history);
    }

    public abstract String getAccountType();

    public void printHistory() {
        System.out.println("History for " + accountNumber + ":");
        for (Transaction t : transactions) {
            System.out.println("  " + t);
        }
    }

    @Override  
    public String toString() {
        return String.format("%-10s [%s] branch=%s balance=BWP%.2f",
                getAccountType(), accountNumber, branch, balance);
    }
}
