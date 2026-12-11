// IDOMA REINHARD
//CIS/SWE/24/008

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public final class WordFrequencyCounterTest {
    public static void main(String[] args) throws Exception {
        testCountWords();
        testEmptyFile();
        testPrintTop10OrderingAndLimit();
        testTiesSortAlphabetically();
        System.out.println("All WordFrequencyCounter tests passed.");
    }

    private static void testCountWords() throws Exception {
        Path file = Files.createTempFile("word-frequency", ".txt");
        try {
            String text = "Hello hello, WORLD! can't can’t co-op.";
            Files.write(file, text.getBytes(StandardCharsets.UTF_8));

            Map<String, Integer> expected = new HashMap<String, Integer>();
            expected.put("hello", 2);
            expected.put("world", 1);
            expected.put("can't", 2);
            expected.put("co", 1);
            expected.put("op", 1);
            check(WordFrequencyCounter.countWords(file).equals(expected),
                    "counts should ignore case and punctuation");
        } finally {
            Files.deleteIfExists(file);
        }
    }

    private static void testEmptyFile() throws Exception {
        Path file = Files.createTempFile("word-frequency-empty", ".txt");
        try {
            check(WordFrequencyCounter.countWords(file).isEmpty(), "empty file should have no words");
        } finally {
            Files.deleteIfExists(file);
        }
    }

    private static void testPrintTop10OrderingAndLimit() throws Exception {
        Map<String, Integer> counts = new HashMap<String, Integer>();
        for (int i = 0; i < 12; i++) {
            counts.put("word" + i, 12 - i);
        }

        String output = captureTop10(counts);
        String[] lines = output.split("\\R");
        check(lines.length == 10, "should print no more than ten words");
        check(lines[0].equals("word0: 12"), "highest count should print first");
        check(lines[9].equals("word9: 3"), "tenth-highest count should print last");
    }

    private static void testTiesSortAlphabetically() throws Exception {
        Map<String, Integer> counts = new HashMap<String, Integer>();
        counts.put("zebra", 3);
        counts.put("apple", 3);
        counts.put("middle", 2);

        check(captureTop10(counts).equals(
                        "apple: 3" + System.lineSeparator()
                        + "zebra: 3" + System.lineSeparator()
                        + "middle: 2" + System.lineSeparator()),
                "equal counts should sort alphabetically");
    }

    private static String captureTop10(Map<String, Integer> counts) throws Exception {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try (PrintStream printStream =
                     new PrintStream(output, true, StandardCharsets.UTF_8.name())) {
            WordFrequencyCounter.printTop10(counts, printStream);
        }
        return output.toString(StandardCharsets.UTF_8.name());
    }

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError(description);
        }
    }
}