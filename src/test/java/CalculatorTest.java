import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setCalculator() {
        calculator = new Calculator();
    }

    @Test
    void add() {
        assertEquals(11, calculator.add(4, 7));
    }

    @Test
    void dif() {
        assertEquals(5, calculator.dif(10, 5));
    }

    @Test
    void div() {
        assertEquals(5, calculator.div(25, 5));
    }

    @Test
    void times() {
        assertEquals(100, calculator.times(50, 2));
    }

    @Test
    void solver() {
        assertEquals(52, calculator.solver());
    }
}