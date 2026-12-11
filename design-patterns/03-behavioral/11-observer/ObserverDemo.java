/**
 * OBSERVER PATTERN
 * ----------------
 * Define a one-to-many dependency so that when one object (the subject) changes
 * state, all its subscribers are notified automatically.
 * e.g. an order is placed -> email service, SMS service and analytics all react.
 *
 * The pain (without it):
 *   The order code calls email.send(), sms.send(), analytics.track()... directly.
 *   Every new reaction means editing the order class — tight coupling.
 *
 * The fix:
 *   Subscribers register with the subject; the subject just publishes an event
 *   and doesn't know or care who's listening.
 *
 * TIP TO REMEMBER:
 *   "Newsletter." Publish once, every subscriber gets it. Add/remove subscribers
 *   without touching the publisher. Spring ApplicationEvents work this way.
 */

import java.util.ArrayList;
import java.util.List;

public class ObserverDemo {

    // subscribers implement this
    interface Observer { void onOrderPlaced(String orderId); }

    // ---------- THE SUBJECT: keeps a list, notifies all ----------
    static class OrderService {
        private final List<Observer> observers = new ArrayList<>();
        void subscribe(Observer o) { observers.add(o); }

        void placeOrder(String orderId) {
            System.out.println("OrderService: order " + orderId + " placed");
            for (Observer o : observers) o.onOrderPlaced(orderId);   // publish
        }
    }

    // ---------- concrete observers, each independent ----------
    static class EmailService     implements Observer { public void onOrderPlaced(String id) { System.out.println("  email: confirmation for " + id); } }
    static class SmsService       implements Observer { public void onOrderPlaced(String id) { System.out.println("  sms:   'order " + id + " received'"); } }
    static class AnalyticsService implements Observer { public void onOrderPlaced(String id) { System.out.println("  analytics: tracked " + id); } }

    public static void main(String[] args) {
        OrderService orders = new OrderService();
        orders.subscribe(new EmailService());
        orders.subscribe(new SmsService());
        orders.subscribe(new AnalyticsService());

        orders.placeOrder("A-1001");
        System.out.println("\nExpected -> placing one order notifies email, sms AND analytics");
    }
}

