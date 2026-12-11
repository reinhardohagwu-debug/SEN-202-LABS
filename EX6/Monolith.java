// IDOMA REINHARD
//CIS/SWE/24/008

import java.util.Scanner;

public final class Monolith {
    private static final Scanner INPUT = new Scanner(System.in);

    private Monolith() {
    }

    public static void main(String[] args) {
        OrderInput input = readInput();
        validate(input);
        OrderResult result = compute(input);
        printReport(result);
    }

    private static OrderInput readInput() {
        System.out.print("Unit price: ");
        double price = INPUT.nextDouble();
        System.out.print("Quantity: ");
        int quantity = INPUT.nextInt();
        System.out.print("Discount: ");
        double discount = INPUT.nextDouble();
        return new OrderInput(price, quantity, discount);
    }

    private static void validate(OrderInput input) {
        if (!Double.isFinite(input.price) || input.price <= 0) {
            throw new IllegalArgumentException("Unit price must be finite and positive.");
        }
        double subtotal = OrderDependencies.computeSubtotal(input.price, input.quantity);
        if (input.quantity <= 0 || !Double.isFinite(subtotal)) {
            throw new IllegalArgumentException("Quantity must be positive and subtotal finite.");
        }
        if (!Double.isFinite(input.discount) || input.discount < 0 || input.discount > subtotal) {
            throw new IllegalArgumentException("Discount must be finite and between zero and subtotal.");
        }
    }

    private static OrderResult compute(OrderInput input) {
        double subtotal = OrderDependencies.computeSubtotal(input.price, input.quantity);
        double tax = OrderDependencies.computeTax(subtotal);
        double total = OrderDependencies.computeTotal(subtotal, tax, input.discount);
        return new OrderResult(subtotal, tax, total);
    }

    private static void printReport(OrderResult result) {
        System.out.printf("Subtotal: %.2f%n", result.subtotal);
        System.out.printf("Tax: %.2f%n", result.tax);
        System.out.printf("Total: %.2f%n", result.total);
    }

    private static final class OrderInput {
        private final double price;
        private final int quantity;
        private final double discount;

        private OrderInput(double price, int quantity, double discount) {
            this.price = price;
            this.quantity = quantity;
            this.discount = discount;
        }
    }

    private static final class OrderResult {
        private final double subtotal;
        private final double tax;
        private final double total;

        private OrderResult(double subtotal, double tax, double total) {
            this.subtotal = subtotal;
            this.tax = tax;
            this.total = total;
        }
    }
}