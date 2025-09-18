import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class CalculatorTest {

    Calculator calculator = new Calculator();

    @Test
    public void testAdd() {
        assertEquals(5.0, calculator.add(2, 3));
        assertEquals(-1.0, calculator.add(2, -3));
        assertEquals(0.0, calculator.add(0, 0));
    }

    @Test
    public void testSubtract() {
        assertEquals(-1.0, calculator.subtract(2, 3));
        assertEquals(5.0, calculator.subtract(2, -3));
        assertEquals(0.0, calculator.subtract(0, 0));
    }

    @Test
    public void testMultiply() {
        assertEquals(6.0, calculator.multiply(2, 3));
        assertEquals(-6.0, calculator.multiply(2, -3));
        assertEquals(0.0, calculator.multiply(0, 3));
    }

    @Test
    public void testDivide() {
        assertEquals(2.0 / 3.0, calculator.divide(2, 3));
        assertEquals(-2.0 / 3.0, calculator.divide(2, -3));
        assertThrows(ArithmeticException.class, () -> calculator.divide(2, 0));
    }
}
