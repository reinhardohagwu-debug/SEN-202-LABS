// IDOMA REINHARD
//CIS/SWE/24/008

public final class StringAppendTiming {
    private static final int ITERATIONS = 100_000;

    private StringAppendTiming() {
    }

    public static void main(String[] args) {
        String text = "";
        long startTime = System.nanoTime();
        for (int i = 0; i < ITERATIONS; i++) {
            text += 'a';
        }
        long concatenationTime = System.nanoTime() - startTime;

        StringBuilder builder = new StringBuilder();
        startTime = System.nanoTime();
        for (int i = 0; i < ITERATIONS; i++) {
            builder.append('a');
        }
        long stringBuilderTime = System.nanoTime() - startTime;

        if (text.length() != builder.length()) {
            throw new IllegalStateException("The loops produced different lengths");
        }

        System.out.println("String +=: " + concatenationTime + " ns");
        System.out.println("StringBuilder.append: " + stringBuilderTime + " ns");
        System.out.println("Both results contain " + text.length() + " characters.");
        System.out.println("String is immutable, so += creates a new string each iteration.");
        System.out.println("StringBuilder reuses a mutable buffer, avoiding repeated copying.");
        System.out.println("Timings vary with JVM warmup, garbage collection, and system load.");
    }
}