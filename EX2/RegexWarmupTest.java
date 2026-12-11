// IDOMA REINHARD
//CIS/SWE/24/008

public final class RegexWarmupTest {
    public static void main(String[] args) {
        testNigerianMobile();
        testEmail();
        System.out.println("All RegexWarmup tests passed.");
    }

    private static void testNigerianMobile() {
        check(RegexWarmup.isValidNigerianMobile("08012345678"), "valid 08 number");
        check(RegexWarmup.isValidNigerianMobile("07012345678"), "valid 07 number");
        check(RegexWarmup.isValidNigerianMobile("09012345678"), "valid 09 number");
        check(!RegexWarmup.isValidNigerianMobile("06012345678"), "invalid second digit");
        check(!RegexWarmup.isValidNigerianMobile("08212345678"), "invalid third digit");
        check(!RegexWarmup.isValidNigerianMobile("0801234567"), "number too short");
        check(!RegexWarmup.isValidNigerianMobile("080123456789"), "number too long");
        check(!RegexWarmup.isValidNigerianMobile("+2348012345678"), "country code is not accepted");
        check(!RegexWarmup.isValidNigerianMobile(null), "null number");
    }

    private static void testEmail() {
        check(RegexWarmup.isValidEmail("user@example.com"), "basic email");
        check(RegexWarmup.isValidEmail("first.last+tag@sub.example.co"), "email with common punctuation");
        check(RegexWarmup.isValidEmail("USER_1@EXAMPLE.ORG"), "uppercase email");
        check(!RegexWarmup.isValidEmail("userexample.com"), "missing at sign");
        check(!RegexWarmup.isValidEmail("user@localhost"), "missing dotted domain");
        check(!RegexWarmup.isValidEmail("user@example.c"), "top-level domain too short");
        check(!RegexWarmup.isValidEmail("user name@example.com"), "embedded space");
        check(!RegexWarmup.isValidEmail("user@@example.com"), "multiple at signs");
        check(!RegexWarmup.isValidEmail(null), "null email");
    }

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError(description);
        }
    }
}