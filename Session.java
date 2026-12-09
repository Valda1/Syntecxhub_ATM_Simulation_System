public class Session {
    private int accountID;
    private boolean loggedIn;

    public Session(int accountID){
        this.accountID = accountID;
        this.loggedIn = false;
    }

    public int getAccountID(){
        return accountID;
    }

    public boolean isLoggedIn(){
        return loggedIn;
    }

    public void logOut(){
        loggedIn = false;
    }

    public void logIn(){
        loggedIn = true;
    }
    
}
