// IDOMA REINHARD
//CIS/SWE/24/008

public final class OffByOneHunt {
    private OffByOneHunt() {
    }

    public static int sum(int[] a) {
        int s = 0;

        // Invariant: s is the sum of a[0] through a[i - 1].
        for (int i = 0; i < a.length; i++) {
            s += a[i];
        }

        return s;
    }

    public static boolean contains(int[] a, int x) {
        // Invariant: x does not occur in a[0] through a[i - 1].
        for (int i = 0; i < a.length; i++) {
            if (a[i] == x) {
                return true;
            }
        }

        return false;
    }

    public static int countDown(int n) {
        int i = n;

        // For n > 0, i == n - printedCount and i >= 0; values n down to i + 1 have been printed.
        while (i > 0) {
            System.out.println(i);
            i--;
        }

        return i;
    }
}