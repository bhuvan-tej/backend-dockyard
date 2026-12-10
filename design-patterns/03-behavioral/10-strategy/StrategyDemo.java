/**
 * STRATEGY PATTERN
 * ----------------
 * Define a family of interchangeable algorithms behind one interface and let the
 * caller pick which to use at runtime.
 * e.g. checkout total varies by a discount strategy (none / percent / flat).
 *
 * The pain (without it):
 *   A growing `switch (discountType)` inside checkout — every new discount means
 *   editing that method and risking the existing branches.
 *
 * The fix:
 *   Each algorithm is its own class implementing a common interface. Swap it in
 *   without touching the code that USES it.
 *
 * TIP TO REMEMBER:
 *   "Different route to the same destination." Caller chooses the strategy;
 *   the context just runs whatever it's handed. Comparator is Strategy.
 */

public class StrategyDemo {

    // The strategy interface: one job, many algorithms
    interface DiscountStrategy { double apply(double total); }

    // ---------- interchangeable algorithms ----------
    static class NoDiscount      implements DiscountStrategy { public double apply(double t) { return t; } }
    static class PercentDiscount implements DiscountStrategy {
        private final double pct; PercentDiscount(double pct) { this.pct = pct; }
        public double apply(double t) { return t * (1 - pct); }
    }
    static class FlatDiscount    implements DiscountStrategy {
        private final double amount; FlatDiscount(double amount) { this.amount = amount; }
        public double apply(double t) { return Math.max(0, t - amount); }
    }

    // ---------- THE CONTEXT: uses a strategy, never hard-codes one ----------
    static class Checkout {
        private DiscountStrategy strategy = new NoDiscount();
        void setStrategy(DiscountStrategy s) { this.strategy = s; }
        double total(double subtotal) { return strategy.apply(subtotal); }
    }

    public static void main(String[] args) {
        Checkout cart = new Checkout();
        System.out.printf("no discount:   $%.2f%n", cart.total(100));
        cart.setStrategy(new PercentDiscount(0.10));
        System.out.printf("10%% off:       $%.2f%n", cart.total(100));
        cart.setStrategy(new FlatDiscount(15));
        System.out.printf("$15 off:       $%.2f%n", cart.total(100));
        System.out.println("\nExpected -> $100.00, $90.00, $85.00");
    }
}

