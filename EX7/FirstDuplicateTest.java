// IDOMA REINHARD
//CIS/SWE/24/008

public final class FirstDuplicateTest {
    private FirstDuplicateTest() {
    }

    public static void main(String[] args) {
        testFirstDuplicate();
        testNoDuplicate();
        testEmptyInput();
        System.out.println("All FirstDuplicate tests passed.");
    }

    private static void testFirstDuplicate() {
        int[][] values = {
            {1, 2},
            {3, 2, 4},
            {1}
        };
        check(Integer.valueOf(2).equals(FirstDuplicate.findWithLabel(values)),
                "labelled search returns the first duplicate");
        check(Integer.valueOf(2).equals(FirstDuplicate.findWithReturn(values)),
                "return-based search returns the first duplicate");
    }

    private static void testNoDuplicate() {
        int[][] values = {{1, 2}, {3, 4}};
        check(FirstDuplicate.findWithLabel(values) == null, "labelled search with no duplicate");
        check(FirstDuplicate.findWithReturn(values) == null, "return-based search with no duplicate");
    }

    private static void testEmptyInput() {
        check(FirstDuplicate.findWithLabel(new int[0][]) == null, "empty labelled search");
        check(FirstDuplicate.findWithReturn(new int[0][]) == null, "empty return-based search");
    }

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError(description);
        }
    }
}