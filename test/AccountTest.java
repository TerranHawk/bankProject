import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class AccountTest {
    String line = "savings,1382tnofa,Cloud Strife,12345";

    @Test
    void testMakeAccount() {
        String[] tokens = line.split(",");
        Account account = new Account(tokens[0],tokens[1],tokens[2],tokens[3]);
        Assertions.assertEquals(account.getType(), "savings");
        Assertions.assertEquals(account.getID(), "1382tnofa");
        Assertions.assertEquals(account.getAccountOwner(),"Cloud Strife");
        Assertions.assertEquals(account.getBalance(), 12345);
  }

}