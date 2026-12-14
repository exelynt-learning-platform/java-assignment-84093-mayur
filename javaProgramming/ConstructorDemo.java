package javaProgramming;

public class ConstructorDemo {

	//Student class declared as static 
static class Student{
		
	//Declaring instance variables: Name, age and Grade
		String Name;
		int age;
		String Grade;
		
		//Default Constructor
		Student(){
			this.Name="unknown";
			this.age=0;
			this.Grade="Not Assigned";
	}
	
		//Parameterized Constructor
		Student(String Name,int age,String Grade){
			this.Name=Name;
			this.age=age;
			this.Grade=Grade;
	
	}
		//Display method to print student details
	void display() {
		System.out.println(Name);
		System.out.println(age);
		System.out.println(Grade);
	}
	}
	
	public static void main(String[] args) {

		//First Student Object created
	    Student s1 = new Student("Ramesh", 19, "A");
	    s1.display();

	    //Second Student Object created
	    Student s2 = new Student("Suresh", 18, "B");
	    s2.display();

	    //Third Student Object Created
	    Student s3 = new Student();
	    s3.display();
	}
}
