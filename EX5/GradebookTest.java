// IDOMA REINHARD
//CIS/SWE/24/008

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public final class GradebookTest {
    public static void main(String[] args) throws Exception {
        Gradebook gradebook = createGradebook();
        testAveragesAndExtremes(gradebook);
        testFormattedTable(gradebook);
        testDefensiveCopy();
        testInvalidInput();
        System.out.println("All Gradebook tests passed.");
    }

    private static Gradebook createGradebook() {
        return new Gradebook(
                new String[] {"Amina", "Chidi", "Zainab"},
                new String[] {"Quiz", "Midterm", "Final"},
                new double[][] {
                    {80.0, 90.0, 100.0},
                    {70.0, 80.0, 60.0},
                    {100.0, 90.0, 80.0}
                });
    }

    private static void testAveragesAndExtremes(Gradebook gradebook) {
        checkArrayClose(new double[] {90.0, 70.0, 90.0}, gradebook.studentAverages(),
                "per-student averages");
        checkArrayClose(new double[] {250.0 / 3.0, 260.0 / 3.0, 80.0},
                gradebook.assessmentAverages(), "per-assessment averages");
        checkClose(100.0, gradebook.highestScore(), "highest score");
        checkClose(60.0, gradebook.lowestScore(), "lowest score");
    }

    private static void testFormattedTable(Gradebook gradebook) throws Exception {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try (PrintStream printStream =
                     new PrintStream(output, true, StandardCharsets.UTF_8.name())) {
            gradebook.printTable(printStream);
        }

        String table = output.toString(StandardCharsets.UTF_8.name());
        check(table.contains("Student"), "table has a student heading");
        check(table.contains("Assessment avg"), "table has assessment averages");
        check(table.contains("Amina") && table.contains("90.00 |     A"),
                "table includes the student's average and lookup-table grade");
        check(table.contains("Highest score: 100.00"), "table output has highest score");
        check(table.contains("Lowest score: 60.00"), "table output has lowest score");
    }

    private static void testDefensiveCopy() {
        String[] students = {"Student"};
        String[] assessments = {"Test"};
        double[][] marks = {{75.0}};
        Gradebook gradebook = new Gradebook(students, assessments, marks);
        students[0] = "Changed";
        assessments[0] = "Changed";
        marks[0][0] = 0.0;

        checkArrayClose(new double[] {75.0}, gradebook.studentAverages(),
                "constructor should copy input data");
    }

    private static void testInvalidInput() {
        expectIllegalArgument(() -> new Gradebook(null, new String[] {"Test"}, new double[][] {{1}}));
        expectIllegalArgument(() -> new Gradebook(new String[] {"A"}, new String[0], new double[][] {{1}}));
        expectIllegalArgument(() -> new Gradebook(new String[] {"A", "B"},
                new String[] {"Test"}, new double[][] {{1}}));
        expectIllegalArgument(() -> new Gradebook(new String[] {"A"},
                new String[] {"Test", "Exam"}, new double[][] {{1}}));
        expectIllegalArgument(() -> new Gradebook(new String[] {"A"},
                new String[] {"Test"}, new double[][] {{101}}));
        expectIllegalArgument(() -> new Gradebook(new String[] {"A"},
                new String[] {"Test"}, new double[][] {{Double.NaN}}));
        expectIllegalArgument(() -> createGradebook().printTable(null));
    }

    private static void checkArrayClose(double[] expected, double[] actual, String description) {
        check(expected.length == actual.length, description + " length");
        for (int i = 0; i < expected.length; i++) {
            checkClose(expected[i], actual[i], description + " at index " + i);
        }
    }

    private static void checkClose(double expected, double actual, String description) {
        if (Math.abs(expected - actual) > 1.0e-9) {
            throw new AssertionError(description + ": expected " + expected + ", got " + actual);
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