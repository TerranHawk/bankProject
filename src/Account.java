public class Account {
    private String accountType;
    public String accountID;
    public String accountOwner;
    public double accountBalance;


    public Account (String type, String ID, String owner, String balance) {
        this.accountType = type;
        this.accountID = ID;
        this.accountOwner = owner;
        this.accountBalance = Double.parseDouble(balance);
    }
    public double getBalance() {
        return accountBalance;
    }
    public String getType() {
        return accountType;
    }
    public String getAccountOwner() {
        return accountOwner;
    }
    public String getID() {
        return accountID;
    }
}

