import java.util.Scanner;

public class Account {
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
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the amount to want to withdraw:");
        double amount = scanner.nextDouble();

        while(amount > getBalance()){
            System.out.println("The amount if bigger than your balance. Choose another amount.");
            amount = scanner.nextDouble();
        }

        if(amount <= getBalance()){
            double updatedBalance = getBalance() - amount;
            this.balance = updatedBalance;
            System.out.println("You have withdrawed: " + amount + " EUR.");
            System.out.println("Your current balance: " + updatedBalance + " EUR.");
        }

    }
    
}
