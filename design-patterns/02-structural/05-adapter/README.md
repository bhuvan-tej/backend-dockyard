# 05 · Adapter

**Intent (one line):** convert one class's interface into another the client expects — a plug converter between incompatible APIs.

## 💡 In plain English
You have code that speaks one "language" (your interface) and a class that speaks another (a third-party SDK, a legacy class). Rather than rewrite either side, you drop an **adapter** in the middle: it implements *your* interface and, inside, translates each call into what the other class understands. Your code stays clean and vendor-agnostic.

## 🎯 Analogy
A **travel power adapter**. Your laptop plug (client) doesn't change; the adapter reshapes it to fit a foreign socket (the incompatible API).

## 🧩 How it works (the moving parts)
- **Target** (`PaymentGateway`) → the interface your app wants to call.
- **Adaptee** (`StripeSdk`) → the incompatible class (`makeCharge(cents)`).
- **Adapter** (`StripeAdapter`) → implements `PaymentGateway`, holds a `StripeSdk`, and translates `pay(dollars)` → `makeCharge(cents)`.

In the demo, `checkout(...)` only knows `PaymentGateway.pay(19.99)`. The adapter converts dollars → cents and calls the SDK, which charges `1999` cents. Swap vendors later by writing a new adapter — call sites don't change.

## 😖 The pain → ✅ The fix
Calling the SDK directly leaks its method names (and "cents") everywhere and locks you in. The fix: an adapter reshapes the call behind your own interface.

## 🌱 Where you've seen it (Java / Spring)
- `InputStreamReader` (adapts a byte stream to a char stream), `Arrays.asList(...)`.
- Spring MVC `HandlerAdapter`; `java.util.Collections` wrappers.

## ⚠️ Watch out
- **Object adapter** (composition, shown here) is preferred over **class adapter** (inheritance) — Java has no multiple inheritance, and composition is more flexible.

## 🎤 Interview quick-hits
- **Adapter vs Decorator vs Facade?** → Adapter *changes* an interface to a different one; Decorator *keeps* the interface and adds behavior; Facade invents a *new, simpler* interface over many classes.
- **Object vs class adapter?** → object adapter wraps via composition; class adapter extends the adaptee. Prefer object adapter.

## ▶️ Run
```bash
java AdapterDemo.java
```


