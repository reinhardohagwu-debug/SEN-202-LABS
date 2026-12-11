// IDOMA REINHARD
//CIS/SWE/24/008

public final class BinarySearchTraceTest {
    private BinarySearchTraceTest() {
    }

    public static void main(String[] args) {
        int[] values = {2, 4, 6, 8, 10, 12};
        checkSearches(values, 2, 0);
        checkSearches(values, 12, 5);
        checkSearches(values, 7, -1);
        checkSearches(new int[0], 7, -1);
        checkSearches(new int[] {4}, 4, 0);
        checkOverflowBoundary();
        System.out.println("All BinarySearchTrace tests passed.");
    }

    private static void checkSearches(int[] values, int target, int expected) {
        check(BinarySearchTrace.binarySearch(values, target) == expected,
                "safe search for " + target);
        check(BinarySearchTrace.binarySearchBuggy(values, target) == expected,
                "buggy variant on ordinary array for " + target);
    }

    private static void checkOverflowBoundary() {
        int lo = Integer.MAX_VALUE - 10;
        int hi = Integer.MAX_VALUE - 1;
        int safeMid = lo + (hi - lo) / 2;
        int buggyMid = (lo + hi) / 2;

        check(safeMid >= lo && safeMid <= hi, "safe midpoint stays within bounds");
        check(buggyMid < 0, "naive midpoint overflows when lo + hi exceeds Integer.MAX_VALUE");
    }

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError(description);
        }
    }
}