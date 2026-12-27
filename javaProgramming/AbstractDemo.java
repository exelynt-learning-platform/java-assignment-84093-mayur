package javaProgramming;

// Abstract class
// We cannot create an object of an abstract class directly
abstract class BankAccount {

    double balance;

    // Constructor
    BankAccount(double balance) {
        this.balance = balance;
    }

    // Abstract method
    // It has no body
    // Child class must provide its implementation
    abstract void calculateInterest();
}

// SavingsAccount inherits BankAccount
class SavingsAccount extends BankAccount {

    SavingsAccount(double balance) {
        super(balance);
    }

    // Providing implementation of abstract method
    @Override
    void calculateInterest() {
        double interest = balance * 0.05;

        System.out.println("Balance : " + balance);
        System.out.println("Interest : " + interest);
    }
}

public class AbstractDemo {

    public static void main(String[] args) {

        // Abstract class reference and child class object
        // This is upcasting
        BankAccount b1 = new SavingsAccount(10000);

        b1.calculateInterest();
    }
}