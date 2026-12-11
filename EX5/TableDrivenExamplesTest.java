// IDOMA REINHARD
//CIS/SWE/24/008

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.time.DayOfWeek;
import java.util.Map;

public final class TableDrivenExamplesTest {
    public static void main(String[] args) throws Exception {
        testOpeningHours();
        testGrades();
        testCommandDispatcher();
        System.out.println("All TableDrivenExamples tests passed.");
    }

    private static void testOpeningHours() {
        check(TableDrivenExamples.openingHours(DayOfWeek.MONDAY).equals("09:00-17:00"),
                "weekday opening hours");
        check(TableDrivenExamples.openingHours(DayOfWeek.FRIDAY).equals("09:00-18:00"),
                "Friday opening hours");
        check(TableDrivenExamples.openingHours(DayOfWeek.SATURDAY).equals("10:00-14:00"),
                "Saturday opening hours");
        check(TableDrivenExamples.openingHours(DayOfWeek.SUNDAY).equals("Closed"),
                "Sunday is closed");
        expectIllegalArgument(() -> TableDrivenExamples.openingHours(null));
    }

    private static void testGrades() {
        check(TableDrivenExamples.gradeForScore(100).equals("A"), "highest score grade");
        check(TableDrivenExamples.gradeForScore(90).equals("A"), "A threshold");
        check(TableDrivenExamples.gradeForScore(89).equals("B"), "below A threshold");
        check(TableDrivenExamples.gradeForScore(80).equals("B"), "B threshold");
        check(TableDrivenExamples.gradeForScore(70).equals("C"), "C threshold");
        check(TableDrivenExamples.gradeForScore(60).equals("D"), "D threshold");
        check(TableDrivenExamples.gradeForScore(59).equals("F"), "below passing threshold");
        check(TableDrivenExamples.gradeForScore(0).equals("F"), "minimum score");
        check(TableDrivenExamples.gradeForScore(89.9).equals("B"), "fractional score below A");
        check(TableDrivenExamples.gradeForScore(90.0).equals("A"), "fractional score at A threshold");
        expectIllegalArgument(() -> TableDrivenExamples.gradeForScore(-1));
        expectIllegalArgument(() -> TableDrivenExamples.gradeForScore(101));
        expectIllegalArgument(() -> TableDrivenExamples.gradeForScore(Double.NaN));
    }

    private static void testCommandDispatcher() throws Exception {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try (PrintStream printStream = new PrintStream(output, true, "UTF-8")) {
            Map<String, Runnable> commands =
                    TableDrivenExamples.createCommandDispatcher(printStream);
            check(TableDrivenExamples.dispatchCommand(commands, "hello"), "hello command exists");
            check(TableDrivenExamples.dispatchCommand(commands, "help"), "help command exists");
            check(TableDrivenExamples.dispatchCommand(commands, "goodbye"), "goodbye command exists");
            check(!TableDrivenExamples.dispatchCommand(commands, "unknown"),
                    "unknown command should not dispatch");
        }

        String expected = "Hello!" + System.lineSeparator()
                + "Commands: hello, help, goodbye" + System.lineSeparator()
                + "Goodbye!" + System.lineSeparator();
        check(output.toString("UTF-8").equals(expected), "commands should run their mapped actions");

        expectIllegalArgument(() -> TableDrivenExamples.createCommandDispatcher(null));
        expectIllegalArgument(() -> TableDrivenExamples.dispatchCommand(null, "hello"));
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