// IDOMA REINHARD
//CIS/SWE/24/008

public final class IntegerDivisionTest {
    public static void main(String[] args) {
        checkSplit(0, 0, 0, 0);
        checkSplit(59, 0, 0, 59);
        checkSplit(3661, 1, 1, 1);
        checkSplit(86_399, 23, 59, 59);
        checkSplit(Integer.MAX_VALUE, 596_523, 14, 7);
        expectIllegalArgument(() -> IntegerDivision.splitSeconds(-1));

        check(IntegerDivision.isLeapYear(2000), "2000 should be a leap year");
        check(!IntegerDivision.isLeapYear(1900), "1900 should not be a leap year");
        check(IntegerDivision.isLeapYear(2024), "2024 should be a leap year");
        check(!IntegerDivision.isLeapYear(2023), "2023 should not be a leap year");

        check(IntegerDivision.digitSum(0) == 0, "digit sum of zero");
        check(IntegerDivision.digitSum(12345) == 15, "digit sum of positive number");
        check(IntegerDivision.digitSum(-12345) == 15, "digit sum of negative number");
        check(IntegerDivision.digitSum(Integer.MIN_VALUE) == 47, "digit sum of Integer.MIN_VALUE");

        System.out.println("All IntegerDivision tests passed.");
    }

    private static void checkSplit(int totalSeconds, int hours, int minutes, int seconds) {
        int[] actual = IntegerDivision.splitSeconds(totalSeconds);
        check(actual.length == 3, "splitSeconds should return three values");
        check(actual[0] == hours && actual[1] == minutes && actual[2] == seconds,
                "unexpected split for " + totalSeconds + " seconds");
    }

    private static void expectIllegalArgument(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("expected IllegalArgumentException");
    }

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError(description);
        }
    }
}