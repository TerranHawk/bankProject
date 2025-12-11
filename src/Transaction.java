abstract class Transaction {

    public static Transaction create (String line) {
        String[] tokens = line.split(",");

        return tokens;
    }
    public void execute(Bank bank) {

    }

    private static String account_ID;
    public String getAccountID() {
        return account_ID;
    }
    public double amount;

}

