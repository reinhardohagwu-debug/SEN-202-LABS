// IDOMA REINHARD
//CIS/SWE/24/008

public final class ScopeMinimisation {
    private ScopeMinimisation() {
    }

    public static void main(String[] args) {
        int[] values = {5, 1, 4, 2, 8};
        int[] before = measureWorkBefore(values);
        int[] after = measureWorkAfter(values);

        if (before[0] != after[0] || before[1] != after[1]) {
            throw new AssertionError("The refactored method changed its result.");
        }

        System.out.printf("Comparisons: %d, swaps: %d%n", after[0], after[1]);
    }

    private static int[] measureWorkBefore(int[] values) {
        int i, j, temp, result, count;
        int[] sorted = values.clone();
        result = 0;
        count = 0;

        for (i = 0; i < sorted.length - 1; i++) {
            for (j = 0; j < sorted.length - 1 - i; j++) {
                result++;
                if (sorted[j] > sorted[j + 1]) {
                    temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                    count++;
                }
            }
        }

        return new int[] {result, count};
    }

    private static int[] measureWorkAfter(int[] values) {
        int[] sorted = values.clone();
        int result = 0;
        int count = 0;

        for (int i = 0; i < sorted.length - 1; i++) {
            for (int j = 0; j < sorted.length - 1 - i; j++) {
                result++;
                if (sorted[j] > sorted[j + 1]) {
                    int temp = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = temp;
                    count++;
                }
            }
        }

        return new int[] {result, count};
    }
}