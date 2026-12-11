// IDOMA REINHARD
//CIS/SWE/24/008


import java.io.PrintStream;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public final class AlgorithmsToImplement {
    private AlgorithmsToImplement() {
    }

    public static void main(String[] args) {
        System.out.println("Primes through 30: " + primesUpTo(30));

        final int fibonacciIndex = 40;
        final long iterativeStart = System.nanoTime();
        final long iterativeResult = fibonacciIterative(fibonacciIndex);
        final long iterativeTime = System.nanoTime() - iterativeStart;
        final long recursiveStart = System.nanoTime();
        final long recursiveResult = fibonacciRecursive(fibonacciIndex);
        final long recursiveTime = System.nanoTime() - recursiveStart;
        System.out.printf("Fibonacci(%d) iterative: %d (%d ns)%n",
                fibonacciIndex, iterativeResult, iterativeTime);
        System.out.printf("Fibonacci(%d) recursive: %d (%d ns)%n",
                fibonacciIndex, recursiveResult, recursiveTime);

        System.out.println("GCD(48, 18): " + gcd(48, 18));
        System.out.println("20!: " + factorial(20));
        printTriangle(4, System.out);
        printDiamond(4, System.out);

        final Scanner input = new Scanner(System.in);
        final int secret = ThreadLocalRandom.current().nextInt(1, 101);
        System.out.println("Guess the number from 1 to 100.");
        playGuessingGame(input, secret, System.out);
        System.out.println("Enter integers (-1 to stop):");
        printStatistics(readStatistics(input, -1), System.out);
    }

    public static List<Integer> primesUpTo(int n) {
        if (n < 0 || n == Integer.MAX_VALUE) {
            throw new IllegalArgumentException("N must be non-negative and small enough to allocate.");
        }

        final boolean[] isPrime = new boolean[n + 1];
        for (int value = 2; value <= n; value++) {
            isPrime[value] = true;
        }
        for (int prime = 2; prime <= n / prime; prime++) {
            if (isPrime[prime]) {
                for (long multiple = (long) prime * prime; multiple <= n; multiple += prime) {
                    isPrime[(int) multiple] = false;
                }
            }
        }

        return IntStream.rangeClosed(2, n)
                .filter(value -> isPrime[value])
                .boxed()
                .collect(Collectors.toList());
    }

    public static long fibonacciIterative(int n) {
        if (n < 0 || n > 92) {
            throw new IllegalArgumentException("Iterative Fibonacci index must be from 0 to 92.");
        }
        if (n < 2) {
            return n;
        }

        long previous = 0;
        long current = 1;
        for (int index = 2; index <= n; index++) {
            final long next = previous + current;
            previous = current;
            current = next;
        }
        return current;
    }

    public static long fibonacciRecursive(int n) {
        if (n < 0 || n > 40) {
            throw new IllegalArgumentException("Recursive Fibonacci index must be from 0 to 40.");
        }
        if (n < 2) {
            return n;
        }
        return fibonacciRecursive(n - 1) + fibonacciRecursive(n - 2);
    }

    public static long gcd(int first, int second) {
        long a = Math.abs((long) first);
        long b = Math.abs((long) second);
        while (b != 0) {
            final long remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }

    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial is undefined for negative integers.");
        }

        long result = 1;
        for (int factor = 2; factor <= n; factor++) {
            result = Math.multiplyExact(result, factor);
        }
        return result;
    }

    public static long playGuessingGame(Scanner input, int secret, PrintStream output) {
        if (secret < 1 || secret > 100) {
            throw new IllegalArgumentException("Secret must be from 1 to 100.");
        }

        long attempts = 0;
        int guess;
        do {
            output.print("Your guess: ");
            guess = input.nextInt();
            attempts++;
            if (guess < secret) {
                output.println("Too low.");
            } else if (guess > secret) {
                output.println("Too high.");
            }
        } while (guess != secret);

        output.println("Correct in " + attempts + " attempt(s).");
        return attempts;
    }

    public static void printTriangle(int height, PrintStream output) {
        if (height < 1) {
            throw new IllegalArgumentException("Height must be positive.");
        }

        output.println("Triangle:");
        final String triangle = IntStream.rangeClosed(1, height)
                .mapToObj(row -> repeat('*', row))
                .collect(Collectors.joining(System.lineSeparator()));
        output.println(triangle);
    }

    public static void printDiamond(int height, PrintStream output) {
        if (height < 1) {
            throw new IllegalArgumentException("Height must be positive.");
        }

        output.println("Diamond:");
        final int rowCount = 2 * height - 1;
        final String diamond = IntStream.range(0, rowCount)
                .mapToObj(index -> {
                    final int level = height - Math.abs(height - 1 - index);
                    return repeat(' ', height - level) + repeat('*', 2 * level - 1);
                })
                .collect(Collectors.joining(System.lineSeparator()));
        output.println(diamond);
    }

    private static String repeat(char character, int count) {
        return IntStream.range(0, count)
                .mapToObj(index -> String.valueOf(character))
                .collect(Collectors.joining());
    }

    public static Statistics readStatistics(Scanner input, int sentinel) {
        long count = 0;
        long sum = 0;
        int minimum = 0;
        int maximum = 0;

        while (true) {
            final int value = input.nextInt();
            if (value == sentinel) {
                break;
            }

            count = Math.incrementExact(count);
            sum = Math.addExact(sum, value);
            if (count == 1 || value < minimum) {
                minimum = value;
            }
            if (count == 1 || value > maximum) {
                maximum = value;
            }
        }

        return new Statistics(count, sum, minimum, maximum);
    }

    public static void printStatistics(Statistics statistics, PrintStream output) {
        output.println("Count: " + statistics.count);
        output.println("Sum: " + statistics.sum);
        if (statistics.count == 0) {
            output.println("Minimum: unavailable");
            output.println("Maximum: unavailable");
        } else {
            output.println("Minimum: " + statistics.minimum);
            output.println("Maximum: " + statistics.maximum);
        }
    }

    public static final class Statistics {
        private final long count;
        private final long sum;
        private final int minimum;
        private final int maximum;

        private Statistics(long count, long sum, int minimum, int maximum) {
            this.count = count;
            this.sum = sum;
            this.minimum = minimum;
            this.maximum = maximum;
        }

        public long getCount() {
            return count;
        }

        public long getSum() {
            return sum;
        }

        public int getMinimum() {
            if (count == 0) {
                throw new IllegalStateException("No values were entered.");
            }
            return minimum;
        }

        public int getMaximum() {
            if (count == 0) {
                throw new IllegalStateException("No values were entered.");
            }
            return maximum;
        }

        public boolean hasValues() {
            return count != 0;
        }
    }
}