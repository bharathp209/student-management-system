public class Student {
    private String name;
    private String rolno;
    private String email;
    private String password;
    private String dob;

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
    public String getname(){
        return name;
    }

    public String getrolno(){
        return rolno;
    }

    public String getemail(){
        return email;
    }

    public String getdob(){
        return dob;
    }

    public String getpassword(){
        return password;
    }
}
