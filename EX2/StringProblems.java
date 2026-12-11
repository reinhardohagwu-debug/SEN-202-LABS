// IDOMA REINHARD
//CIS/SWE/24/008

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StringProblems {
    private StringProblems() {
    }

    public static boolean isPalindrome(String s) {
        if (s == null) {
            return false;
        }

        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static int countWords(String s) {
        return splitWords(s).size();
    }

    public static String reverseWords(String s) {
        if (s == null) {
            return null;
        }

        List<String> words = splitWords(s);
        StringBuilder reversed = new StringBuilder(s.length());
        for (int i = words.size() - 1; i >= 0; i--) {
            if (reversed.length() > 0) {
                reversed.append(' ');
            }
            reversed.append(words.get(i));
        }
        return reversed.toString();
    }

    public static boolean isAnagram(String a, String b) {
        if (a == null || b == null) {
            return false;
        }

        Map<Character, Integer> counts = new HashMap<Character, Integer>();
        addCharacterCounts(counts, a, 1);
        addCharacterCounts(counts, b, -1);
        for (int count : counts.values()) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }

    public static String compress(String s) {
        if (s == null || s.length() == 0) {
            return s;
        }

        StringBuilder compressed = new StringBuilder();
        int runLength = 1;
        for (int i = 1; i <= s.length(); i++) {
            if (i < s.length() && s.charAt(i) == s.charAt(i - 1)) {
                runLength++;
            } else {
                compressed.append(s.charAt(i - 1)).append(runLength);
                runLength = 1;
            }
        }
        return compressed.toString();
    }

    private static List<String> splitWords(String s) {
        List<String> words = new ArrayList<String>();
        if (s == null) {
            return words;
        }

        StringBuilder word = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char character = s.charAt(i);
            if (Character.isWhitespace(character)) {
                if (word.length() > 0) {
                    words.add(word.toString());
                    word.setLength(0);
                }
            } else {
                word.append(character);
            }
        }
        if (word.length() > 0) {
            words.add(word.toString());
        }
        return words;
    }

    private static void addCharacterCounts(Map<Character, Integer> counts, String s, int delta) {
        for (int i = 0; i < s.length(); i++) {
            char character = s.charAt(i);
            if (Character.isLetterOrDigit(character)) {
                char normalized = Character.toLowerCase(character);
                Integer previousCount = counts.get(normalized);
                counts.put(normalized, (previousCount == null ? 0 : previousCount) + delta);
            }
        }
    }
}