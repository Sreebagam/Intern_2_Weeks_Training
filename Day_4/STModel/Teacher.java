package Day_4.STModel;

class Teacher extends Person {

    String subject;

    public void displayTeacherDetails() {
        System.out.println("\nTeacher Details");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Subject: " + subject);
    }

}
