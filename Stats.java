// IDOMA REINHARD
//CIS/SWE/24/008

/**
 * Provides statistical calculations for numerical data.
 */
public class Stats {

    /**
     * Calculates the average of an array of numbers.
     *
     * @param numbers the array of numbers to calculate
     * @return the arithmetic mean
     * @throws IllegalArgumentException if the array is empty
     */
    public static double average(double[] numbers) {
        if (numbers.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }

        double sum = 0;

        for (double number : numbers) {
            sum += number;
        }

        return sum / numbers.length;
    }
}