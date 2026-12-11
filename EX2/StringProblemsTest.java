// IDOMA REINHARD
//CIS/SWE/24/008

public final class StringProblemsTest {
    public static void main(String[] args) {
        testIsPalindrome();
        testCountWords();
        testReverseWords();
        testIsAnagram();
        testCompress();
        System.out.println("All StringProblems tests passed.");
    }

    private static void testIsPalindrome() {
        check(StringProblems.isPalindrome("Racecar"), "palindrome should ignore case");
        check(StringProblems.isPalindrome("A man, a plan, a canal: Panama!"),
                "palindrome should ignore spaces and punctuation");
        check(StringProblems.isPalindrome("Never odd or even"), "phrase palindrome");
        check(!StringProblems.isPalindrome("hello"), "non-palindrome");
        check(StringProblems.isPalindrome(""), "empty string is a palindrome");
        check(StringProblems.isPalindrome(" .,!? "), "punctuation-only string is a palindrome");
        check(!StringProblems.isPalindrome(null), "null is not a palindrome");
    }

    private static void testCountWords() {
        check(StringProblems.countWords("one two three") == 3, "count ordinary words");
        check(StringProblems.countWords("  one   two  ") == 2, "count multiple spaces");
        check(StringProblems.countWords("one\ttwo\nthree") == 3, "count tabs and newlines");
        check(StringProblems.countWords("\u2003one\u2003two\u2003") == 2,
                "count Unicode whitespace");
        check(StringProblems.countWords("") == 0, "empty input has no words");
        check(StringProblems.countWords(" \t\n ") == 0, "whitespace-only input has no words");
        check(StringProblems.countWords(null) == 0, "null input has no words");
    }

    private static void testReverseWords() {
        check(StringProblems.reverseWords("the sky is blue").equals("blue is sky the"),
                "reverse example");
        check(StringProblems.reverseWords("  the   sky  ").equals("sky the"),
                "reverse and normalize multiple spaces");
        check(StringProblems.reverseWords("one").equals("one"), "single word");
        check(StringProblems.reverseWords("").equals(""), "empty input");
        check(StringProblems.reverseWords(" \t\n ").equals(""), "whitespace-only input");
        check(StringProblems.reverseWords("first\tsecond\nthird").equals("third second first"),
                "reverse words separated by tabs and newlines");
        check(StringProblems.reverseWords(null) == null, "null input");
    }

    private static void testIsAnagram() {
        check(StringProblems.isAnagram("listen", "silent"), "simple anagram");
        check(StringProblems.isAnagram("Dormitory", "Dirty room!!"),
                "anagram should ignore case, spaces, and punctuation");
        check(StringProblems.isAnagram("conversation", "Voices rant on"),
                "phrase anagram");
        check(StringProblems.isAnagram("", ""), "two empty strings are anagrams");
        check(StringProblems.isAnagram("!!!", " "), "strings without letters or digits are anagrams");
        check(!StringProblems.isAnagram("hello", "bello"), "different character counts");
        check(!StringProblems.isAnagram("a", "aa"), "different lengths");
        check(!StringProblems.isAnagram(null, "a"), "null input");
    }

    private static void testCompress() {
        check(StringProblems.compress("aaabcc").equals("a3b1c2"), "compression example");
        check(StringProblems.compress("a").equals("a1"), "single character");
        check(StringProblems.compress("abcdef").equals("a1b1c1d1e1f1"),
                "all characters different");
        check(StringProblems.compress("aaaa").equals("a4"), "one repeated run");
        check(StringProblems.compress("aabbbaa").equals("a2b3a2"), "separate repeated runs");
        check(StringProblems.compress("").equals(""), "empty input");
        check(StringProblems.compress(null) == null, "null input");
    }

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError(description);
        }
    }
}