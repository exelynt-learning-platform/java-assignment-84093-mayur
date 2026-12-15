
package javaProgramming;

// Student class
class Student {

    // Private fields: accessible only within this class
    private String name;
    private int age;

    // Public field: accessible from outside the class
    public String grade;

    // Public setter method to update name
    public void setName(String name) {
        this.name = name;
    }

    // Public getter method to get name
    public String getName() {
        return name;
    }

    // Public setter method to update age
    public void setAge(int age) {
        this.age = age;
    }

    // Public getter method to get age
    public int getAge() {
        return age;
    }
}

public class AccessModifiersDemo {

    public static void main(String[] args) {

        // Creating Student object
        Student s1 = new Student();

        // Updating private fields using setter methods
        s1.setName("Ramesh");
        s1.setAge(21);

        // Updating public field directly
        s1.grade = "A";

        // Displaying student details
        System.out.println("Student Details");
        System.out.println("Name: " + s1.getName());
        System.out.println("Age: " + s1.getAge());
        System.out.println("Grade: " + s1.grade);
    }
}
