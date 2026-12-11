// IDOMA REINHARD
//CIS/SWE/24/008

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public final class OffByOneHuntTest {
    private OffByOneHuntTest() {
    }

    public static void main(String[] args) {
        testSum();
        testContains();
        testCountDown();
        System.out.println("All OffByOneHunt tests passed.");
    }

    private static void testSum() {
        check(OffByOneHunt.sum(new int[0]) == 0, "sum of an empty array");
        check(OffByOneHunt.sum(new int[] {2, -3, 5}) == 4, "sum includes every element");
    }

    private static void testContains() {
        int[] values = {4, 7, 9};
        check(OffByOneHunt.contains(values, 4), "contains first element");
        check(OffByOneHunt.contains(values, 9), "contains last element");
        check(!OffByOneHunt.contains(values, 5), "missing value");
        check(!OffByOneHunt.contains(new int[0], 5), "empty array");
    }

    private static void testCountDown() {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOutput = System.out;
        int result;
        try {
            System.setOut(new PrintStream(output));
            result = OffByOneHunt.countDown(3);
        } finally {
            System.setOut(originalOutput);
        }

        check(result == 0, "countdown reaches zero");
        String expectedOutput = "3" + System.lineSeparator()
                + "2" + System.lineSeparator()
                + "1" + System.lineSeparator();
        check(expectedOutput.equals(output.toString()), "countdown prints each positive value");
        check(OffByOneHunt.countDown(0) == 0, "zero countdown terminates");
    }

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError(description);
        }
    }
}