import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class StudentInfo{
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    String name,rolno,email,dob,password;

    System.out.println("Welcome for the Students Registeration !:-");

    do{
    System.out.println("Enter your name : ");
    name = scanner.nextLine().trim();
    }while(name.isEmpty() || !name.matches("[a-zA-Z ]+"));
    
    do{
    System.out.println("Enter your rollno : ");
    rolno = scanner.nextLine().trim();
    }while(rolno.isEmpty()|| !rolno.matches("[0-9]{2}[A-Z]{3}[0-9]{3}"));

    do{
    System.out.println("Enter your emailId : ");
    email = scanner.nextLine().trim();
    }while(email.isEmpty() ||
        !email.matches("[a-zA-Z0-9._%+-]+@kongu\\.edu"));

    do{
    System.out.println("Enter your Password : ");
    password = scanner.nextLine().trim();
    }while(password.isEmpty()|| password.length() < 8 ||
                        !password.matches(".*[A-Z].*") ||
                        !password.matches(".*[a-z].*") ||
                        !password.matches(".*[0-9].*") ||
                        !password.matches(".*[^a-zA-Z0-9].*"));

    // do{
    // System.out.println("Enter your dob : ");
    // dob = scanner.nextLine().trim();
    // }while(dob.isEmpty() || !dob.matches("\\d{2}/\\d{2}/\\d{4}"));

    // Date validation 
    DateTimeFormatter formatter =
        DateTimeFormatter.ofPattern("dd/MM/uuuu")
        .withResolverStyle(ResolverStyle.STRICT);  // Strictly in the given format only 

    boolean validDOB = false;

while (!validDOB) {
    System.out.println("Enter your DOB (DD/MM/YYYY): ");
    dob = scanner.nextLine().trim(); // get input dob

    try {
        LocalDate parsedDOB = LocalDate.parse(dob, formatter); // class to check whether the date is till now are not 

        if (parsedDOB.isBefore(LocalDate.now())) {
            validDOB = true;
        } else {
            System.out.println("DOB cannot be today or a future date!");
        }

        // To handle the exception caused by the Date formality 
    } catch (DateTimeParseException e) {
        System.out.println("Invalid DOB! Please enter a valid calendar date.");
    }
}
    
    Student s1 = new Student(name,email,password,dob="",rolno);
    s1.display();

    StudentsFile obj2 = new StudentsFile();
    obj2.writeStudent(s1);
    obj2.readStudent();

     Menu obj1 = new Menu(scanner);
    obj1.displaymenu();

    scanner.close();
    }
}