package bank.app;

import java.util.*;
import bank.accounts.Account;
import bank.customers.Customer;
import bank.exceptions.InsufficientFundsException;
import bank.persistence.DataStore;
import bank.util.Utils;

/**
 * Smart Bank Application
 * Demonstrates Object Oriented Programming, Packages, Exceptions, and File I/O
 */
public class SmartBankApp {
    static Scanner sc = new Scanner(System.in);
    static DataStore db = new DataStore();

    public static void main(String[] args) {
        db.load(); // load saved data if available

        while (true) {
            System.out.println("\n=== SMART BANK SYSTEM ===");
            System.out.println("1. Create Customer");
            System.out.println("2. Open Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Show Customer Details");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine(); // clear input buffer

            switch (ch) {
                case 1 -> createCustomer();
                case 2 -> openAccount();
                case 3 -> deposit();
                case 4 -> withdraw();
                case 5 -> showDetails();
                case 6 -> { saveAndExit(); return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    static void createCustomer() {
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        String id = Utils.generateCustomerId();
        Customer c = new Customer(id, name);
        db.addCustomer(c);
        System.out.println("✅ Customer created with ID: " + id);
    }

    static void openAccount() {
        System.out.print("Enter Customer ID: ");
        String id = sc.nextLine();
        Customer c = db.getCustomer(id);
        if (c == null) {
            System.out.println("❌ Customer not found!");
            return;
        }

        String accNo = Utils.generateAccountId();
        System.out.print("Initial deposit: ");
        double bal = sc.nextDouble();
        sc.nextLine();

        c.addAccount(new Account(accNo, c.getName(), bal));
        System.out.println("✅ Account created with No: " + accNo);
    }

    static void deposit() {
        System.out.print("Enter Customer ID: ");
        String id = sc.nextLine();
        Customer c = db.getCustomer(id);
        if (c == null) {
            System.out.println("❌ Customer not found!");
            return;
        }

        System.out.print("Enter Account No: ");
        String accNo = sc.nextLine();
        for (Account a : c.getAccounts()) {
            if (a.getAccNo().equals(accNo)) {
                System.out.print("Enter amount: ");
                double amt = sc.nextDouble();
                sc.nextLine();
                a.deposit(amt);
                return;
            }
        }
        System.out.println("❌ Account not found!");
    }

    static void withdraw() {
        System.out.print("Enter Customer ID: ");
        String id = sc.nextLine();
        Customer c = db.getCustomer(id);
        if (c == null) {
            System.out.println("❌ Customer not found!");
            return;
        }

        System.out.print("Enter Account No: ");
        String accNo = sc.nextLine();
        for (Account a : c.getAccounts()) {
            if (a.getAccNo().equals(accNo)) {
                System.out.print("Enter amount: ");
                double amt = sc.nextDouble();
                sc.nextLine();
                try {
                    a.withdraw(amt);
                } catch (InsufficientFundsException e) {
                    System.out.println("⚠️ " + e.getMessage());
                }
                return;
            }
        }
        System.out.println("❌ Account not found!");
    }

    static void showDetails() {
        System.out.print("Enter Customer ID: ");
        String id = sc.nextLine();
        Customer c = db.getCustomer(id);
        if (c != null)
            c.showCustomer();
        else
            System.out.println("❌ Customer not found!");
    }

    static void saveAndExit() {
        try {
            db.save();
            System.out.println("💾 Data saved. Goodbye!");
        } catch (Exception e) {
            System.out.println("Error saving data!");
        }
    }
}
+