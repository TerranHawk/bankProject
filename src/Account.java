public class Account {
    public static Account fromCSV(String line) {
        String[] tokens = line.split(",");
        String accountType = tokens[0];
        String accountID = tokens[1];
        String accountOwner = tokens[2];
        double accountBalance = Double.parseDouble(tokens[3]);
        Account newAccount(accountType, accountID, accountOwner, accountBalance);
    }
    public Account newAccount(String accountType, String AccountID, String accountOwner, double accountBalance) {

    }
}

