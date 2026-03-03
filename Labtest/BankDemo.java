import java.util.*;
interface Account {
    void deposit(double amount);
    void withdraw(double amount);
    void calculateInterest();
    void viewBalance();
}
class SavingsAccount implements Account {
    double balance;
    double interestRate = 5.0;

    SavingsAccount(double bal) {
        balance = bal;
    }
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited in Savings: " + amount);
    }
    public void withdraw(double amount) {
        if (balance >= amount)
            balance -= amount;
        else
            System.out.println("Insufficient balance");
    }
    public void calculateInterest() {
        double interest = (balance * interestRate) / 100;
        balance += interest;
        System.out.println("Interest added: " + interest);
    }
    public void viewBalance() {
        System.out.println("Savings Account Balance: " + balance);
    }
}
class CurrentAccount implements Account {
    double balance;
    CurrentAccount(double bal) {
        balance = bal;
    }
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited in Current: " + amount);
    }
    public void withdraw(double amount) {
        balance -= amount; // overdraft allowed
    }
    public void calculateInterest() {
        System.out.println("No interest on Current Account");
    }
    public void viewBalance() {
        System.out.println("Current Account Balance: " + balance);
    }
}
class Bank {
    List<Account> accounts = new ArrayList<>();
    void addAccount(Account a) {
        accounts.add(a);
    }
}
public class BankDemo {
    public static void main(String[] args) {
        Bank b = new Bank();
        Account s = new SavingsAccount(1000);
        Account c = new CurrentAccount(5000);
        b.addAccount(s);
        b.addAccount(c);
        s.deposit(5000);
        s.calculateInterest();
        s.viewBalance();
        c.withdraw(3000);
        c.viewBalance();  
      }
    }
