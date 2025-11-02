package bank.persistence;

import java.io.*;
import java.util.HashMap;
import java.util.Map;
import bank.customers.Customer;

/**
 * Demonstrates File Handling and Serialization.
 * Saves and loads customer data to a file.
 */
public class DataStore {
    private static final String FILE = "bankdata.ser";
    private Map<String, Customer> customers = new HashMap<>();

    public void addCustomer(Customer c) {
        customers.put(c.getCustomerId(), c);
    }

    public Customer getCustomer(String id) {
        return customers.get(id);
    }

    public Map<String, Customer> getAllCustomers() {
        return customers;
    }

    public void save() throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE))) {
            oos.writeObject(customers);
            System.out.println("Data saved successfully!");
        }
    }

    @SuppressWarnings("unchecked")
    public void load() {
        File f = new File(FILE);
        if (!f.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            customers = (Map<String, Customer>) ois.readObject();
            System.out.println("Data loaded successfully!");
        } catch (Exception e) {
            System.out.println("No previous data found.");
        }
    }
}
