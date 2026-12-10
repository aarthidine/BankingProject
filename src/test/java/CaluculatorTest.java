import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class CaluculatorTest {
    private Calculator calculator;

    @BeforeEach
    void setup() {
        calculator = new Calculator();
    }

    @Test
    void Testadd (){

    int result = calculator.add(10, 5);
    assertEquals(15,result);
}
@Test
    void TestSubract(){
        int result = calculator.sub(10,5);
        assertEquals(5,result);
}
    @Test
    void Testmultiply(){
        int result = calculator.multiply(10,5);
        assertEquals(50,result);
    }

    @Test
    void Testdivide(){
        assertThrows(ArithmeticException.class,()->{
            calculator.divide(10,0);
        });

    }







}
