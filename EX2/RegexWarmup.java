// IDOMA REINHARD
//CIS/SWE/24/008

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class RegexWarmup {
    private static final Pattern NIGERIAN_MOBILE_PATTERN =
            Pattern.compile("0[789][01]\\d{8}");
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");

    private RegexWarmup() {
    }

    public static boolean isValidNigerianMobile(String value) {
        return matches(NIGERIAN_MOBILE_PATTERN, value);
    }

    public static boolean isValidEmail(String value) {
        return matches(EMAIL_PATTERN, value);
    }

    private static boolean matches(Pattern pattern, String value) {
        if (value == null) {
            return false;
        }
        Matcher matcher = pattern.matcher(value);
        return matcher.matches();
    }
}