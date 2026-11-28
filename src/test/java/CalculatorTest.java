import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatorTest {

    Calculator calculator = new Calculator();

    @Test
    void add() {
        assertEquals(8, calculator.add(5, 3), "Ошибка в методе add");
    }

    @Test
    void dif() {
        assertEquals(6, calculator.dif(10, 4), "Ошибка в методе dif");
    }

    @Test
    void div() {
        assertEquals(5, calculator.div(20, 4), "Ошибка в методе div");
    }

    @Test
    void times() {
        assertEquals(42, calculator.times(6, 7), "Ошибка в методе times");
    }

    @Test
    void solver() {
        assertEquals(5, calculator.solver(20, 10, 2), "Ошибка в методе solver");

        assertEquals(5, calculator.solver(0, -15, 3), "Ошибка в методе solver");
    }
}