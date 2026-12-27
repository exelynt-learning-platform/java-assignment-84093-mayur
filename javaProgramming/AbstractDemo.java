package javaProgramming;

abstract class BankAccount{
	double balance;
	
	BankAccount(double balance){
		this.balance=balance;
	}
	abstract void calculateInterest();
}

class SavingsAccount extends BankAccount{
	
	SavingsAccount(double balance){
		super(balance);
	}
	
	@Override
	void  calculateInterest() {
		double interest = balance*0.05;
		System.out.println("Balance :"+balance);
		System.out.println("Interest :"+interest);
	}
}
public class AbstractDemo {

	public static void main(String[] args) {
		
		BankAccount b1=new SavingsAccount(10000);
		b1.calculateInterest();
	}
}
