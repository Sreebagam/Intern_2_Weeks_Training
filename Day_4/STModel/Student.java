package Day_4.STModel;

public class Student extends Person {
    int id;
    String course;

    public void displayStudentDetails() {
        System.out.println("Student Details");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("ID: " + id);
        System.out.println("Course: " + course);
    }
}
