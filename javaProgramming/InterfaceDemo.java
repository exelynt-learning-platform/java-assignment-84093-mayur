package javaProgramming;

interface Transaction{
	void deposit();
	
	void withdraw();
}
interface  Interestable {
	
	void calculateInterest();
}


class SavingsAccount implements Transaction,Interestable{
	double balance=100000;
	
	@Override
	public void deposit() {
		balance=balance+5000;
		System.out.println("Deposit Successfull");
		System.out.println("Balance :"+balance);
	}
	
	@Override
	public void withdraw() {
		balance=balance-5000;
		System.out.println("Withdraw Successfull");
		System.out.println("Balance :"+balance);
	}
	
	@Override
	public void calculateInterest() {
		double interest =balance*0.05;
		System.out.println("Interest :"+interest);
	}
}
public class InterfaceDemo {

	public static void main(String[] args) {
		
		SavingsAccount s1=new SavingsAccount();
		s1.deposit();
		System.out.println("==================");
		s1.withdraw();
		System.out.println("==================");
		s1.calculateInterest();
	}
}
