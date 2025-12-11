import java.util.Objects;

class Transaction {

    public Transaction (String line, Account acct) {
        String[] tokens = line.split(",");
        System.out.println(tokens[0]);
        amount = Double.parseDouble(tokens[2]);
        if (Objects.equals(tokens[0], "deposit")) {
            Account.performCredit(amount);
            Audit.write(acct, "deposited" + amount);

        }
        else {
            Account.performDebit(amount);
            if (amount != -1) {
                Audit.write(acct, "withdrew" + amount);
            }
            else {
                Audit.write(acct, "can not withdraw an amount greater than balance");
            }
        }
    }

    private static String account_ID;
    private static double amount;
    public String getAccountID() {
        return account_ID;
    }
    public static double getAmount() {
        return amount;
    }

}

