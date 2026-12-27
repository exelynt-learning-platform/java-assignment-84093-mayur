package javaProgramming;

// First interface
// Interface methods are public and abstract by default
interface Transaction {

    void deposit();

    void withdraw();
}

// Second interface
interface Interestable {

    void calculateInterest();
}

// Multiple inheritance using interfaces
// SavingsAccount implements two interfaces:
// Transaction and Interestable
// It provides implementation for all interface methods
class SavingsAccount implements Transaction, Interestable {

    double balance = 10000;

    // Overriding deposit method
    @Override
    public void deposit() {

        balance = balance + 5000;

        System.out.println("Deposit successful");
        System.out.println("Balance : " + balance);
    }

    // Overriding withdraw method
    @Override
    public void withdraw() {

        balance = balance - 5000;

        System.out.println("Withdrawal successful");
        System.out.println("Balance : " + balance);
    }

    // Overriding calculateInterest method
    @Override
    public void calculateInterest() {

        double interest = balance * 0.05;

        System.out.println("Interest : " + interest);
    }
}

public class InterfaceDemo {

    public static void main(String[] args) {

        // Creating object of SavingsAccount class
        SavingsAccount s1 = new SavingsAccount();

        // Calling deposit method
        s1.deposit();

        System.out.println("====================");
        
        // Calling withdraw method
        s1.withdraw();

        System.out.println("====================");

        
        // Calling calculateInterest method
        s1.calculateInterest();
    }
}