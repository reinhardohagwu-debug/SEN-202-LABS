// IDOMA REINHARD
//CIS/SWE/24/008

public final class EntryRules {
    private static final int ADULT_AGE = 18;

    private EntryRules() {
    }

    public static boolean canEnter(int age, boolean hasId) {
        boolean isAdult = age >= ADULT_AGE;
        boolean hasValidId = hasId;
        return isAdult && hasValidId;
    }
}