package personrole;
import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        ArrayList<Person> people=new ArrayList<>();
        try {
            System.out.print("Enter nuber of people:");
            int n = scan.nextInt();
            scan.nextLine();
            for (int i = 0; i < n; i++) {
                System.out.println("\nEnter role(student/teacher):");
                String role = scan.nextLine();
                System.out.print("Enter name:");
                String name = scan.nextLine();
                System.out.print("Enter age:");
                int age = scan.nextInt();
                scan.nextLine();
                if (role.equalsIgnoreCase("student")) {
                    System.out.print("Enter course:");
                    String course = scan.nextLine();
                    people.add(new Student(name, age, course));
                } else if (role.equalsIgnoreCase("teacher")) {
                    System.out.print("Enter subject:");
                    String subject = scan.nextLine();
                    people.add(new Teacher(name, age, subject));
                } else {
                    System.out.print("invalid role!");
                }
            }
            System.out.println("----people info----");
            for(Person p:people){
                System.out.println("Name:"+p.getName());
                System.out.println("Age:"+p.getAge());
                p.displayRole();
                System.out.println();
            }
        }  catch(Exception e){
            System.out.println("invalid input! please eneter correct data.");
        }
        scan.close();
    }
}
