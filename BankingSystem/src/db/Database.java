package db;

import model.*;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public class Database {

    public static void init() throws SQLException {
        DatabaseConnection.get();
    }

    public static void saveCustomer(Customer customer) throws SQLException {
        int customerId = CustomerDAO.save(customer);
        for (Account account : customer.getAccounts()) {
            AccountDAO.save(account, customerId);
            TransactionDAO.saveAll(account);
        }
    }

    public static void deleteAccount(Account account) throws SQLException {
        AccountDAO.delete(account);
    }

    public static List<Customer> loadCustomers() throws SQLException {
        List<Customer> customers = CustomerDAO.findAll();
        List<Account> accounts = AccountDAO.findAll(customers);
        Map<String, List<Transaction>> histories = TransactionDAO.findAll();
        for (Account account : accounts) {
            account.restoreState(account.getBalance(),
                    histories.getOrDefault(account.getAccountNumber(), List.of()));
        }
        return customers;
    }

    public static void close() throws SQLException {
        DatabaseConnection.close();
    }
}
