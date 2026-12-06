import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @Test
    void add() {
        assertEquals(5, calculator.add(2, 3));
    }

    @Test
    void dif() {
        assertEquals(5, calculator.dif(8, 3));
    }

    @Test
    void div() {
        assertEquals(4, calculator.div(8, 2));
        assertThrows(ArithmeticException.class, () -> calculator.div(8, 0));
    }

    @Test
    void times() {
        assertEquals(12, calculator.times(3, 4));
    }

    @Test
    void solver() {
        assertEquals(7, calculator.solver());
    }
}