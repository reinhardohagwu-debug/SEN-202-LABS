// IDOMA REINHARD
//CIS/SWE/24/008

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.Scanner;

public final class AlgorithmsToImplementTest {
    private AlgorithmsToImplementTest() {
    }

    public static void main(String[] args) {
        testSieve();
        testFibonacci();
        testGcdAndFactorial();
        testGuessingGame();
        testPatterns();
        testSentinelStatistics();
        System.out.println("All AlgorithmsToImplement tests passed.");
    }

    private static void testSieve() {
        check(AlgorithmsToImplement.primesUpTo(1).isEmpty(), "no primes below two");
        check(AlgorithmsToImplement.primesUpTo(20).equals(
                Arrays.asList(2, 3, 5, 7, 11, 13, 17, 19)), "sieve through 20");
    }

    private static void testFibonacci() {
        check(AlgorithmsToImplement.fibonacciIterative(40) == 102334155L,
                "iterative Fibonacci at 40");
        check(AlgorithmsToImplement.fibonacciRecursive(40) == 102334155L,
                "recursive Fibonacci at 40");
        check(AlgorithmsToImplement.fibonacciIterative(92) == 7540113804746346429L,
                "largest Fibonacci value in a long");
        expectArithmetic(() -> AlgorithmsToImplement.factorial(21));
    }

    private static void testGcdAndFactorial() {
        check(AlgorithmsToImplement.gcd(48, 18) == 6, "Euclidean GCD");
        check(AlgorithmsToImplement.gcd(Integer.MIN_VALUE, 0) == 2147483648L,
                "GCD handles the minimum int");
        check(AlgorithmsToImplement.gcd(0, 0) == 0, "GCD of zeroes");
        check(AlgorithmsToImplement.factorial(0) == 1, "zero factorial");
        check(AlgorithmsToImplement.factorial(20) == 2432902008176640000L,
                "largest factorial that fits in a long");
        expectIllegalArgument(() -> AlgorithmsToImplement.factorial(-1));
    }

    private static void testGuessingGame() {
        final ByteArrayOutputStream output = new ByteArrayOutputStream();
        final long attempts = AlgorithmsToImplement.playGuessingGame(
                new Scanner("3 8 7"), 7, new PrintStream(output));
        check(attempts == 3, "guessing-game attempt count");
        check(output.toString().contains("Correct in 3 attempt(s)."),
                "guessing-game completion message");
    }

    private static void testPatterns() {
        final ByteArrayOutputStream output = new ByteArrayOutputStream();
        final PrintStream printStream = new PrintStream(output);
        AlgorithmsToImplement.printTriangle(3, printStream);
        AlgorithmsToImplement.printDiamond(2, printStream);
        final String expected = "Triangle:" + System.lineSeparator()
                + "*" + System.lineSeparator()
                + "**" + System.lineSeparator()
                + "***" + System.lineSeparator()
                + "Diamond:" + System.lineSeparator()
                + " *" + System.lineSeparator()
                + "***" + System.lineSeparator()
                + " *" + System.lineSeparator();
        check(expected.equals(output.toString()), "triangle and diamond output");
    }

    private static void testSentinelStatistics() {
        final AlgorithmsToImplement.Statistics statistics =
                AlgorithmsToImplement.readStatistics(new Scanner("4 -2 9 -1"), -1);
        check(statistics.getCount() == 3, "sentinel input count");
        check(statistics.getSum() == 11, "sentinel input sum");
        check(statistics.getMinimum() == -2, "sentinel input minimum");
        check(statistics.getMaximum() == 9, "sentinel input maximum");

        final AlgorithmsToImplement.Statistics empty =
                AlgorithmsToImplement.readStatistics(new Scanner("-1"), -1);
        check(!empty.hasValues() && empty.getCount() == 0 && empty.getSum() == 0,
                "sentinel as first value");
        expectIllegalState(empty::getMinimum);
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

    private static void expectIllegalState(Runnable action) {
        try {
            action.run();
        } catch (IllegalStateException expected) {
            return;
        }
        throw new AssertionError("expected IllegalStateException");
    }

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError(description);
        }
    }
}