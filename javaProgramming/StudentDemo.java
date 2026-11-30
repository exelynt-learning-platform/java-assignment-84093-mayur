package javaProgramming;

// created student class
class student{
	
//fields for collecting student information	
	String name;
	int age;
}

//main class
public class StudentDemo {

	public static void main(String[] args) {
		
		//created first student object
		student s1=new student();
		
		//assigning first student object information
		s1.name="Ramesh";
		s1.age=22;
		
		//created second student object
		student s2=new student();
		
		//assigning second student object information
		s2.name="Suresh";
		s2.age=23;
		
		//printing first student  object information
		System.out.println("=====First Student Information=====");
		System.out.println("Name :"+s1.name);
		System.out.println(("Age :"+s1.age));
		
		//priniting second student object informaation
		System.out.println("=====Second Student Information=====");
		System.out.println("Name :"+s2.name);
		System.out.println(("Age :"+s2.age));
	}
}
