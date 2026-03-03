import java.util.Scanner;
class Account {
    String customerName;
    int accountNumber;
    String type;
    double balance;
    Account(String name, int accNo, String accType, double bal) {
        customerName = name;
        accountNumber = accNo;
        type = accType;
        balance = bal;
    }
    void deposit(double amount) {
        balance += amount;
        System.out.println("Amount deposited: " + amount);
        System.out.println("Updated balance: " + balance);
    }
    void displayBalance() {
        System.out.println("Account Holder: " + customerName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Type: " + type);
        System.out.println("Current Balance: " + balance);
    }
}
class Sav_acct extends Account {
    final double interestRate = 0.05; // 5%
    Sav_acct(String name, int accNo, double bal) {
        super(name, accNo, "Savings", bal);
    }
    void computeAndDepositInterest() {
        double interest = balance * interestRate;
        balance += interest;
        System.out.println("Interest added: " + interest);
        System.out.println("New Balance after Interest: " + balance);
    }
}
class Curr_acct extends Account {
    final double minBalance = 500;
    final double serviceCharge = 50;
    Curr_acct(String name, int accNo, double bal) {
        super(name, accNo, "Current", bal);
    }
    void checkMinimumBalance() {
        if (balance < minBalance) {
            balance -= serviceCharge;
            System.out.println("Service charge imposed: " + serviceCharge);
        }
    }
    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            System.out.println("Amount withdrawn: " + amount);
            checkMinimumBalance();
            System.out.println("Updated Balance: " + balance);
        }
    }
}
public class BankAccountA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Sav_acct s1 = new Sav_acct("Sushant kumar", 1001, 5000);
        Curr_acct c1 = new Curr_acct("Raj", 2001, 800);
        System.out.println("\n--- SAVINGS ACCOUNT DETAILS ---");
        s1.deposit(10000);
        s1.computeAndDepositInterest();
        s1.displayBalance();
        System.out.println("\n--- CURRENT ACCOUNT DETAILS ---");
        c1.withdraw(4000);
        c1.displayBalance();
        sc.close();
    }
}
