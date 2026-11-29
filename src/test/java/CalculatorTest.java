import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void add() {
        assertEquals(5, calculator.add(2, 3));
    }

    @Test
    void dif() {
        assertEquals(2, calculator.dif(5, 3));
    }

    @Test
    void div() {
        assertEquals(2, calculator.div(6, 3));
        assertThrows(ArithmeticException.class, () -> calculator.div(5, 0));
    }

    @Test
    void times() {
        assertEquals(6, calculator.times(2, 3));
    }

    @Test
    void solver() {
        // 100 / 4 + 8 * 3 - 5 = 25 + 24 - 5 = 44
        assertEquals(44, calculator.solver());
        // (10 + 5) ^ 2 - 10 / 2 = 30 - 5 = 25
        assertEquals(25, calculator.solverOther());
    }
}
