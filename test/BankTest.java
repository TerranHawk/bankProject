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
        System.out.print((bank.accounts[0])); //
        assertEquals(bank.getNumberOfAccounts(),1000);
    }

    @Test
    void addAccount() {
    }
}