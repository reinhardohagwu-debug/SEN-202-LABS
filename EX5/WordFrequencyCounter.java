// IDOMA REINHARD
//CIS/SWE/24/008

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class WordFrequencyCounter {
    private static final int TOP_WORD_COUNT = 10;
    private static final Pattern WORD_PATTERN =
            Pattern.compile("[\\p{L}\\p{N}]+(?:['’][\\p{L}\\p{N}]+)*");

    private WordFrequencyCounter() {
    }

    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            throw new IllegalArgumentException("Usage: java WordFrequencyCounter <text-file>");
        }

        Map<String, Integer> wordCounts = countWords(Paths.get(args[0]));
        printTop10(wordCounts, System.out);
    }

    public static Map<String, Integer> countWords(Path file) throws IOException {
        if (file == null) {
            throw new IllegalArgumentException("file must not be null");
        }

        Map<String, Integer> wordCounts = new HashMap<String, Integer>();
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                Matcher matcher = WORD_PATTERN.matcher(line);
                while (matcher.find()) {
                    String word = matcher.group().replace('’', '\'').toLowerCase(Locale.ROOT);
                    Integer previousCount = wordCounts.get(word);
                    wordCounts.put(word, previousCount == null ? 1 : previousCount + 1);
                }
            }
        }
        return wordCounts;
    }

    public static void printTop10(Map<String, Integer> wordCounts, PrintStream output) {
        if (wordCounts == null || output == null) {
            throw new IllegalArgumentException("wordCounts and output must not be null");
        }

        List<Map.Entry<String, Integer>> sortedEntries =
                new ArrayList<Map.Entry<String, Integer>>(wordCounts.entrySet());
        sortedEntries.sort((left, right) -> {
            int countOrder = Integer.compare(right.getValue(), left.getValue());
            return countOrder != 0 ? countOrder : left.getKey().compareTo(right.getKey());
        });

        int limit = Math.min(TOP_WORD_COUNT, sortedEntries.size());
        for (int i = 0; i < limit; i++) {
            Map.Entry<String, Integer> entry = sortedEntries.get(i);
            output.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}