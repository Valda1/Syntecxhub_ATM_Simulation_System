import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Account myAccount = new Account(1, 1234, "Anna Smith", 1000.00);
        Session mySession = new Session(1);

        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter your PIN code: ");

        int PIN = scanner.nextInt();

        if(PIN == myAccount.getAccountID()){
            mySession.isLoggedIn();
            System.out.println("Welcome " + myAccount.getFullName());
        }else{
            System.out.println("You entered incorrect PIN! Try again!");
        }

        if(mySession != null && mySession.isLoggedIn()){
            displayMenu();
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
