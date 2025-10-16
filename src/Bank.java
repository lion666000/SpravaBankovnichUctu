import java.util.ArrayList;

public class Bank {
    private ArrayList<BankAccount> accounts = new ArrayList<>();


    public void add(BankAccount account) throws IllegalArgumentException {
        if (account == null) {
            throw new IllegalArgumentException("Účet je prázdný");
        }
        else if (accounts.contains(account)) {
            throw new IllegalArgumentException("Účet už existuje v bance");
        }
        else {
            accounts.add(account);
        }
    }

    public void transfer(BankAccount source, BankAccount destination, double amount) throws IllegalArgumentException, InsufficientFundsExeption {
        if (source == null || destination == null) {
            throw new IllegalArgumentException("Zdroj nebo cíl je prázdný");
        }
        else if (amount < 0) {
            throw new IllegalArgumentException("Množství nesmí být záporné");
        } else if (accounts.contains(source) && accounts.contains(destination)) {
            source.withdraw(amount);
            destination.deposit(amount);
        }
        else {
            throw new IllegalArgumentException("Zdroj nebo cíl není v bance");
        }
    }
}
