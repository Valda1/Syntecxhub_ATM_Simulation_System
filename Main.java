import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Account myAccount = new Account(1, 1234, "Anna Smith", 1000.00);
        Session mySession = new Session(1);

        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter your PIN code: ");

        int PIN;

        while(true){
            if(scanner.hasNextInt()){
                PIN = scanner.nextInt();

                if(PIN == myAccount.getPIN()){
                    mySession.logIn();
                    System.out.println("Welcome " + myAccount.getFullName() + "!");
                    break;
                }else{
                    System.out.println("You entered incorrect PIN! Try again!");
                }

            }else{
                System.out.println("You entered incorrect PIN! Try again!");
                scanner.next(); //Consume invalid input
            }

        }

        if(mySession != null && mySession.isLoggedIn()){
                    displayMenu();
        }

        int choice;

        while(mySession.isLoggedIn()){

            displayMenu();

            while(true){
                if(scanner.hasNextInt()){
                    choice = scanner.nextInt();

                    if(choice >= 1 && choice <= 5){
                        break;
                    }else{
                        System.out.println("Invalid input! Press 1, 2, 3, 4 or 5.");
                    }
                }else{
                    System.out.println("Invalid input! Press 1, 2, 3, 4 or 5.");
                    scanner.next(); //Consume invalid input
                }
            }

            switch(choice){
                case 1:
                    myAccount.checkBalance();
                    break;
                case 2:
                    myAccount.withdraw();
                    break;
                case 3:
                    myAccount.deposit();
                    break;
                case 4:
                    myAccount.transfer();
                    break;
                case 5:
                    mySession.logOut();
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid input! Press 1, 2, 3, 4 or 5.");
            }
        }
        
    }

    public static void displayMenu(){
        System.out.println("\nPress");
        System.out.println("\t 1 - Check your balance");
        System.out.println("\t 2 - Withdraw");
        System.out.println("\t 3 - Deposit");
        System.out.println("\t 4 - Transfer");
        System.out.println("\t 5 - Logout");
    }

}
