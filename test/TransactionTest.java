import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TransactionTest {
    String transactionType = "deposit";
    double accountBalance = 1000;
    double transactionAmount = 10000;

    @Test
    void loadTransaction() {
        Transaction transaction = new Transaction();
        accountBalance = transaction.loadTransaction(transactionType, accountBalance, transactionAmount);
        assertEquals(11000,accountBalance);
    }
}