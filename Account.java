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

    public int getAccountID(){
        return accountID;
    }

    public String getFullName(){
        return fullName;
    }

    public void checkBalance(){

    }
    
}
