package bank.exceptions;

/**
 * Custom checked exception for handling low balance situations.
 */
public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String msg) {
        super(msg);
    }
}
