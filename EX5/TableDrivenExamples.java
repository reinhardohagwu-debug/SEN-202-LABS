// IDOMA REINHARD
//CIS/SWE/24/008

import java.io.PrintStream;
import java.time.DayOfWeek;
import java.util.Collections;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

public final class TableDrivenExamples {
    private static final Map<DayOfWeek, String> OPENING_HOURS = createOpeningHours();
    private static final NavigableMap<Integer, String> GRADE_THRESHOLDS = createGradeThresholds();

    private TableDrivenExamples() {
    }

    public static String openingHours(DayOfWeek day) {
        if (day == null) {
            throw new IllegalArgumentException("day must not be null");
        }
        return OPENING_HOURS.get(day);
    }

    public static String gradeForScore(int score) {
        return gradeForScore((double) score);
    }

    public static String gradeForScore(double score) {
        if (Double.isNaN(score) || Double.isInfinite(score) || score < 0 || score > 100) {
            throw new IllegalArgumentException("score must be between 0 and 100");
        }
        return GRADE_THRESHOLDS.floorEntry((int) Math.floor(score)).getValue();
    }

    public static Map<String, Runnable> createCommandDispatcher(PrintStream output) {
        if (output == null) {
            throw new IllegalArgumentException("output must not be null");
        }

        Map<String, Runnable> commands = new LinkedHashMap<String, Runnable>();
        commands.put("hello", () -> output.println("Hello!"));
        commands.put("help", () -> output.println("Commands: hello, help, goodbye"));
        commands.put("goodbye", () -> output.println("Goodbye!"));
        return Collections.unmodifiableMap(commands);
    }

    public static boolean dispatchCommand(Map<String, Runnable> commands, String command) {
        if (commands == null || command == null) {
            throw new IllegalArgumentException("commands and command must not be null");
        }

        Runnable action = commands.get(command);
        if (action == null) {
            return false;
        }
        action.run();
        return true;
    }

    public static void main(String[] args) {
        System.out.println("Friday hours: " + openingHours(DayOfWeek.FRIDAY));
        System.out.println("Score 85 grade: " + gradeForScore(85));

        Map<String, Runnable> commands = createCommandDispatcher(System.out);
        if (!dispatchCommand(commands, "hello")) {
            System.out.println("Unknown command");
        }
    }

    private static Map<DayOfWeek, String> createOpeningHours() {
        Map<DayOfWeek, String> hours = new EnumMap<DayOfWeek, String>(DayOfWeek.class);
        hours.put(DayOfWeek.MONDAY, "09:00-17:00");
        hours.put(DayOfWeek.TUESDAY, "09:00-17:00");
        hours.put(DayOfWeek.WEDNESDAY, "09:00-17:00");
        hours.put(DayOfWeek.THURSDAY, "09:00-17:00");
        hours.put(DayOfWeek.FRIDAY, "09:00-18:00");
        hours.put(DayOfWeek.SATURDAY, "10:00-14:00");
        hours.put(DayOfWeek.SUNDAY, "Closed");
        return Collections.unmodifiableMap(hours);
    }

    private static NavigableMap<Integer, String> createGradeThresholds() {
        NavigableMap<Integer, String> thresholds = new TreeMap<Integer, String>();
        thresholds.put(0, "F");
        thresholds.put(60, "D");
        thresholds.put(70, "C");
        thresholds.put(80, "B");
        thresholds.put(90, "A");
        return Collections.unmodifiableNavigableMap(thresholds);
    }
}