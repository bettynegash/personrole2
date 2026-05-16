package personrole;
public class Student extends Person {
    private String course;
    public Student(String name, int age, String course){
        super(name,age);
        this.course=course;
    }

    public String getCourse() {
        return course;
    }
    public void displayRole(){
        System.out.println("I am a student. course:"+course);
    }

}
