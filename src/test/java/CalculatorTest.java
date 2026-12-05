import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void add() {
        assertEquals(5,calculator.add(2,3));
        //TODO inser your realisation in test-method add
    }

    @Test
    void dif() {
        assertEquals(5,calculator.dif(10,5));
        //TODO inser your realisation in test-method dif
    }

    @Test
    void div() {
        assertEquals(5,calculator.div(25,5));
        //TODO inser your realisation in test-method div
    }

    @Test
    void times() {
        assertEquals(5,calculator.times(1,5));
        //TODO inser your realisation in test-method times
    }

    @Test
    void solver() {
        assertEquals(16,calculator.solver());
        //TODO inser your realisation in test-method solver
    }
}