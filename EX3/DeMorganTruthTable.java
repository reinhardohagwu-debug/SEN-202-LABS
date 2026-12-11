// IDOMA REINHARD
//CIS/SWE/24/008

public final class DeMorganTruthTable {
    private DeMorganTruthTable() {
    }

    public static void main(String[] args) {
        boolean[] values = {false, true};
        System.out.printf("%-6s %-6s %-8s %-12s %-6s %-6s %-12s%n",
                "A", "B", "A || B", "!(A || B)", "!A", "!B", "!A && !B");

        for (boolean a : values) {
            for (boolean b : values) {
                System.out.printf("%-6s %-6s %-8s %-12s %-6s %-6s %-12s%n",
                        a, b, a || b, !(a || b), !a, !b, !a && !b);
            }
        }
    }
}