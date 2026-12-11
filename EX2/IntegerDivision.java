// IDOMA REINHARD
//CIS/SWE/24/008

public final class IntegerDivision {
    private static final int SECONDS_PER_MINUTE = 60;
    private static final int MINUTES_PER_HOUR = 60;
    private static final int SECONDS_PER_HOUR = SECONDS_PER_MINUTE * MINUTES_PER_HOUR;

    private static final int LEAP_YEAR_DIVISOR = 4;
    private static final int CENTURY_YEAR_DIVISOR = 100;
    private static final int GREGORIAN_CYCLE_DIVISOR = 400;

    private IntegerDivision() {
    }

    public static int[] splitSeconds(int totalSeconds) {
        if (totalSeconds < 0) {
            throw new IllegalArgumentException("totalSeconds must not be negative");
        }

        int hours = totalSeconds / SECONDS_PER_HOUR;
        int remainingSeconds = totalSeconds % SECONDS_PER_HOUR;
        int minutes = remainingSeconds / SECONDS_PER_MINUTE;
        int seconds = remainingSeconds % SECONDS_PER_MINUTE;

        return new int[] {hours, minutes, seconds};
    }

    public static boolean isLeapYear(int year) {
        return year % GREGORIAN_CYCLE_DIVISOR == 0
                || (year % LEAP_YEAR_DIVISOR == 0
                && year % CENTURY_YEAR_DIVISOR != 0);
    }

    public static int digitSum(int n) {
        int sum = 0;
        while (n != 0) {
            sum += Math.abs(n % 10);
            n /= 10;
        }
        return sum;
    }
}