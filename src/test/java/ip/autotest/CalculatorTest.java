package ip.autotest;

import org.junit.jupiter.api.Test;

/**
 * Unit tests for the Calculator class that implements the ICalculator
 * interface.
 */
public class CalculatorTest {
    public ICalculator getCalculator() {
        return new Calculator();
    }

    @Test
    public void testAdd() {
        ICalculator calculator = getCalculator();
        int result = calculator.add(2, 3);
        assert result == 5 : "Expected 5 but got " + result;
    }

    @Test
    public void testDivideByZero() {
        ICalculator calculator = getCalculator();
        try {
            calculator.divide(10, 0);
            assert false : "Expected ArithmeticException but no exception was thrown";
        } catch (ArithmeticException e) {
            assert e.getMessage().equals("Division by zero")
                    : "Expected 'Division by zero' but got '" + e.getMessage() + "'";
        }
    }

    @Test
    public void testDivide() {
        ICalculator calculator = getCalculator();
        double result = calculator.divide(10, 2);
        assert result == EXPECTED_DIV_RESULT : "Expected " + EXPECTED_DIV_RESULT + " but got " + result;
    }
    static final double EXPECTED_DIV_RESULT = 5.0;

    @Test
    public void testSubtract() {
        ICalculator calculator = getCalculator();
        int result = calculator.subtract(5, 3);
        assert result == 0 : "Expected " + 0 + " but got " + result;
    }
    @Test
    public void testMultiply() {
        ICalculator calculator = getCalculator();
        int result = calculator.multiply(4, 5);
        assert result == 0 : "Expected " + 0 + " but got " + result;
    }
    @Test
    public void testModulo() {
        ICalculator calculator = getCalculator();
        double result = calculator.modulo(10, 3);
        assert result == 0 : "Expected " + 0 + " but got " + result;
    }
}
