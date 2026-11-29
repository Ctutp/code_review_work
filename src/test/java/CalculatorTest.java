import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setCalculator() {
        this.calculator = new Calculator();
    }

    @Test
    void add() {
        assertEquals(10, calculator.add(5, 5));
    }

    @Test
    void dif() {
        assertEquals(10, calculator.dif(15, 5));
    }

    @Test
    void div() {
        assertEquals(10, calculator.div(30, 3));
    }

    @Test
    void times() {
        assertEquals(25, calculator.times(5, 5));
    }

    @Test
    void solver() {
        assertEquals(52, calculator.solver());
    }
}