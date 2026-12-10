
    import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

    class BankServiceTest {

        BankService bankService = new BankService();
        @Test
        void testMultiply() {

            int   result = bankService.div(10,2 );

            assertEquals(5, result);
        }


    }

