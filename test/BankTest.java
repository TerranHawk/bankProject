import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BankTest {
    String accountsFile = "accounts.csv";
    String transactionsFile = "transactions.csv";
    @Test
    void testLoadAccounts() throws FileNotFoundException{
        Bank bank = new Bank();
        assertTrue(bank.loadAccounts (accountsFile));
        assertEquals(bank.getNumberOfAccounts(),392);
    }
    @Test
    void testAccountTransactions() throws FileNotFoundException {
        Bank bank = new Bank();
        assertTrue(bank.loadAccounts (accountsFile));
        assertTrue(bank.accountTransactions(transactionsFile));
    }
}