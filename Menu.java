import java.util.*;
public class Menu {
    public Scanner scanner;
    public Menu(Scanner scanner){
        this.scanner = scanner;
    }
    public void displaymenu(){
        // Scanner scanner = new Scanner(System.in);
        int choice;
        do{
        System.out.println("!!!  -: Welcome to the Student Registration :-  !!!");
        System.out.println("1.Registration");
        System.out.println("2.Login");
        System.out.println("3.Exist");

        System.out.println("Enter your choice : ");
        
            try{
            choice = scanner.nextInt();
            }catch(InputMismatchException e){
            System.out.println("Invalid Input.Please enter the valid input !");
            scanner.next();
            choice=0;
            continue;
        }

        switch(choice){
            case 1:
                System.out.println("This is for the Registration :-");
                break;
            case 2:
                System.out.println("This is for the Login :-");
                break;
            case 3:
                System.out.println("Thankyou for your Login !");
                break;
            default:
                System.out.println("Invalid Option. Select the valid option");
                break;
        }
        }while(choice != 3);
    }
}
