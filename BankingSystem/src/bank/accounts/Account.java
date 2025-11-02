package bank.accounts;

import java.io.Serializable;
import bank.exceptions.InsufficientFundsException;

/**
 * Represents a single bank account.
 * Demonstrates encapsulation, constructors, methods, and exception handling.
 */
public class Account implements Serializable {
    private String accNo;
    private String holder;
    private double balance;

    public Account(String accNo, String holder, double balance) {
        this.accNo = accNo;
        this.holder = holder;
        this.balance = balance;
    }

    public String getAccNo() { return accNo; }
    public String getHolder() { return holder; }
    public double getBalance() { return balance; }

    public void deposit(double amt) {
        balance += amt;
        System.out.println("Deposited ₹" + amt);
    }

    public void withdraw(double amt) throws InsufficientFundsException {
        if (amt > balance)
            throw new InsufficientFundsException("Insufficient balance!");
        balance -= amt;
        System.out.println("Withdrawn ₹" + amt);
    }

    public void show() {
        System.out.printf("\nAccount No: %s | Name: %s | Balance: ₹%.2f\n", accNo, holder, balance);
    }
}
