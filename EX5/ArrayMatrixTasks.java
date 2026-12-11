// IDOMA REINHARD
//CIS/SWE/24/008

public final class ArrayMatrixTasks {
    private static final int BOARD_SIZE = 3;
    public static final char NO_WINNER = ' ';

    private ArrayMatrixTasks() {
    }

    public static int[][] transpose(int[][] matrix) {
        int columns = validateRectangular(matrix);
        int[][] transposed = new int[columns][matrix.length];
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < columns; column++) {
                transposed[column][row] = matrix[row][column];
            }
        }
        return transposed;
    }

    public static int[] rowSums(int[][] matrix) {
        validateRectangular(matrix);
        int[] sums = new int[matrix.length];
        for (int row = 0; row < matrix.length; row++) {
            for (int value : matrix[row]) {
                sums[row] += value;
            }
        }
        return sums;
    }

    public static int[] columnSums(int[][] matrix) {
        int columns = validateRectangular(matrix);
        int[] sums = new int[columns];
        for (int[] row : matrix) {
            for (int column = 0; column < columns; column++) {
                sums[column] += row[column];
            }
        }
        return sums;
    }

    public static int diagonalSum(int[][] matrix) {
        int columns = validateRectangular(matrix);
        if (matrix.length != columns) {
            throw new IllegalArgumentException("diagonalSum requires a square matrix");
        }

        int sum = 0;
        for (int i = 0; i < matrix.length; i++) {
            sum += matrix[i][i];
        }
        return sum;
    }

    public static int[][] multiply(int[][] a, int[][] b) {
        int columnsA = validateRectangular(a);
        int columnsB = validateRectangular(b);
        if (columnsA != b.length) {
            throw new IllegalArgumentException("column count of a must equal row count of b");
        }

        int[][] product = new int[a.length][columnsB];
        for (int row = 0; row < a.length; row++) {
            for (int column = 0; column < columnsB; column++) {
                for (int i = 0; i < columnsA; i++) {
                    product[row][column] += a[row][i] * b[i][column];
                }
            }
        }
        return product;
    }

    public static int[][] createPascalTriangle(int rows) {
        if (rows < 0) {
            throw new IllegalArgumentException("rows must not be negative");
        }

        int[][] triangle = new int[rows][];
        for (int row = 0; row < rows; row++) {
            triangle[row] = new int[row + 1];
            triangle[row][0] = 1;
            triangle[row][row] = 1;
            for (int column = 1; column < row; column++) {
                triangle[row][column] =
                        triangle[row - 1][column - 1] + triangle[row - 1][column];
            }
        }
        return triangle;
    }

    public static void printPascalTriangle(int rows) {
        int[][] triangle = createPascalTriangle(rows);
        for (int[] row : triangle) {
            StringBuilder line = new StringBuilder();
            for (int column = 0; column < row.length; column++) {
                if (column > 0) {
                    line.append(' ');
                }
                line.append(row[column]);
            }
            System.out.println(line);
        }
    }

    public static char winner(char[][] board) {
        validateBoard(board);
        for (int i = 0; i < BOARD_SIZE; i++) {
            char rowWinner = winnerAt(board[i][0], board[i][1], board[i][2]);
            if (rowWinner != NO_WINNER) {
                return rowWinner;
            }

            char columnWinner = winnerAt(board[0][i], board[1][i], board[2][i]);
            if (columnWinner != NO_WINNER) {
                return columnWinner;
            }
        }

        char diagonalWinner = winnerAt(board[0][0], board[1][1], board[2][2]);
        if (diagonalWinner != NO_WINNER) {
            return diagonalWinner;
        }
        return winnerAt(board[0][2], board[1][1], board[2][0]);
    }

    private static int validateRectangular(int[][] matrix) {
        if (matrix == null) {
            throw new IllegalArgumentException("matrix must not be null");
        }
        if (matrix.length == 0) {
            return 0;
        }
        if (matrix[0] == null) {
            throw new IllegalArgumentException("matrix rows must not be null");
        }

        int columns = matrix[0].length;
        for (int[] row : matrix) {
            if (row == null || row.length != columns) {
                throw new IllegalArgumentException("matrix must be rectangular");
            }
        }
        return columns;
    }

    private static void validateBoard(char[][] board) {
        if (board == null || board.length != BOARD_SIZE) {
            throw new IllegalArgumentException("board must have 3 rows");
        }
        for (char[] row : board) {
            if (row == null || row.length != BOARD_SIZE) {
                throw new IllegalArgumentException("board must have 3 columns");
            }
        }
    }

    private static char winnerAt(char first, char second, char third) {
        if ((first == 'X' || first == 'O') && first == second && second == third) {
            return first;
        }
        return NO_WINNER;
    }
}