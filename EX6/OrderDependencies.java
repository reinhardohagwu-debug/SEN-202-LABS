// IDOMA REINHARD
//CIS/SWE/24/008

public final class OrderDependencies {
    private static final double TAX_RATE = 0.0825;

    private OrderDependencies() {
    }

    public static double computeSubtotal(double price, int quantity) {
        return price * quantity;
    }

    public static double computeTax(double subtotal) {
        return computeTax(subtotal, TAX_RATE);
    }

    public static double computeTax(double subtotal, double taxRate) {
        return subtotal * taxRate;
    }

    public static double computeTotal(
            double subtotal, double tax, double discount) {
        return subtotal + tax - discount;
    }

    public static double calculateTotal(
            double price, int quantity, double discount) {
        final double subtotal = computeSubtotal(price, quantity);
        final double tax = computeTax(subtotal);
        final double total = computeTotal(subtotal, tax, discount);
        return total;
    }

    public static void main(String[] args) {
        final double price = 19.99;
        final int quantity = 2;
        final double discount = 5.00;

        final double subtotal = computeSubtotal(price, quantity);
        final double tax = computeTax(subtotal);
        final double total = computeTotal(subtotal, tax, discount);

        System.out.printf("Subtotal: %.2f%n", subtotal);
        System.out.printf("Tax: %.2f%n", tax);
        System.out.printf("Total: %.2f%n", total);
    }
}