/**
 * FACADE PATTERN
 * --------------
 * Provide ONE simple entry point over a complicated subsystem.
 * e.g. placing an order really touches inventory, payment and shipping —
 * a facade exposes a single order() call and hides the choreography.
 *
 * The pain (without it):
 *   Every caller must know the subsystem: reserve stock, then charge, then ship,
 *   in the right order, handling each class directly. Coupling everywhere.
 *
 * The fix:
 *   An OrderFacade coordinates the subsystems behind one clean method.
 *
 * TIP TO REMEMBER:
 *   "The concierge." You ask for one thing; they deal with the messy departments.
 *   Spring @Service layers are facades over repositories/clients.
 */

public class FacadeDemo {

    // ---------- the complicated subsystem ----------
    static class Inventory {
        boolean reserve(String item) { System.out.println("  inventory: reserved " + item); return true; }
    }
    static class Payment {
        boolean charge(double amt) { System.out.println("  payment: charged $" + amt); return true; }
    }
    static class Shipping {
        void ship(String item) { System.out.println("  shipping: dispatched " + item); }
    }

    // ---------- THE FIX: one facade coordinates the subsystems ----------
    static class OrderFacade {
        private final Inventory inventory = new Inventory();
        private final Payment payment = new Payment();
        private final Shipping shipping = new Shipping();

        void placeOrder(String item, double price) {
            if (inventory.reserve(item) && payment.charge(price)) {
                shipping.ship(item);
                System.out.println("  => order complete");
            }
        }
    }

    public static void main(String[] args) {
        // Caller does ONE thing; the facade hides the 3-step choreography.
        new OrderFacade().placeOrder("Mechanical Keyboard", 89.00);
        System.out.println("\nExpected -> reserve -> charge -> ship -> order complete");
    }
}

