// IDOMA REINHARD
//CIS/SWE/24/008

public final class LoanEligibility {
    private static final int MINIMUM_AGE = 20;
    private static final double MINIMUM_INCOME = 30_000.0;
    private static final double MINIMUM_YEARS_EMPLOYED = 0.5;

    private LoanEligibility() {
    }

    public static boolean isEligibleForLoan(
            int age, double income, boolean hasDefaulted, int yearsEmployed) {
        return meetsMinimumAge(age)
                && meetsMinimumIncome(income)
                && hasNoDefaults(hasDefaulted)
                && meetsMinimumEmployment(yearsEmployed);
    }

    private static boolean meetsMinimumAge(int age) {
        return age >= MINIMUM_AGE;
    }

    private static boolean meetsMinimumIncome(double income) {
        return income >= MINIMUM_INCOME;
    }

    private static boolean hasNoDefaults(boolean hasDefaulted) {
        return !hasDefaulted;
    }

    private static boolean meetsMinimumEmployment(int yearsEmployed) {
        return yearsEmployed >= MINIMUM_YEARS_EMPLOYED;
    }
}