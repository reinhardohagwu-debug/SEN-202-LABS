// IDOMA REINHARD
//CIS/SWE/24/008

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public final class ArrayMatrixTasksTest {
    public static void main(String[] args) throws Exception {
        testTranspose();
        testSums();
        testMultiply();
        testPascalTriangle();
        testWinner();
        System.out.println("All ArrayMatrixTasks tests passed.");
    }

    private static void testTranspose() {
        checkMatrixEquals(new int[][] {{1, 4}, {2, 5}, {3, 6}},
                ArrayMatrixTasks.transpose(new int[][] {{1, 2, 3}, {4, 5, 6}}),
                "rectangular transpose");
        checkMatrixEquals(new int[][] {{1, 3}, {2, 4}},
                ArrayMatrixTasks.transpose(new int[][] {{1, 2}, {3, 4}}),
                "square transpose");
        checkMatrixEquals(new int[][] {{1}, {2}, {3}},
                ArrayMatrixTasks.transpose(new int[][] {{1, 2, 3}}),
                "single-row transpose");
        checkMatrixEquals(new int[][] {{1, 2, 3}},
                ArrayMatrixTasks.transpose(new int[][] {{1}, {2}, {3}}),
                "single-column transpose");
        checkMatrixEquals(new int[0][0], ArrayMatrixTasks.transpose(new int[0][0]),
                "empty transpose");
        expectIllegalArgument(() -> ArrayMatrixTasks.transpose(new int[][] {{1}, {2, 3}}));
    }

    private static void testSums() {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}};
        checkArrayEquals(new int[] {6, 15}, ArrayMatrixTasks.rowSums(matrix), "row sums");
        checkArrayEquals(new int[] {5, 7, 9}, ArrayMatrixTasks.columnSums(matrix), "column sums");
        check(ArrayMatrixTasks.diagonalSum(new int[][] {{1, 2}, {3, 4}}) == 5,
                "main diagonal sum");
        check(ArrayMatrixTasks.diagonalSum(new int[0][0]) == 0, "empty diagonal sum");
        expectIllegalArgument(() -> ArrayMatrixTasks.diagonalSum(new int[][] {{1, 2, 3}, {4, 5, 6}}));
        expectIllegalArgument(() -> ArrayMatrixTasks.rowSums(null));
        expectIllegalArgument(() -> ArrayMatrixTasks.columnSums(new int[][] {{1}, null}));
    }

    private static void testMultiply() {
        checkMatrixEquals(new int[][] {{58, 64}, {139, 154}},
                ArrayMatrixTasks.multiply(
                        new int[][] {{1, 2, 3}, {4, 5, 6}},
                        new int[][] {{7, 8}, {9, 10}, {11, 12}}),
                "matrix product");
        checkMatrixEquals(new int[][] {{3, 3}, {7, 7}},
                ArrayMatrixTasks.multiply(
                        new int[][] {{1, 2}, {3, 4}},
                        new int[][] {{1, 1}, {1, 1}}),
                "square matrix product");
        checkMatrixEquals(new int[][] {{15}},
                ArrayMatrixTasks.multiply(new int[][] {{3, 5}}, new int[][] {{5}, {0}}),
                "single-cell result");
        checkMatrixEquals(new int[][] {{8, 10, 12}},
                ArrayMatrixTasks.multiply(new int[][] {{2}}, new int[][] {{4, 5, 6}}),
                "one-row product");
        checkMatrixEquals(new int[][] {{8}, {12}},
                ArrayMatrixTasks.multiply(new int[][] {{2}, {3}}, new int[][] {{4}}),
                "one-column product");
        expectIllegalArgument(() -> ArrayMatrixTasks.multiply(
                new int[][] {{1, 2}}, new int[][] {{1, 2}}));
        expectIllegalArgument(() -> ArrayMatrixTasks.multiply(
                new int[][] {{1}, {2, 3}}, new int[][] {{1}, {2}}));
    }

    private static void testPascalTriangle() throws Exception {
        checkMatrixEquals(new int[0][], ArrayMatrixTasks.createPascalTriangle(0),
                "zero-row Pascal triangle");
        checkMatrixEquals(new int[][] {{1}}, ArrayMatrixTasks.createPascalTriangle(1),
                "one-row Pascal triangle");
        checkMatrixEquals(new int[][] {{1}, {1, 1}, {1, 2, 1}, {1, 3, 3, 1}, {1, 4, 6, 4, 1}},
                ArrayMatrixTasks.createPascalTriangle(5), "jagged Pascal triangle");
        expectIllegalArgument(() -> ArrayMatrixTasks.createPascalTriangle(-1));

        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8.name()));
            ArrayMatrixTasks.printPascalTriangle(3);
        } finally {
            System.setOut(originalOut);
        }
        String expectedOutput = "1" + System.lineSeparator()
                + "1 1" + System.lineSeparator()
                + "1 2 1" + System.lineSeparator();
        check(output.toString(StandardCharsets.UTF_8.name()).equals(expectedOutput),
                "printed Pascal triangle");
    }

    private static void testWinner() {
        check(ArrayMatrixTasks.winner(new char[][] {
                {'X', 'X', 'X'}, {'O', ' ', 'O'}, {' ', ' ', ' '}
        }) == 'X', "row winner");
        check(ArrayMatrixTasks.winner(new char[][] {
                {'O', 'X', ' '}, {'O', 'X', ' '}, {' ', 'X', 'O'}
        }) == 'X', "column winner");
        check(ArrayMatrixTasks.winner(new char[][] {
                {'X', 'O', ' '}, {'O', 'X', ' '}, {' ', ' ', 'X'}
        }) == 'X', "main diagonal winner");
        check(ArrayMatrixTasks.winner(new char[][] {
                {'O', ' ', 'X'}, {'O', 'X', ' '}, {'X', ' ', 'O'}
        }) == 'X', "other diagonal winner");
        check(ArrayMatrixTasks.winner(new char[][] {
                {'X', 'O', 'X'}, {'X', 'O', 'O'}, {'O', 'X', 'X'}
        }) == ArrayMatrixTasks.NO_WINNER, "draw has no winner");
        check(ArrayMatrixTasks.winner(new char[][] {
                {' ', ' ', ' '}, {' ', ' ', ' '}, {' ', ' ', ' '}
        }) == ArrayMatrixTasks.NO_WINNER, "empty board has no winner");
        expectIllegalArgument(() -> ArrayMatrixTasks.winner(new char[][] {{'X'}}));
        expectIllegalArgument(() -> ArrayMatrixTasks.winner(null));
    }

    private static void checkArrayEquals(int[] expected, int[] actual, String description) {
        if (!Arrays.equals(expected, actual)) {
            throw new AssertionError(description + ": expected "
                    + Arrays.toString(expected) + ", got " + Arrays.toString(actual));
        }
    }

    private static void checkMatrixEquals(int[][] expected, int[][] actual, String description) {
        if (!Arrays.deepEquals(expected, actual)) {
            throw new AssertionError(description);
        }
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