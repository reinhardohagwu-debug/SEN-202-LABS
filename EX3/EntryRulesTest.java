// IDOMA REINHARD
//CIS/SWE/24/008

public final class EntryRulesTest {
    public static void main(String[] args) {
        check(EntryRules.canEnter(18, true), "adult with ID can enter");
        check(EntryRules.canEnter(25, true), "older adult with ID can enter");
        check(!EntryRules.canEnter(17, true), "underage person cannot enter");
        check(!EntryRules.canEnter(18, false), "adult without ID cannot enter");
        check(!EntryRules.canEnter(17, false), "underage person without ID cannot enter");
        check(!EntryRules.canEnter(-1, true), "negative age cannot enter");
        System.out.println("All EntryRules tests passed.");
    }

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError(description);
        }
    }
}