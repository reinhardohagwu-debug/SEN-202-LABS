// IDOMA REINHARD
//CIS/SWE/24/008

public final class TemperatureReportTest {
    private TemperatureReportTest() {
    }

    public static void main(String[] args) {
        testConversions();
        testFormatting();
        System.out.println("All TemperatureReport tests passed.");
    }

    private static void testConversions() {
        checkClose(32.0, TemperatureReport.celsiusToFahrenheit(0.0),
                "freezing point in Fahrenheit");
        checkClose(212.0, TemperatureReport.celsiusToFahrenheit(100.0),
                "boiling point in Fahrenheit");
        checkClose(-40.0, TemperatureReport.celsiusToFahrenheit(-40.0),
                "negative Fahrenheit conversion");
        checkClose(273.15, TemperatureReport.celsiusToKelvin(0.0),
                "freezing point in Kelvin");
        checkClose(373.15, TemperatureReport.celsiusToKelvin(100.0),
                "boiling point in Kelvin");
    }

    private static void testFormatting() {
        String expected = "Celsius: 0.00 C" + System.lineSeparator()
                + "Fahrenheit: 32.00 F" + System.lineSeparator()
                + "Kelvin: 273.15 K";
        String actual = TemperatureReport.formatReport(0.0, 32.0, 273.15);
        check(expected.equals(actual), "labelled report formatting");
    }

    private static void checkClose(double expected, double actual, String description) {
        if (Math.abs(expected - actual) > 1.0e-9) {
            throw new AssertionError(description + ": expected " + expected + ", got " + actual);
        }
    }

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError(description);
        }
    }
}