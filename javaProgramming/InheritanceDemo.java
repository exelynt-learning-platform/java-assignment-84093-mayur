package javaProgramming;

//parent class
class Employee{
	String name;
	double salary;
	
	//Constructor of employee
	Employee(String name,double salary){
		this.name=name;
		this.salary=salary;
	}
	
	//method to display employee details
	void displayEmployee() {
        System.out.println("Name : " + this.name);
        System.out.println("Salary : " + this.salary);
    }
}

//Single inheritance
//Manager inherits Employee
class Manager extends Employee{
	
	String department;
	
	 // Constructor of Manager
	Manager(String name,double salary,String department){
	    super(name, salary);
		this.department=department;
	}
	
	// Method to display manager details
	void displayManager() {
		super.displayEmployee();
		System.out.println("Department :"+this.department);
	}
}

//Multilevel inheritance
//SeniorManager inherits Manager
class SeniorManager extends Manager{
	
	  // Constructor of SeniorManager
	SeniorManager(String name,double salary,String department){
		super(name,salary,department);
	}
	
	   // Method to display senior manager details
	void displaySeniorManager() {
		super.displayManager();
	}
}

//Hierarchical inheritance
//Intern also inherits Employee
class Intern extends Employee{
	
	//constructor of intern
	Intern(String name,double salary){
		super(name,salary);
	}
	
	//method to display intern details
	void displayIntern() {
		super.displayEmployee();
	}
}

//main class
public class InheritanceDemo {

	//main method
	public static void main(String[] args) {
		
		 // Creating Manager object
		Manager m1=new Manager("Ramesh",35000,"IT");
		System.out.println("Manager Details");
		m1.displayManager();
		
		System.out.println("====================");
		
		  // Creating SeniorManager object
		SeniorManager s1=new SeniorManager("Mahesh",40000,"HR");
		System.out.println("SeniorManager Details");
		s1.displaySeniorManager();
		
		System.out.println("====================");
		
		// Creating Intern object
		Intern i1=new Intern("Suresh",15000);
		System.out.println("Intern Details");
		i1.displayIntern();
		
	}
}
