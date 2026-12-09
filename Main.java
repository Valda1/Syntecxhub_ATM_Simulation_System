import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Account myAccount = new Account(1, 1234, "Anna Smith", 1000.00);
        Session mySession = new Session(1);

        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter your PIN code: ");

        int PIN = scanner.nextInt();

        if(PIN == myAccount.getPIN()){
            mySession.logIn();
            System.out.println("Welcome " + myAccount.getFullName() + "!");
        }else{
            System.out.println("You entered incorrect PIN! Try again!");
        }

        if(mySession != null && mySession.isLoggedIn()){
            displayMenu();
        }

        int choice = scanner.nextInt();

        switch(choice){
            case 1:
                myAccount.checkBalance();
                break;
            case 2:
                //myAccount.withdraw();
                break;
            case 3:
                //myAccount.deposit();
                break;
            case 4:
                mySession.logOut();
                break;
            default:
                System.out.println("Invalid input! Press 1, 2, 3 or 4.");
        }
        
    }

    public static void displayMenu(){
        System.out.println("\nPress");
        System.out.println("\t 1 - Check your balance");
        System.out.println("\t 2 - Withdraw");
        System.out.println("\t 3 - Deposit");
        System.out.println("\t 4 - Logout");
    }
    
}
