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
              loadTransfer(accountBalance, recieverBalance, transactionAmount);
            }
        return accountBalance;
    }

    public static double loadTransfer(double senderBalance, double recieverBalance, double transactionAmount) {
    senderBalance = senderBalance - transactionAmount;
    recieverBalance = recieverBalance + transactionAmount;
        return senderBalance;
    }
}

