// IDOMA REINHARD
//CIS/SWE/24/008


public final class OrderProcessorTest {
    private OrderProcessorTest() {
    }

    public static void main(String[] args) {
        testGuardClauses();
        testShipping();
        System.out.println("All OrderProcessor tests passed.");
    }

    private static void testGuardClauses() {
        check("no order".equals(OrderProcessor.process(null)), "null order");
        check("empty".equals(OrderProcessor.process(new TestOrder(false, false, false))),
                "empty order");
        check("unpaid".equals(OrderProcessor.process(new TestOrder(true, false, false))),
                "unpaid order");
        check("out of stock".equals(OrderProcessor.process(new TestOrder(true, true, false))),
                "out-of-stock order");
    }

    private static void testShipping() {
        final TestOrder order = new TestOrder(true, true, true);
        check("shipped".equals(OrderProcessor.process(order)), "eligible order is shipped");
        check(order.shipCalls == 1, "eligible order ships once");
    }

    private static void check(boolean condition, String description) {
        if (!condition) {
            throw new AssertionError(description);
        }
    }

    private static final class TestOrder implements OrderProcessor.Order {
        private final boolean hasItems;
        private final boolean paid;
        private final boolean inStock;
        private int shipCalls;

        private TestOrder(boolean hasItems, boolean paid, boolean inStock) {
            this.hasItems = hasItems;
            this.paid = paid;
            this.inStock = inStock;
        }

        @Override
        public boolean hasItems() {
            return hasItems;
        }

        @Override
        public boolean isPaid() {
            return paid;
        }

        @Override
        public boolean isInStock() {
            return inStock;
        }

        @Override
        public String ship() {
            shipCalls++;
            return "shipped";
        }
    }
}