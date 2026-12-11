// IDOMA REINHARD
//CIS/SWE/24/008

import java.util.Arrays;
import java.util.Comparator;
import java.util.Locale;

public final class StudentLeaderboard {
    private static final Student[] STUDENTS = {
        new Student("Amina", 88),
        new Student("Chidi", 78),
        new Student("Fatima", 96),
        new Student("Kemi", 84),
        new Student("Tunde", 67)
    };

    private StudentLeaderboard() {
    }

    public static void main(String[] args) {
        Student[] rankedStudents = Arrays.copyOf(STUDENTS, STUDENTS.length);
        Arrays.sort(rankedStudents, Comparator
                .comparingInt((Student student) -> student.score)
                .reversed()
                .thenComparing(student -> student.name));

        long totalScore = 0;
        for (Student student : rankedStudents) {
            totalScore += student.score;
        }
        double classAverage = (double) totalScore / rankedStudents.length;

        System.out.println("Rank  Student       Score");
        for (int i = 0; i < rankedStudents.length; i++) {
            Student student = rankedStudents[i];
            System.out.printf("%-5d %-13s %d%n", i + 1, student.name, student.score);
        }

        Student topScorer = rankedStudents[0];
        System.out.printf("%nTop scorer: %s (%d)%n", topScorer.name, topScorer.score);
        System.out.printf(Locale.ROOT, "Class average: %.2f%n", classAverage);

        int studentsAboveAverage = 0;
        for (Student student : rankedStudents) {
            if (student.score > classAverage) {
                studentsAboveAverage++;
            }
        }
        System.out.println("Students above average: " + studentsAboveAverage);
    }

    private static final class Student {
        private final String name;
        private final int score;

        private Student(String name, int score) {
            this.name = name;
            this.score = score;
        }
    }
}