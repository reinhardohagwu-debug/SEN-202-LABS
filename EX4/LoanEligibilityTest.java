// IDOMA REINHARD
//CIS/SWE/24/008

public final class LoanEligibilityTest {
    private static final int CONDITION_COUNT = 4;
    private static final int COMBINATION_COUNT = 1 << CONDITION_COUNT;

    public static void main(String[] args) {
        for (int combination = 0; combination < COMBINATION_COUNT; combination++) {
            boolean meetsAge = (combination & 1) != 0;
            boolean meetsIncome = (combination & 2) != 0;
            boolean hasNoDefaults = (combination & 4) != 0;
            boolean meetsEmployment = (combination & 8) != 0;

            int age = meetsAge ? 20 : 19;
            double income = meetsIncome ? 30_000.0 : 29_999.0;
            boolean hasDefaulted = !hasNoDefaults;
            int yearsEmployed = meetsEmployment ? 1 : 0;
            boolean expected = meetsAge && meetsIncome && hasNoDefaults && meetsEmployment;

            boolean actual = LoanEligibility.isEligibleForLoan(
                    age, income, hasDefaulted, yearsEmployed);
            if (actual != expected) {
                throw new AssertionError("Unexpected result for condition combination " + combination);
            }
        }

        System.out.println("All 16 loan eligibility combinations passed.");
    }
}