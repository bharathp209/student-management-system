import java.util.*;
class Student{
    String name;
    String rolno;
    String email;
    String password;
    String dob;

    public Student(String name,String email,String password,String dob,String rolno){
        this.name = name;
        this.rolno = rolno;
        this.email = email;
        this.password = password;
        this.dob = dob;
    }

    public void display(){

        System.out.println("Student name is : "+name);
        System.out.println("Student rollno is : "+rolno);
        System.out.println("Student emailID is : "+email);
        System.out.println("Student Date of Birth is : "+dob);
        
    }
}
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

    scanner.close();
    }
}