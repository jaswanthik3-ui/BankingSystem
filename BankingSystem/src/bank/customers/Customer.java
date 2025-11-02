package bank.customers;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import bank.accounts.Account;

/**
 * Demonstrates composition — a Customer can have multiple Accounts.
 */
public class Customer implements Serializable {
    private String customerId;
    private String name;
    private List<Account> accounts = new ArrayList<>();

    public Customer(String id, String name) {
        this.customerId = id;
        this.name = name;
    }

    public String getCustomerId() { return customerId; }
    public String getName() { return name; }

    public void addAccount(Account acc) {
        accounts.add(acc);
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void showCustomer() {
        System.out.println("\nCustomer ID: " + customerId + " | Name: " + name);
        for (Account a : accounts)
            a.show();
    }
}
