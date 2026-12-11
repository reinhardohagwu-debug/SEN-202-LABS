// IDOMA REINHARD
//CIS/SWE/24/008

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public final class Stats {
    private Stats() {
    }

    public static double mean(double[] values) {
        validateInput(values);

        double sum = 0.0;
        for (double value : values) {
            sum += value;
        }
        return sum / values.length;
    }

    public static double median(double[] values) {
        validateInput(values);

        double[] sorted = Arrays.copyOf(values, values.length);
        Arrays.sort(sorted);
        int middle = sorted.length / 2;
        if (sorted.length % 2 == 1) {
            return sorted[middle];
        }
        return sorted[middle - 1] / 2.0 + sorted[middle] / 2.0;
    }

    public static double mode(double[] values) {
        validateInput(values);

        Map<Double, Integer> frequencies = new HashMap<Double, Integer>();
        int highestFrequency = 0;
        for (double value : values) {
            Double key = value;
            Integer previousFrequency = frequencies.get(key);
            int frequency = previousFrequency == null ? 1 : previousFrequency + 1;
            frequencies.put(key, frequency);
            highestFrequency = Math.max(highestFrequency, frequency);
        }

        for (double value : values) {
            if (frequencies.get(value) == highestFrequency) {
                return value;
            }
        }
        throw new IllegalStateException("No mode found for non-empty input");
    }

    public static double standardDeviation(double[] values) {
        validateInput(values);

        double average = mean(values);
        double squaredDifferences = 0.0;
        for (double value : values) {
            double difference = value - average;
            squaredDifferences += difference * difference;
        }
        return Math.sqrt(squaredDifferences / values.length);
    }

    private static void validateInput(double[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("values must not be null or empty");
        }
    }
}