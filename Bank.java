import java.util.Scanner;

class Account {
    String name;
    int accno;
    double balance;

    Account(String n, int a, double b) {
        name = n;
        accno = a;
        balance = b;
    }

    void deposit(double amt) {
        balance += amt;
        System.out.println("Amount Deposited: " + amt);
    }

    void display() {
        System.out.println("Account Holder: " + name);
        System.out.println("Account Number: " + accno);
        System.out.println("Balance: " + balance);
    }
}

class Sav_acct extends Account {
    Sav_acct(String n, int a, double b) {
        super(n, a, b);
    }

    void computeInterest() {
        double rate = 0.05;
        double interest = balance * rate;
        balance += interest;
        System.out.println("Interest of " + interest + " added.");
    }

    void withdraw(double amt) {
        if(amt <= balance) {
            balance -= amt;
            System.out.println("Withdrawal of " + amt + " successful.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }
}

class Curr_acct extends Account {
    double minBalance = 500;
    double serviceCharge = 50;

    Curr_acct(String n, int a, double b) {
        super(n, a, b);
    }

    void checkMinimum() {
        if(balance < minBalance) {
            balance -= serviceCharge;
            System.out.println("Service charge imposed: " + serviceCharge);
        }
    }

    void withdraw(double amt) {
        if(amt <= balance) {
            balance -= amt;
            System.out.println("Withdrawal of " + amt + " successful.");
            checkMinimum();
        } else {
            System.out.println("Insufficient balance.");
        }
    }
}

public class Bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Sav_acct s1 = new Sav_acct("Amit", 1001, 2000);
        Curr_acct c1 = new Curr_acct("Ravi", 2001, 1000);

        s1.deposit(500);
        s1.computeInterest();
        s1.withdraw(300);
        s1.display();

        c1.deposit(200);
        c1.withdraw(800);
        c1.display();
    }
}

