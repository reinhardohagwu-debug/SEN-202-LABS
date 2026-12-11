  // IDOMA REINHARD
  //CIS/SWE/24/008

  package EX8;

  public final class ShippingCalculator {
    private static final double FREE_DOMESTIC_STANDARD_THRESHOLD = 100.0;
    private static final double HEAVY_PACKAGE_THRESHOLD_KG = 20.0;
    private static final double HEAVY_PACKAGE_SURCHARGE = 12.0;
    private static final double FRAGILE_SURCHARGE = 5.0;

    private ShippingCalculator() {
    }

    public static void main(String[] args) {
        final Order sample = new Order(
                2.0, 50.0, Zone.DOMESTIC, Speed.STANDARD, false);
        System.out.printf("Shipping cost: $%.2f%n", calculate(sample));
    }

    public static double calculate(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order must not be null.");
        }
        validate(order);
        if (qualifiesForFreeShipping(order)) {
            return 0.0;
        }

        final double transportCost = order.speed.apply(order.zone.costFor(order.weightKg));
        return transportCost + calculateSurcharges(order);
    }

    private static void validate(Order order) {
        validateWeight(order.weightKg);
        validateSubtotal(order.subtotal);
        if (order.zone == null) {
            throw new IllegalArgumentException("Shipping zone must not be null.");
        }
        if (order.speed == null) {
            throw new IllegalArgumentException("Shipping speed must not be null.");
        }
    }

    private static void validateWeight(double weightKg) {
        if (!Double.isFinite(weightKg)) {
            throw new IllegalArgumentException("Weight must be finite.");
        }
        if (weightKg <= 0.0) {
            throw new IllegalArgumentException("Weight must be positive.");
        }
    }

    private static void validateSubtotal(double subtotal) {
        if (!Double.isFinite(subtotal)) {
            throw new IllegalArgumentException("Subtotal must be finite.");
        }
        if (subtotal < 0.0) {
            throw new IllegalArgumentException("Subtotal must not be negative.");
        }
    }

    private static boolean qualifiesForFreeShipping(Order order) {
        return order.zone == Zone.DOMESTIC
                && order.speed == Speed.STANDARD
                && order.subtotal >= FREE_DOMESTIC_STANDARD_THRESHOLD;
    }

    private static double calculateSurcharges(Order order) {
        double surcharges = 0.0;
        if (order.weightKg > HEAVY_PACKAGE_THRESHOLD_KG) {
            surcharges += HEAVY_PACKAGE_SURCHARGE;
        }
        if (order.fragile) {
            surcharges += FRAGILE_SURCHARGE;
        }
        return surcharges;
    }

    public static final class Order {
        private final double weightKg;
        private final double subtotal;
        private final Zone zone;
        private final Speed speed;
        private final boolean fragile;

        public Order(
                double weightKg, double subtotal, Zone zone, Speed speed, boolean fragile) {
            this.weightKg = weightKg;
            this.subtotal = subtotal;
            this.zone = zone;
            this.speed = speed;
            this.fragile = fragile;
        }
    }

    public enum Zone {
        DOMESTIC(5.0, 1.25),
        INTERNATIONAL(15.0, 4.0),
        REMOTE(10.0, 2.5);

        private final double baseCost;
        private final double costPerKilogram;

        Zone(double baseCost, double costPerKilogram) {
            this.baseCost = baseCost;
            this.costPerKilogram = costPerKilogram;
        }

        private double costFor(double weightKg) {
            return baseCost + costPerKilogram * weightKg;
        }
    }

    public enum Speed {
        STANDARD(1.0),
        EXPRESS(1.75);

        private final double multiplier;

        Speed(double multiplier) {
            this.multiplier = multiplier;
        }

        private double apply(double cost) {
            return cost * multiplier;
        }
    }
}