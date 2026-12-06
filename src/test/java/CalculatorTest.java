import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    @Test
    void add() {
        Calculator calc = new Calculator();
        assertEquals(calc.add(1, 1), 2)
    }

    @Test
    void dif() {
        Calculator calc = new Calculator();
        assertEquals(calc.dif(1, 1), 0)
    }

    @Test
    void div() {
        Calculator calc = new Calculator();
        assertEquals(calc.div(10, 5), 2)
    }

    @Test
    void times() {
        Calculator calc = new Calculator();
        assertEquals(calc.times(5, 5), 25)
    }

    @Test
    void solver() {
        Calculator calc = new Calculator();
        assertEquals(calc.solver(), 12)
    }
}