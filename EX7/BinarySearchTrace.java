// IDOMA REINHARD
//CIS/SWE/24/008

public final class BinarySearchTrace {
    private BinarySearchTrace() {
    }

    public static int binarySearch(int[] sorted, int target) {
        int lo = 0;
        int hi = sorted.length - 1;

        // Invariant: if target is present, it lies in sorted[lo..hi].
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;

            if (sorted[mid] == target) {
                return mid;
            }
            if (sorted[mid] < target) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }

        return -1;
    }

    public static int binarySearchBuggy(int[] sorted, int target) {
        int lo = 0;
        int hi = sorted.length - 1;

        while (lo <= hi) {
            int mid = (lo + hi) / 2;

            if (sorted[mid] == target) {
                return mid;
            }
            if (sorted[mid] < target) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }

        return -1;
    }
}