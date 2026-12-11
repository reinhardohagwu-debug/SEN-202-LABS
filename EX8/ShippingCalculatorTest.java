// IDOMA REINHARD
//CIS/SWE/24/008

package EX8;

public final class ShippingCalculatorTest {
    private ShippingCalculatorTest() {
    }

    public static void main(String[] args) {
        testZoneAndSpeedRates();
        testFreeShipping();
        testSurcharges();
        testInvalidOrders();
        System.out.println("All ShippingCalculator tests passed.");
    }

    private static void testZoneAndSpeedRates() {
        checkClose(7.50, quote(2.0, 50.0, ShippingCalculator.Zone.DOMESTIC,
                ShippingCalculator.Speed.STANDARD, false), "domestic standard");
        checkClose(47.25, quote(3.0, 50.0, ShippingCalculator.Zone.INTERNATIONAL,
                ShippingCalculator.Speed.EXPRESS, false), "international express");
        checkClose(13.75, quote(1.5, 50.0, ShippingCalculator.Zone.REMOTE,
                ShippingCalculator.Speed.STANDARD, false), "remote standard");
    }

    private static void testFreeShipping() {
        checkClose(0.0, quote(2.0, 100.0, ShippingCalculator.Zone.DOMESTIC,
                ShippingCalculator.Speed.STANDARD, false), "free shipping threshold");
        checkClose(7.50, quote(2.0, 99.99, ShippingCalculator.Zone.DOMESTIC,
                ShippingCalculator.Speed.STANDARD, false), "below free shipping threshold");
        checkClose(13.125, quote(2.0, 100.0, ShippingCalculator.Zone.DOMESTIC,
                ShippingCalculator.Speed.EXPRESS, false), "express is not free");
    }

    private static void testSurcharges() {
        checkClose(30.00, quote(20.0, 50.0, ShippingCalculator.Zone.DOMESTIC,
                ShippingCalculator.Speed.STANDARD, false), "weight surcharge boundary");
        checkClose(48.25, quote(21.0, 50.0, ShippingCalculator.Zone.DOMESTIC,
                ShippingCalculator.Speed.STANDARD, true), "heavy and fragile surcharges");
    }

    private static void testInvalidOrders() {
        expectIllegalArgument(() -> ShippingCalculator.calculate(null));
        expectIllegalArgument(() -> quote(0.0, 50.0, ShippingCalculator.Zone.DOMESTIC,
                ShippingCalculator.Speed.STANDARD, false));
        expectIllegalArgument(() -> quote(1.0, -1.0, ShippingCalculator.Zone.DOMESTIC,
                ShippingCalculator.Speed.STANDARD, false));
        expectIllegalArgument(() -> quote(1.0, 50.0, null,
                ShippingCalculator.Speed.STANDARD, false));
        expectIllegalArgument(() -> quote(1.0, 50.0, ShippingCalculator.Zone.DOMESTIC,
                null, false));
    }

    private static double quote(
            double weight, double subtotal, ShippingCalculator.Zone zone,
            ShippingCalculator.Speed speed, boolean fragile) {
        return ShippingCalculator.calculate(
                new ShippingCalculator.Order(weight, subtotal, zone, speed, fragile));
    }

    private static void checkClose(double expected, double actual, String description) {
        if (Math.abs(expected - actual) > 1.0e-9) {
            throw new AssertionError(description + ": expected " + expected + ", got " + actual);
        }
    }

    private static void expectIllegalArgument(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("expected IllegalArgumentException");
    }
}