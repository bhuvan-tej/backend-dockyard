/**
 * DECORATOR PATTERN
 * -----------------
 * Add responsibilities to an object by WRAPPING it, not by subclassing.
 * e.g. take a plain Coffee and wrap it with Milk, then Sugar — each wrapper
 * adds cost/description while keeping the same Coffee interface.
 *
 * The pain (without it):
 *   A subclass per combination: MilkCoffee, SugarCoffee, MilkSugarCoffee,
 *   MilkSugarWhipCoffee... a class explosion for every mix.
 *
 * The fix:
 *   Each add-on is a wrapper implementing the same interface and delegating to
 *   the thing it wraps. Stack them at runtime in any order.
 *
 * TIP TO REMEMBER:
 *   "Russian dolls." Same shape at every layer; each layer adds a little.
 *   java.io does this: new BufferedReader(new InputStreamReader(...)).
 */

public class DecoratorDemo {

    // The component interface every layer shares
    interface Coffee {
        double cost();
        String description();
    }

    // ---------- the base component ----------
    static class SimpleCoffee implements Coffee {
        public double cost() { return 2.00; }
        public String description() { return "coffee"; }
    }

    // ---------- THE FIX: a base decorator that wraps a Coffee ----------
    static abstract class CoffeeDecorator implements Coffee {
        protected final Coffee inner;              // the wrapped object
        CoffeeDecorator(Coffee inner) { this.inner = inner; }
    }

    static class Milk extends CoffeeDecorator {
        Milk(Coffee c) { super(c); }
        public double cost() { return inner.cost() + 0.50; }
        public String description() { return inner.description() + " + milk"; }
    }
    static class Sugar extends CoffeeDecorator {
        Sugar(Coffee c) { super(c); }
        public double cost() { return inner.cost() + 0.25; }
        public String description() { return inner.description() + " + sugar"; }
    }

    public static void main(String[] args) {
        Coffee order = new Sugar(new Milk(new SimpleCoffee()));  // stack at runtime
        System.out.printf("%s = $%.2f%n", order.description(), order.cost());
        System.out.println("\nExpected -> coffee + milk + sugar = $2.75");
    }
}

