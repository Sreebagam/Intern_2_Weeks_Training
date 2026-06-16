package Day_4.STModel;

public class Main {
     public static void main(String[] args) {

        Student s1 = new Student();
        s1.name = "Sree";
        s1.age = 21;
        s1.id = 221122;
        s1.course = "Full Stack Development";

        Teacher t1 = new Teacher();
        t1.name = "John";
        t1.age = 35;
        t1.subject = "Java";

        s1.displayStudentDetails();
        t1.displayTeacherDetails();

     }
}
