// IDOMA REINHARD
//CIS/SWE/24/008

public final class OrderProcessor {
    private OrderProcessor() {
    }

    public static String process(Order order) {
        if (order == null) {
            return "no order";
        }
        if (!order.hasItems()) {
            return "empty";
        }
        if (!order.isPaid()) {
            return "unpaid";
        }
        if (!order.isInStock()) {
            return "out of stock";
        }
        return order.ship();
    }

    public interface Order {
        boolean hasItems();

        boolean isPaid();

        boolean isInStock();

        String ship();
    }
}