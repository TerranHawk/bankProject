import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AuditTest {
    @Test
    void testMessage(){
        Audit.write(null,"account test string");
    }
}