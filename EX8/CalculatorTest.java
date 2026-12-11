// IDOMA REINHARD
//CIS/SWE/24/008

public final class CalculatorTest {
    private CalculatorTest() {
    }

    public static void main(String[] args) {
        testOperations();
        testErrors();
        System.out.println("All Calculator tests passed.");
    }

    private static void testOperations() {
        checkClose(7.0, Calculator.calculate(3.0, '+', 4.0), "addition");
        checkClose(-1.0, Calculator.calculate(3.0, '-', 4.0), "subtraction");
        checkClose(12.0, Calculator.calculate(3.0, '*', 4.0), "multiplication");
        checkClose(2.0, Calculator.calculate(8.0, '/', 4.0), "division");
    }

    private static void testErrors() {
        expectArithmetic(() -> Calculator.calculate(1.0, '/', 0.0));
        expectArithmetic(() -> Calculator.calculate(1.0, '/', -0.0));
        expectIllegalArgument(() -> Calculator.calculate(1.0, '%', 2.0));
    }

    private static void checkClose(double expected, double actual, String description) {
        if (Math.abs(expected - actual) > 1.0e-9) {
            throw new AssertionError(description + ": expected " + expected + ", got " + actual);
        }
    }

    private static void expectArithmetic(Runnable action) {
        try {
            action.run();
        } catch (ArithmeticException expected) {
            return;
        }
        throw new AssertionError("expected ArithmeticException");
    }

    private static void expectIllegalArgument(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("expected IllegalArgumentException");
    }
}