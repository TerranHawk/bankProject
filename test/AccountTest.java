import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AccountTest {
    String line = "savings,1382tnofa,Cloud Strife,12345";

    @Test
    void testMakeAccount() {
        Account account = new Account(line);
        assertEquals(account.getType(),"savings");
        assertEquals(account.getID(),"1382tnofa");
        assertEquals(account.getAccountOwner(),"Cloud Strife");
        assertEquals(account.getBalance(),12345);
    }
}