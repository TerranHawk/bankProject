import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;

class TransactionTest {

    @Test
    void testFailure() throws FileNotFoundException {
        Transaction transaction = new Transaction("deposit,vc906780,766.53", null);
    }
}