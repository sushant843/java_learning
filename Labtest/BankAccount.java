public class BankAccount {
    long accNo;
    String accHolderName;
    double balance;
    char accType; // 'S' for Savings, 'C' for Current
    // Method to initialize account details
    public void initialize(long no, String name, double bal, char type) {
        this.accNo = no;
        this.accHolderName = name;
        this.balance = bal;
        this.accType = type;
    }
    // Method to deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println("Deposited: Rs." + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }
    // Method to withdraw money with minimum balance check
    public void withdraw(double amount) {
        double minBalance = 1000.0;
        if (amount > 0 && (this.balance - amount) >= minBalance) {
            this.balance -= amount;
            System.out.println("Withdrew: Rs." + amount);
        } else {
            System.out.println("Withdrawal failed. Minimum balance of Rs." + minBalance + " must be maintained.");
        }
    }
    // Method to display all account details
    public void display() {
        System.out.println("\n--- Account Details ---");
        System.out.println("Account Number: " + this.accNo);
        System.out.println("Account Holder: " + this.accHolderName);
        System.out.println("Account Type: " + (this.accType == 'S' ? "Savings" : "Current"));
        System.out.println("Current Balance: Rs." + this.balance);
        System.out.println("-----------------------\n");
    }
    public static void main(String[] args) {
        BankAccount myAccount = new BankAccount();
        myAccount.initialize(1234567890L, "Rohan Sharma", 5000.0, 'S');
        System.out.println("Account created.");
        myAccount.display();
        myAccount.deposit(2000.0);
        myAccount.display();
        myAccount.withdraw(2400.0);
        myAccount.display();
        // Attempting to withdraw more than allowed
        System.out.println("Attempting to withdraw Rs.4000...");
        myAccount.withdraw(4000.0);
        myAccount.display();
    }
}
