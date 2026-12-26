package javaProgramming;

//Parent class
class Employee{
	
	 // Compile-time polymorphism: Method overloading
    // Same method name with different parameters
	
	void displayInfo() {
		System.out.println("Employee Details");
	}
	
	void displayInfo(String name) {
		System.out.println("Name :"+name);
	}
	
	 // Method to demonstrate runtime polymorphism
	void displaydetails() {
		System.out.println("Employee works in company");
	}
}

//Manager inherits Employee
class Manager extends Employee{
	
	// Method overriding
	@Override
	void displaydetails() {
		System.out.println("Manager manages the department");
	}
		
	}

//Intern inherits Employee
class Intern extends Employee{
	
	 // Method overriding
	@Override
	void displaydetails() {
		System.out.println("Intern learns from company");
	}
}

//Main class
public class PolymorphismDemo {

	public static void main(String[] args) {
		
		 // Compile-time polymorphism
		Employee e1=new Employee();
		e1.displayInfo();
		e1.displayInfo("Mahesh");
		
		System.out.println("===============================");
		
		// Runtime polymorphism
        // Parent class reference and child class objects
		Employee e2=new Manager();
		e2.displaydetails();
		
		Employee e3=new Intern();
		e3.displaydetails();
	
	}
}
