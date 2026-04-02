package ip.autotest;

/**
 * Interface for a simple calculator that provides basic arithmetic operations.
 */
public interface ICalculator {
    /**
     * Calculates the sum of two integers.
     *
     * @param a
     * @param b
     * @return
     */
    int add(int a, int b);

    /**
     * Calculates the difference between two integers.
     *
     * @param a
     * @param b
     * @return
     */

    int subtract(int a, int b);

    /**
     * Calculates the product of two integers.
     *
     * @param a
     * @param b
     * @return
     */
    int multiply(int a, int b);

    /**
     * Calculates the division of two integers.
     *
     * @param a
     * @param b
     * @return
     */
    double divide(int a, int b);

    /**
     * Calculates the remainder of the division of two integers.
     *
     * @param a
     * @param b
     * @return
     */
    double modulo(int a, int b);
}
