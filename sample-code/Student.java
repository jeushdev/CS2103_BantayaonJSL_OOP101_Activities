public class Student {
    private String name;
    private String course;

    public Student(String name, String course) {
        this.name = name;
        this.course = course;
    }

    public void introduce() {
        System.out.println("Hello! My name is " + name + ".");
        System.out.println("I am currently studying " + course + ".");
    }

    public static void main(String[] args) {
        Student student = new Student("Jeush Samuel L. Bantayaon", "OOP 101");
        student.introduce();
    }
}