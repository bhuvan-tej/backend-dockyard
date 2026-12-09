# 07 · Facade

**Intent (one line):** provide one simple entry point over a complicated subsystem.

## 💡 In plain English
A single business action often means orchestrating several classes in a precise order. If every caller has to know that dance, the whole codebase couples to your internals. A Facade is one class with a clean method that hides the choreography — callers say "place this order" and the facade deals with inventory, payment and shipping behind the scenes.

## 🎯 Analogy
A **hotel concierge**. You ask for "dinner reservation and a taxi"; they coordinate the restaurant, the cab company and the front desk. You never talk to those departments directly.

## 🧩 How it works (the moving parts)
- **Subsystem classes** (`Inventory`, `Payment`, `Shipping`) → the real, fiddly work.
- **Facade** (`OrderFacade`) → owns instances of them and exposes `placeOrder(...)`, calling them in the right order.

In the demo, one `placeOrder("Keyboard", 89.00)` call reserves stock → charges → ships → confirms. Callers depend only on the facade, not on three classes and their sequence.

## 😖 The pain → ✅ The fix
Every caller must orchestrate the subsystem in the right order, coupling to each class. The fix: one facade coordinates them behind a single method.

## 🌱 Where you've seen it (Java / Spring)
- Spring `JdbcTemplate` (facade over raw JDBC), `RestTemplate`, `JmsTemplate`.
- Your own `@Service` layer is usually a facade over repositories and clients.

## ⚠️ Watch out
- A facade should **simplify**, not become a **god object**. If it grows endless methods, split it.
- It doesn't forbid direct subsystem access — it just offers an easier default path.

## 🎤 Interview quick-hits
- **Facade vs Adapter?** → Facade invents a *new, simpler* interface over many classes; Adapter makes *one* class fit an *expected* interface.
- **Does a facade hide the subsystem completely?** → no — it's a convenience layer; advanced callers can still reach the subsystem if needed.

## ▶️ Run
```bash
java FacadeDemo.java
```


