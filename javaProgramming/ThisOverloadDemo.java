package javaProgramming;


public class ThisOverloadDemo {

	// Declared Student class with fields name, marks
	public class Student{
		String name;
		double marks;
		
		//Default Constructor
		Student(){
			this.name="unknown";
			this.marks=0;
		}
		
		//Parameterized Constructor
		Student(String name, double marks) {
		    this.name = name;
		    this.marks = marks;
		}
		
		//method overloading-method 1 for displaying details name,marks
		void displayDetails() {
		    System.out.println("Student Name: " + this.name);
		    System.out.println("Student Marks: " + this.marks);
		}
		
		//method overloading-method 2 for displaying details name,marks,grades
		void displayDetails(char grade) {
		    System.out.println("Student Name: " + this.name);
		    System.out.println("Student Marks: " + this.marks);
		    System.out.println("Student Grade: " + grade);
		}
	}
	
	//main method
	public static void main(String[] args) {
		
		ThisOverloadDemo t = new ThisOverloadDemo();
		
		 // Object using default constructor
		ThisOverloadDemo.Student s1=t.new Student();
		
		// Object using parameterized constructor
		ThisOverloadDemo.Student s2 =t.new Student("Ramesh", 89.34);
		
		 // Calling overloaded methods
		s1.displayDetails();

		System.out.println("======================");

		s2.displayDetails();

		System.out.println("======================");

		s2.displayDetails('A');
	}
	
}
