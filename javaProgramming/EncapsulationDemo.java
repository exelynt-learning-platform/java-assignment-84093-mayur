package javaProgramming;


class BankAccount{
	
	// Private variables
	private String accountNumber;
	private double balance;
	
	 // Setter method for account number
	public void setAccountNumber(String accountNumber) {
		this.accountNumber=accountNumber;
	}
	
	 // Setter method for balance with validation
	public void setBalance(double balance) {
		
		// Balance cannot be negative
		if(balance>=0) {
		this.balance=balance;
		}
		else {
			System.out.println("Balance cannot be negative ");
		}
	}
	
	 // Getter method for account number
	public String getAccountNumber() {
		return accountNumber;
	}
	
	// Getter method for balance
	public double getBalance() {
		return balance;
	}
}
public class EncapsulationDemo {

	public static void main(String[] args) {
		
		// Creating object using default constructor
		BankAccount b1= new BankAccount();
		
		// Setting values using setters
		b1.setAccountNumber("810947304042");
		b1.setBalance(0);
		
		// Displaying values using getters
		System.out.println("Account Number :"+b1.getAccountNumber());
		System.out.println("Balance :"+b1.getBalance());
		
		// Updating balance
        b1.setBalance(5000);

        System.out.println("Updated Balance : " + b1.getBalance());

        // Testing negative balance
        b1.setBalance(-1000);

        // Previous valid balance remains unchanged
        System.out.println("Final Balance : " + b1.getBalance());
	}
}
