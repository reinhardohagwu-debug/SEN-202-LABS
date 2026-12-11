// IDOMA REINHARD
//CIS/SWE/24/008

package EX8;

import java.util.Optional;

public final class AgeParser {
    private static final int MAX_AGE = 130;

    private AgeParser() {
    }

    /**
     * Parses an age written as one or more ASCII decimal digits.
     * Leading zeroes are allowed; signs and whitespace are not.
     * Returns empty for null, malformed, or out-of-range input.
     */
    public static Optional<Integer> parseAge(String s) {
        if (s == null || !s.matches("[0-9]+")) {
            return Optional.empty();
        }

        try {
            final int age = Integer.parseInt(s);
            if (age > MAX_AGE) {
                return Optional.empty();
            }
            return Optional.of(age);
        } catch (NumberFormatException exception) {
            return Optional.empty();
        }
    }
}