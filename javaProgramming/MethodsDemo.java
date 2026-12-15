package javaProgramming;

public class MethodsDemo {
	
	//Student class declared as Static
	static class Student{
		
		//vInstance variables Name,Marks declared for students
		String Name;
		double Marks;
		
		//Constructor for student class
		Student(String Name,double Marks){
			this.Name=Name;
			this.Marks=Marks;
		}
	
	//Display method to print student info(void return type)
	void display() {
		System.out.println("Name :"+Name);
		System.out.println("Marks :"+Marks);
	}

	//Method to calculate grades(String return type)
	String calculateGrade() {
		if(Marks>=80) {
			return "A";
		}
		else if(Marks>=70 && Marks<80){
			return "B";
		}
		else if(Marks>=60 && Marks<70) {
			return "C";
		}
		else {
			return"F";
		}
	}
	}
	
	//Main method
	public static void main(String[] args) {
		
		//First student Object created and displayed its info also printed calculated grades
		Student s1=new Student("Ramesh",87.69);
		s1.display();
		System.out.println("Grades :"+s1.calculateGrade());
		
		System.out.println("=====================");
		
		//Second student Object created and displayed its info also printed calculated grades
		Student s2=new Student("Suresh",79.28);
		s2.display();
		System.out.println("Grades :"+s2.calculateGrade());
		
		System.out.println("=====================");
		
		//Third student Object created and displayed its info also printed calculated grades
		Student s3=new Student("Ganesh",63.17);
		s3.display();
		System.out.println("Grades :"+s3.calculateGrade());

		System.out.println("=====================");
		
		//Fourth student Object created and displayed its info also printed calculated grades
		Student s4=new Student("Mahesh",55.09);
		s4.display();
		System.out.println("Grades :"+s4.calculateGrade());
	}
}
