public class Transaction {
    public static double loadTransaction(String transactionType, double accountBalance, double transactionAmount, double recieverBalance) {
        if (transactionType == "deposit") {
            accountBalance = accountBalance + transactionAmount;
            return accountBalance;
        } else if (transactionType == "withdraw") {
            accountBalance = accountBalance - transactionAmount;
            return accountBalance;
        }
            else if (transactionType == "transaction") {
            accountBalance = accountBalance - transactionAmount;
            recieverBalance = recieverBalance + transactionAmount;
            }
        return accountBalance;
    }
}

