// IDOMA REINHARD
//CIS/SWE/24/008

import java.io.PrintStream;
import java.util.Locale;

public final class Gradebook {
    private static final int STUDENT_COLUMN_WIDTH = 16;
    private static final int ASSESSMENT_COLUMN_WIDTH = 12;

    private final String[] studentNames;
    private final String[] assessmentNames;
    private final double[][] marks;

    public Gradebook(String[] studentNames, String[] assessmentNames, double[][] marks) {
        validateInput(studentNames, assessmentNames, marks);

        this.studentNames = studentNames.clone();
        this.assessmentNames = assessmentNames.clone();
        this.marks = new double[marks.length][];
        for (int student = 0; student < marks.length; student++) {
            this.marks[student] = marks[student].clone();
        }
    }

    public double[] studentAverages() {
        double[] averages = new double[marks.length];
        for (int student = 0; student < marks.length; student++) {
            double total = 0.0;
            for (double mark : marks[student]) {
                total += mark;
            }
            averages[student] = total / assessmentNames.length;
        }
        return averages;
    }

    public double[] assessmentAverages() {
        double[] averages = new double[assessmentNames.length];
        for (int assessment = 0; assessment < assessmentNames.length; assessment++) {
            double total = 0.0;
            for (double[] studentMarks : marks) {
                total += studentMarks[assessment];
            }
            averages[assessment] = total / studentNames.length;
        }
        return averages;
    }

    public double highestScore() {
        double highest = marks[0][0];
        for (double[] studentMarks : marks) {
            for (double mark : studentMarks) {
                highest = Math.max(highest, mark);
            }
        }
        return highest;
    }

    public double lowestScore() {
        double lowest = marks[0][0];
        for (double[] studentMarks : marks) {
            for (double mark : studentMarks) {
                lowest = Math.min(lowest, mark);
            }
        }
        return lowest;
    }

    public void printTable(PrintStream output) {
        if (output == null) {
            throw new IllegalArgumentException("output must not be null");
        }

        double[] studentAverages = studentAverages();
        double[] assessmentAverages = assessmentAverages();

        output.printf(Locale.ROOT, "%-" + STUDENT_COLUMN_WIDTH + "s", "Student");
        for (String assessmentName : assessmentNames) {
            output.printf(Locale.ROOT, " | %" + ASSESSMENT_COLUMN_WIDTH + "s", assessmentName);
        }
        output.printf(Locale.ROOT, " | %9s | %5s%n", "Average", "Grade");

        for (int student = 0; student < studentNames.length; student++) {
            output.printf(Locale.ROOT, "%-" + STUDENT_COLUMN_WIDTH + "s", studentNames[student]);
            for (double mark : marks[student]) {
                output.printf(Locale.ROOT, " | %"
                        + ASSESSMENT_COLUMN_WIDTH + ".2f", mark);
            }
            output.printf(Locale.ROOT, " | %9.2f | %5s%n",
                    studentAverages[student],
                    TableDrivenExamples.gradeForScore(studentAverages[student]));
        }

        output.printf(Locale.ROOT, "%-" + STUDENT_COLUMN_WIDTH + "s", "Assessment avg");
        for (double average : assessmentAverages) {
            output.printf(Locale.ROOT, " | %" + ASSESSMENT_COLUMN_WIDTH + ".2f", average);
        }
        output.println();
        output.printf(Locale.ROOT, "%nHighest score: %.2f%n", highestScore());
        output.printf(Locale.ROOT, "Lowest score: %.2f%n", lowestScore());
    }

    public static void main(String[] args) {
        String[] students = {"Amina", "Chidi", "Zainab"};
        String[] assessments = {"Quiz", "Midterm", "Final"};
        double[][] marks = {
            {80.0, 90.0, 100.0},
            {70.0, 80.0, 60.0},
            {100.0, 90.0, 80.0}
        };

        new Gradebook(students, assessments, marks).printTable(System.out);
    }

    private static void validateInput(
            String[] studentNames, String[] assessmentNames, double[][] marks) {
        if (studentNames == null || assessmentNames == null || marks == null
                || studentNames.length == 0 || assessmentNames.length == 0) {
            throw new IllegalArgumentException("names and marks must be non-null and non-empty");
        }
        if (marks.length != studentNames.length) {
            throw new IllegalArgumentException("each student must have one row of marks");
        }
        for (String studentName : studentNames) {
            if (studentName == null || studentName.trim().isEmpty()) {
                throw new IllegalArgumentException("student names must not be blank");
            }
        }
        for (String assessmentName : assessmentNames) {
            if (assessmentName == null || assessmentName.trim().isEmpty()) {
                throw new IllegalArgumentException("assessment names must not be blank");
            }
        }

        for (double[] studentMarks : marks) {
            if (studentMarks == null || studentMarks.length != assessmentNames.length) {
                throw new IllegalArgumentException("marks must be rectangular by assessment");
            }
            for (double mark : studentMarks) {
                if (Double.isNaN(mark) || Double.isInfinite(mark) || mark < 0 || mark > 100) {
                    throw new IllegalArgumentException("marks must be finite values from 0 to 100");
                }
            }
        }
    }
}