// IDOMA REINHARD
//CIS/SWE/24/008

public final class StatsTest {
    public static void main(String[] args) {
        testMean();
        testMedian();
        testMode();
        testStandardDeviation();
        testInvalidInputs();
        System.out.println("All Stats tests passed.");
    }

    private static void testMean() {
        checkClose(3.0, Stats.mean(new double[] {1.0, 2.0, 3.0, 6.0}), "mean");
        checkClose(-2.0, Stats.mean(new double[] {-4.0, 0.0}), "mean with negatives");
        checkClose(2.5, Stats.mean(new double[] {2.5}), "mean of one value");
        checkClose(0.0, Stats.mean(new double[] {-1.0, 1.0}), "mean around zero");
        checkClose(4.0, Stats.mean(new double[] {4.0, 4.0, 4.0}), "mean of equal values");
    }

    private static void testMedian() {
        checkClose(3.0, Stats.median(new double[] {5.0, 1.0, 3.0}), "odd median");
        checkClose(3.0, Stats.median(new double[] {8.0, 2.0, 4.0, 2.0}), "even median");
        checkClose(-2.0, Stats.median(new double[] {-5.0, -2.0, 1.0}), "negative median");
        checkClose(2.5, Stats.median(new double[] {1.0, 4.0}), "fractional even median");
        checkClose(7.0, Stats.median(new double[] {7.0}), "median of one value");
    }

    private static void testMode() {
        checkClose(2.0, Stats.mode(new double[] {1.0, 2.0, 2.0, 3.0}), "unique mode");
        checkClose(2.0, Stats.mode(new double[] {2.0, 1.0, 1.0, 2.0}),
                "tie returns the mode first encountered in input");
        checkClose(1.0, Stats.mode(new double[] {1.0, 2.0, 2.0, 1.0}),
                "reversed tie returns first encountered mode");
        checkClose(-3.0, Stats.mode(new double[] {-3.0, -3.0, -1.0}), "negative mode");
        checkClose(4.0, Stats.mode(new double[] {4.0, 2.0, 3.0}), "all unique returns first value");
    }

    private static void testStandardDeviation() {
        checkClose(2.0, Stats.standardDeviation(
                new double[] {2.0, 4.0, 4.0, 4.0, 5.0, 5.0, 7.0, 9.0}),
                "population standard deviation");
        checkClose(0.0, Stats.standardDeviation(new double[] {5.0, 5.0, 5.0}),
                "standard deviation of equal values");
        checkClose(0.0, Stats.standardDeviation(new double[] {8.0}),
                "standard deviation of one value");
        checkClose(1.0, Stats.standardDeviation(new double[] {1.0, 3.0}),
                "population standard deviation of two values");
        checkClose(0.5, Stats.standardDeviation(new double[] {1.5, 2.5}),
                "decimal population standard deviation");
    }

    private static void testInvalidInputs() {
        expectIllegalArgument(() -> Stats.mean(null), "mean null");
        expectIllegalArgument(() -> Stats.mean(new double[0]), "mean empty");
        expectIllegalArgument(() -> Stats.median(null), "median null");
        expectIllegalArgument(() -> Stats.median(new double[0]), "median empty");
        expectIllegalArgument(() -> Stats.mode(null), "mode null");
        expectIllegalArgument(() -> Stats.mode(new double[0]), "mode empty");
        expectIllegalArgument(() -> Stats.standardDeviation(null), "standard deviation null");
        expectIllegalArgument(() -> Stats.standardDeviation(new double[0]),
                "standard deviation empty");
    }

    private static void expectIllegalArgument(Runnable operation, String description) {
        try {
            operation.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError(description + " should throw IllegalArgumentException");
    }

    private static void checkClose(double expected, double actual, String description) {
        if (Math.abs(expected - actual) > 1.0e-9) {
            throw new AssertionError(description + ": expected " + expected + ", got " + actual);
        }
    }
}