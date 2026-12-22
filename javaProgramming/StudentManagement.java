package javaProgramming;

//Student class represents student information
class Student{
	
	 // Private instance variables
	private String name;
	private int age;
	private double marks;
	
	 // Static variable shared by all Student objects
	static String schoolName;
	
	  // Default constructor
	Student() {
	    this.name = null;
	    this.age = 0;
	    this.marks = 0.0;
	}
	
	 // Parameterized constructor
	Student(String name, int age, double marks){
		this.name=name;
		this.age=age;
		this.marks=marks;
	}
	
	 // Method to display student details
	void displayDetails() {
		System.out.println("Name :"+this.name);
		System.out.println("Age :"+this.age);
		System.out.println("Marks :"+this.marks);
		System.out.println("School Name :"+Student.schoolName);
	}
	
	// Method to calculate grade using original marks
	 public String calculateGrade() {

	        if (this.marks >= 90) {
	            return "A";
	        }
	        else if (this.marks >= 75) {
	            return "B";
	        }
	        else if (this.marks >= 60) {
	            return "C";
	        }
	        else {
	            return "F";
	        }
	    }
	
	 
	 // Overloaded method to calculate grade with extra credit marks

			  public String calculateGrade(double extraCredit) {

		        double totalMarks = this.marks + extraCredit;

		        if (totalMarks >= 90) {
		            return "A";
		        }
		        else if (totalMarks >= 75) {
		            return "B";
		        }
		        else if (totalMarks >= 60) {
		            return "C";
		        }
		        else {
		            return "F";
		        }
		    }
}


//Main class
public class StudentManagement {

	//Main Method
	public static void main(String[] args) {

	    // Assigning school name
	    Student.schoolName = "XYZ School";

	    // Creating first student using default constructor
	    Student s1 = new Student();

	    // Creating second and third students using parameterized constructor
	    Student s2 = new Student("Suresh", 18, 92.67);
	    Student s3 = new Student("Mahesh", 19, 68.94);

	    // Displaying first student details
	    s1.displayDetails();
	    System.out.println("Grade : " + s1.calculateGrade());

	    System.out.println("=======================");

	    // Displaying second student details
	    s2.displayDetails();
	    System.out.println("Grade : " + s2.calculateGrade());
	    System.out.println("Grade with Extra Credit : " + s2.calculateGrade(3));

	    System.out.println("=======================");

	    // Displaying third student details
	    s3.displayDetails();
	    System.out.println("Grade : " + s3.calculateGrade());
	    System.out.println("Grade with Extra Credit : " + s3.calculateGrade(5));

	}
}