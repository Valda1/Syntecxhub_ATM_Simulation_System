import java.util.Scanner;

public class Account {
    Scanner scanner = new Scanner(System.in);

    private int accountID;
    private int PIN;
    private String fullName;
    private double balance;

    public Account(int accountID, int PIN, String fullName, double balance){
        this.accountID = accountID;
        this.PIN = PIN;
        this.fullName = fullName;
        this.balance = balance;
    }

    public int getPIN(){
        return PIN;
    }

    public String getFullName(){
        return fullName;
    }

    public double getBalance(){
        return balance;
    }

    public void checkBalance(){
        System.out.println("Your balance: " + getBalance());
    }

    public void withdraw(){
        System.out.println("Enter the amount you want to withdraw:");
        double amount;

        while(true){
            if(scanner.hasNextDouble()){
                amount = scanner.nextDouble();

                if(amount <= 0){
                    System.out.println("Amount must be bigger than 0.");
                }else if(amount > getBalance()){
                    System.out.println("The amount if bigger than your balance. Choose another amount.");
                }else{
                    double updatedBalance = getBalance() - amount;
                    this.balance = updatedBalance;

                    System.out.println("You have withdrawn: " + amount + " EUR.");
                    System.out.println("Your current balance: " + updatedBalance + " EUR.");

                    break;
                }

            }else{
                System.out.println("Invalid input! Please enter valid amount: ");
                scanner.next(); //Consume invalid input
            }
        }

    }

    public void transfer(){
        System.out.println("Enter the account to which you would like to transfer money (8 digits):");
        String account;

        while(true){
            account = scanner.next();

            if(account.matches("\\d{8}")){
                //System.out.println("Enter the amount you want to transfer:");
                //double amount = scanner.nextDouble();

                /*while(amount > getBalance()){
                    System.out.println("The amount if bigger than your balance. Choose another amount.");
                    amount = scanner.nextDouble();
                }

                if(amount <= getBalance()){
                    double updatedBalance = getBalance() - amount;
                    this.balance = updatedBalance;
                    System.out.println("You have transfered: " + amount + " EUR.");
                    System.out.println("Your current balance: " + updatedBalance + " EUR.");
                }*/

                break;
            }else{
                System.out.println("Invalid account number! Enter exactly 8 digits.");
            }
        }

        double amount;

        while(true){
            System.out.println("Enter the amount you want to transfer:");

            if(scanner.hasNextDouble()){
                amount = scanner.nextDouble();

                if(amount <= 0){
                    System.out.println("Amount must be greater than 0.");
                }else if(amount > getBalance()){
                    System.out.println("The amount if bigger than your balance. Choose another amount.");
                }else{
                    double updatedBalance = getBalance() - amount;
                    this.balance = updatedBalance;

                    System.out.println("You have transferred: " + amount + " EUR.");
                    System.out.println("Your current balance: " + updatedBalance + " EUR.");
                
                    break;
            
                }
            }else{
                System.out.println("Invalid input! Please enter a valid amount.");
                scanner.next();
            }
        }
    }

    public void deposit(){
    double amount;

    while(true){
        System.out.println("Enter the amount you want to deposit:");

        if(scanner.hasNextDouble()){
            amount = scanner.nextDouble();

            if(amount <= 0){
                System.out.println("Amount must be greater than 0.");
            }else{
                double updatedBalance = getBalance() + amount;
                this.balance = updatedBalance;

                System.out.println("You have deposited: " + amount + " EUR.");
                System.out.println("Your current balance: " + updatedBalance + " EUR.");

                break;
            }

        }else{
            System.out.println("Invalid input! Please enter a valid amount.");
            scanner.next();
        }
    }
}
    
}
