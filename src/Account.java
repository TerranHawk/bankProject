public class Account {
    private String accountType;
    public String accountID;
    public String accountOwner;
    public double accountBalance;
    public Account (String line) {
        String[] tokens = line.split(",");
        this.accountType = tokens[0];
        this.accountID = tokens[1];
        this.accountOwner = tokens[2];
        this.accountBalance = Double.parseDouble(tokens[3]);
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

