public class BankAccount {
    private final String accountNumber;
    private double balance;

public BankAccount(String accountNumber, double initialBalance){
    if(initialBalance < 0){
        throw new IllegalArgumentException("Initial balance can`t be negative");
    }
    this.accountNumber = accountNumber;
    this.balance = initialBalance;
}
public double getBalance(){
    return balance;
}
public void deposit(double amount) {
    if (amount < 0) {
        throw new IllegalArgumentException("Deposit can`t be negative");}
        balance += amount;
    }

public void withdraw(double amount) {
    if (amount < 0) {
        throw new IllegalArgumentException("Withdraw amount can`t be negative");
    }
    if (amount > balance) {
        throw new IllegalArgumentException("Not enough money");
    }
balance -=amount;
}
}

