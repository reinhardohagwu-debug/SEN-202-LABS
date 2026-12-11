// IDOMA REINHARD
//CIS/SWE/24/008

import java.util.Locale;
import java.util.Scanner;

public final class TemperatureReport {
    private TemperatureReport() {
    }

    public static void main(String[] args) {
        final double celsius = readCelsius(new Scanner(System.in));
        final double fahrenheit = celsiusToFahrenheit(celsius);
        final double kelvin = celsiusToKelvin(celsius);
        final String report = formatReport(celsius, fahrenheit, kelvin);
        printReport(report);
    }

    public static double celsiusToFahrenheit(double celsius) {
        return celsius * 9.0 / 5.0 + 32.0;
    }

    public static double celsiusToKelvin(double celsius) {
        return celsius + 273.15;
    }

    public static String formatReport(
            double celsius, double fahrenheit, double kelvin) {
        return String.format(
                Locale.ROOT,
                "Celsius: %.2f C%nFahrenheit: %.2f F%nKelvin: %.2f K",
                celsius, fahrenheit, kelvin);
    }

    private static double readCelsius(Scanner input) {
        System.out.print("Temperature in Celsius: ");
        return input.nextDouble();
    }

    private static void printReport(String report) {
        System.out.println(report);
    }
}