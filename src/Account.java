public class Account {
    private String accountType;
    public String accountID;
    public String accountOwner;
    public static double accountBalance;


    public Account (String type, String ID, String owner, String balance) {
        this.accountType = type;
        this.accountID = ID;
        this.accountOwner = owner;
        accountBalance = Double.parseDouble(balance);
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

    public static double performCredit(double credit) {
        accountBalance = accountBalance + credit;
        return accountBalance;

    }
    public static double performDebit(double debit) {
        if (accountBalance > debit){
            accountBalance = accountBalance - debit;
            return accountBalance;
        }
        return -1;
    }
}

