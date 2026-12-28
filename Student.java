public class Student {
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
