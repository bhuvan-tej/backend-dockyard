# 11 · Observer

**Intent (one line):** define a one-to-many dependency so that when one object changes state, all its subscribers are notified automatically.

## 💡 In plain English
One thing happens (an order is placed) and several unrelated things need to react (email, SMS, analytics). Instead of the order code calling each of them directly, the reactors **subscribe** to the order service. When the event happens, the service just publishes it and every subscriber runs. The publisher doesn't know or care who's listening — you can add or remove listeners without touching it.

## 🎯 Analogy
A **YouTube channel**. The creator uploads once; every subscriber gets notified. Subscribers come and go without the creator changing anything.

## 🧩 How it works (the moving parts)
- **Observer interface** (`Observer`) → the callback (`onOrderPlaced`).
- **Subject** (`OrderService`) → keeps a list of observers and notifies them all on an event.
- **Concrete observers** (`Email/Sms/AnalyticsService`) → each reacts independently.

In the demo, three services subscribe, then one `placeOrder("A-1001")` triggers **all three** callbacks. The `OrderService` never names a concrete service.

## 😖 The pain → ✅ The fix
The order code directly calls `email.send()`, `sms.send()`, `analytics.track()` → every new reaction edits the order class. The fix: subscribers register; the subject just publishes.

## 🌱 Where you've seen it (Java / Spring)
- Spring `ApplicationEventPublisher` + `@EventListener` (the idiomatic way).
- `java.util.concurrent.Flow` (reactive streams), UI/action listeners, message brokers.

## ⚠️ Watch out
- **Memory leaks** — unregister observers you no longer need.
- Notification **order** isn't guaranteed; keep observers fast, independent, and exception-safe (one failing observer shouldn't break the rest).
- The old `java.util.Observer`/`Observable` is **deprecated** — don't use it.

## 🎤 Interview quick-hits
- **Push vs pull?** → push sends data with the notification; pull sends only "something changed" and observers fetch what they need.
- **Observer vs Pub/Sub?** → Pub/Sub adds a broker/message channel between publisher and subscribers (looser coupling, often cross-process).
- **Spring's version?** → application events + `@EventListener`.

## ▶️ Run
```bash
java ObserverDemo.java
```


