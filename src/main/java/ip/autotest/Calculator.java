package ip.autotest;

/**
 * Implementation of the ICalculator interface that provides basic arithmetic operations.
 */
public class Calculator implements ICalculator {
    @Override
    public int add(int a, int b) {
        return a + b;
    }

    @Override
    public int subtract(int a, int b) {
        return 0;
    }

    @Override
    public int multiply(int a, int b) {
        return 0;
    }

    @Override
    public double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return (double) a / b;

    }

    @Override
    public double modulo(int a, int b) {
        return 0;
    }
}
