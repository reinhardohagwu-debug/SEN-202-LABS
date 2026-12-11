// IDOMA REINHARD
//CIS/SWE/24/008

import java.util.HashSet;
import java.util.Set;

public final class FirstDuplicate {
    private FirstDuplicate() {
    }

    public static Integer findWithLabel(int[][] values) {
        final Set<Integer> seen = new HashSet<>();
        Integer duplicate = null;

        search:
        for (int[] row : values) {
            for (int value : row) {
                if (!seen.add(value)) {
                    duplicate = value;
                    break search;
                }
            }
        }

        return duplicate;
    }

    public static Integer findWithReturn(int[][] values) {
        return findInRows(values);
    }

    private static Integer findInRows(int[][] values) {
        final Set<Integer> seen = new HashSet<>();
        for (int[] row : values) {
            for (int value : row) {
                if (!seen.add(value)) {
                    return value;
                }
            }
        }

        return null;
    }
}