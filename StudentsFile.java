import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
public class StudentsFile {
    File file = new File("student.txt");
    public StudentsFile(){

        try{
        if(!file.exists()){
            file.createNewFile();
            System.out.println("Successfully the file is created!");
        }else{
            System.out.println("File Creation has denied!.");
        }
    }catch(IOException e){
        System.out.println(e.getMessage());
    }
    }
    public void writeStudent(Student student){
    try( FileWriter writer = new FileWriter("student.txt",true);){
        if(file.exists()){
           
            writer.write(student.getname()+"\n");
            writer.write(student.getrolno()+"\n");
            writer.write(student.getemail()+"\n");
            writer.write(student.getdob()+"\n");
            writer.write(student.getpassword()+"\n");

            //writer.close();
            // try-with-resource concept implemeted
        }else{
            System.out.println("There is no file exist to write!.");
        }
    }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }

    public void readStudent(){
        try(FileReader reader = new FileReader("student.txt")) {
        
        int data;
        while((data=reader.read()) != -1){
            System.out.println((char)data);
        }
        //reader.close();
        // try-with-resource concept implemeted
        } catch (Exception e) {
            System.out.println("Error occured : "+e.getMessage());
        }
    }
}
