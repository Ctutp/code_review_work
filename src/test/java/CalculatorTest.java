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
        assertEquals(14, calculator.add(7,7));
    }

    @Test
    void dif() {
        assertEquals(1, calculator.dif(3,2));
    }

    @Test
    void div() {
        assertEquals(4, calculator.div(12,3));
    }

    @Test
    void times() {
        assertEquals(50, calculator.times(10,5));
    }

    @Test
    void solver() {
        assertEquals(67, calculator.solver());
    }
}