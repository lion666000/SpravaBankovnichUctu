import java.lang.invoke.LambdaMetafactory;

public class BankAccount {
    private String owner;
    private int accountNumber;
    private double balance;


    public BankAccount(String owner, double balance) throws IllegalArgumentException {
        setOwner(owner);
        setBalance(balance);
    }

    public void setOwner(String owner) throws IllegalArgumentException {
        if (owner == null || owner.isEmpty()) {
            throw new IllegalArgumentException("Owner nemůže být prázdný");
        }
        else {
            this.owner = owner;
        }
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBalance(double balance) throws IllegalArgumentException {
        if (balance < 0) {
            throw new IllegalArgumentException("Nemůže dlužit");
        }
        else {
            this.balance = balance;
        }
    }

    public String getOwner() {
        return owner;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) throws IllegalArgumentException {
        if (amount > 0){
            balance += amount;
        }
        else {
            throw new IllegalArgumentException("Částka nesmí být záporná");
        }
    }

    public void withdraw(double amount) throws IllegalArgumentException, InsufficientFundsExeption {
        if (amount > 0 && balance >= amount){
            balance -= amount;
        } else if (balance < amount) {
            throw new InsufficientFundsExeption("Nedostatek peněz na účtu");
        } else {
            throw new IllegalArgumentException("Částka nesmí být záporná");
        }
    }

    public void balance(){
        System.out.println("Zůstatek na účtu:" + balance);
    }
}
