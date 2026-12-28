import java.util.*;
public class StudentInfo{
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    String name,rolno,email,dob,password;

    System.out.println("Welcome for the Students Registeration !:-");
    System.out.println("Enter your name : ");
    name = scanner.nextLine();
    System.out.println("Enter your rollno : ");
    rolno = scanner.nextLine();
    System.out.println("Enter your emailId : ");
    email = scanner.nextLine();
    System.out.println("Enter your Password : ");
    password = scanner.nextLine();
    System.out.println("Enter your dob : ");
     dob = scanner.nextLine();

    Student s1 = new Student(name,email,password,dob,rolno);
    s1.display();

    Menu obj1 = new Menu(scanner);
    obj1.displaymenu();

    scanner.close();
    }
}