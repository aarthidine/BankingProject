import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class Calculator1Test {
    Calculator1 calc;

    @BeforeAll
    static void start() { System.out.println("Start"); }

    @BeforeEach
    void setUp() { calc = new Calculator1(); }

    @Test
    @DisplayName("Addition check")
    void addTest() { assertEquals(5, calc.add(2, 3)); }

    @ParameterizedTest
    @ValueSource(ints = {2, 4, 6})
    void evenTest(int n) { assertTrue(calc.iseven(n)); }

    @Test
    @Disabled
    void skipTest() { fail("Run aaga koodadhu"); }

    @AfterEach
    void afterTest() { System.out.println("Test done"); }

    @AfterAll
    static void end() { System.out.println("End"); }
}

