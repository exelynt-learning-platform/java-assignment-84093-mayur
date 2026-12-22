package staticDemo;

//declared Student class
class Student{

	//instance variable
	String name;
	double marks;
	
	//static variable
	// This variable is shared by all Student objects
	static String schoolName;
	
	//static method
	static void displaySchoolName() {
		System.out.println("School Name : " + schoolName);
	}
}
	//main class
public class StaticDemo {
		
	
	//main method
	public static void main(String[] args) {
		
		// Assigning the static variable only once
		Student.schoolName = "XYZ CBSE School, Pune";
		
		//first object
		Student s1 = new Student();
		s1.name="Ramesh";
		s1.marks=87.66;
		System.out.println("Name :"+s1.name);
		System.out.println("Marks :"+s1.marks);
		//static method called using class name
		Student.displaySchoolName();
		System.out.println("======================");
		
		//second object
		Student s2 = new Student();
		s2.name="Suresh";
		s2.marks=77.96;
		System.out.println("Name :"+s2.name);
		System.out.println("Marks :"+s2.marks);
		//static method called using class name
		Student.displaySchoolName();
		System.out.println("======================");
		
		//third object
		Student s3 = new Student();
		s3.name="Mahesh";
		s3.marks=92.34;
		System.out.println("Name :"+s3.name);
		System.out.println("Marks :"+s3.marks);
		//static method called using class name
		Student.displaySchoolName();
		
	}
  }
