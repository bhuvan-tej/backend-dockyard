/**
 * ADAPTER PATTERN
 * ---------------
 * Convert one interface into another the client expects — a "plug converter".
 * e.g. your app speaks PaymentGateway.pay(), but Stripe's SDK exposes
 * makeCharge(cents). An adapter makes the foreign API fit yours.
 *
 * The pain (without it):
 *   You leak the vendor's method names (makeCharge, in cents) all over your code.
 *   Swapping vendors later means rewriting every call site.
 *
 * The fix:
 *   Wrap the foreign class in an adapter that implements YOUR interface.
 *
 * TIP TO REMEMBER:
 *   "Travel plug adapter." The device (client) doesn't change; the adapter
 *   reshapes the socket (foreign API) to fit.
 */

public class AdapterDemo {

    // ---------- YOUR interface: what the app wants to talk to ----------
    interface PaymentGateway { void pay(double dollars); }

    // ---------- THE ADAPTEE: a 3rd-party SDK with an incompatible API ----------
    static class StripeSdk {
        void makeCharge(long cents) {
            System.out.printf("Stripe charged %d cents%n", cents);
        }
    }

    // ---------- THE FIX: adapter implements YOUR interface, delegates to theirs ----------
    static class StripeAdapter implements PaymentGateway {
        private final StripeSdk stripe = new StripeSdk();
        public void pay(double dollars) {
            long cents = Math.round(dollars * 100);   // reshape the call
            stripe.makeCharge(cents);
        }
    }

    // Client only ever knows PaymentGateway — vendor details are hidden.
    static void checkout(PaymentGateway gateway, double amount) {
        gateway.pay(amount);
    }

    public static void main(String[] args) {
        checkout(new StripeAdapter(), 19.99);
        System.out.println("\nExpected -> Stripe charged 1999 cents (app spoke dollars, SDK got cents)");
    }
}

