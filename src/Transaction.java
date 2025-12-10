public class Transaction {
    public static double loadTransaction(String transactionType, double accountBalance, double transactionAmount) {
        if (transactionType == "deposit") {
            accountBalance = accountBalance + transactionAmount;
            return accountBalance;
        } else if (transactionType == "withdrawal") {
            if (accountBalance < transactionAmount ) {
                accountBalance = accountBalance - transactionAmount;
                return accountBalance;
            }
            return accountBalance;
        }
        return accountBalance;
    }
}

