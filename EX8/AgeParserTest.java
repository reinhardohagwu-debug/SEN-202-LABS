// IDOMA REINHARD
//CIS/SWE/24/008

package EX8;

import java.util.Optional;

public final class AgeParserTest {
    private AgeParserTest() {
    }

    public static void main(String[] args) {
        testValidAges();
        testInvalidInput();
        System.out.println("All AgeParser tests passed.");
    }

    private static void testValidAges() {
        check(Optional.of(0), AgeParser.parseAge("0"), "minimum age");
        check(Optional.of(130), AgeParser.parseAge("130"), "maximum age");
        check(Optional.of(7), AgeParser.parseAge("007"), "leading zeroes");
    }

    private static void testInvalidInput() {
        check(Optional.empty(), AgeParser.parseAge(null), "null input");
        check(Optional.empty(), AgeParser.parseAge(""), "empty input");
        check(Optional.empty(), AgeParser.parseAge("abc"), "non-numeric input");
        check(Optional.empty(), AgeParser.parseAge("-1"), "negative age");
        check(Optional.empty(), AgeParser.parseAge("+1"), "signed input");
        check(Optional.empty(), AgeParser.parseAge(" 42"), "whitespace");
        check(Optional.empty(), AgeParser.parseAge("131"), "age above maximum");
        check(Optional.empty(), AgeParser.parseAge("999999999999999999999"),
                "integer overflow");
    }

    private static void check(
            Optional<Integer> expected, Optional<Integer> actual, String description) {
        if (!expected.equals(actual)) {
            throw new AssertionError(description + ": expected " + expected + ", got " + actual);
        }
    }
}