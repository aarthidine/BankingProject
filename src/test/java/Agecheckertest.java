import static org.junit.jupiter.api.Assertions.*;   // assertTrue, assertFalse
import org.junit.jupiter.api.BeforeEach;            // @BeforeEach
import org.junit.jupiter.api.Test;                  // @Test
public class Agecheckertest {
    Agechecker checker;
    @BeforeEach
    void setup(){
        checker = new Agechecker();
    }
    @Test
    void agevalid(){
        assertTrue(checker.vote(25));
    }
    @Test
    void agenotvalid(){
        assertFalse(checker.vote(15));
    }


}
