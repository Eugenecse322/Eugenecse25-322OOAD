package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Customer {
    private int customerId;  
    private final String firstName;
    private final String surname;
    private String address;
    private String pin;  
    private final List<Account> accounts = new ArrayList<>();

    public Customer(String firstName, String surname, String address) {
        this.firstName = firstName;
        this.surname = surname;
        this.address = address;
    }

    void addAccount(Account account) { accounts.add(account); }

    public boolean removeAccount(Account account) { return accounts.remove(account); }

    public List<Account> getAccounts() { return Collections.unmodifiableList(accounts); }
    public int getCustomerId()        { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }
    public String getFirstName()       { return firstName; }
    public String getSurname()         { return surname; }
    public String getFullName()        { return firstName + " " + surname; }
    public String getAddress()         { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getPin()               { return pin; }

    public void setPin(String pin)       { this.pin = pin == null ? null : PinHasher.hash(pin); }

    public void setStoredPin(String hash)       { this.pin = hash; }

    @Override
    public String toString() { return getFullName() + " (" + address + ")"; }
}
