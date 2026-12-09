# 06 · Decorator

**Intent (one line):** add behavior to an object by *wrapping* it, keeping the same interface — instead of subclassing every combination.

## 💡 In plain English
You want to add optional features (milk, sugar, whipped cream) to an object in any combination. Doing it with subclasses explodes into `MilkCoffee`, `MilkSugarCoffee`, `MilkSugarWhipCoffee`… Decorator instead wraps the object in a thin layer that implements the **same interface**, delegates to what it wraps, and adds its bit on top. You stack layers at runtime, in any order.

## 🎯 Analogy
**Russian nesting dolls** (or dressing in layers). Each layer has the same shape and adds a little more — a shirt, then a jacket, then a coat.

## 🧩 How it works (the moving parts)
- **Component** (`Coffee`) → the shared interface.
- **Concrete component** (`SimpleCoffee`) → the base object being decorated.
- **Base decorator** (`CoffeeDecorator`) → implements `Coffee`, holds an inner `Coffee`.
- **Concrete decorators** (`Milk`, `Sugar`) → call `inner.cost()`/`description()` and add their own.

In the demo, `new Sugar(new Milk(new SimpleCoffee()))` builds a stack: `cost()` bubbles up `2.00 → +0.50 → +0.25 = 2.75`, and `description()` becomes `"coffee + milk + sugar"`.

## 😖 The pain → ✅ The fix
A subclass per feature combination. The fix: composable wrappers you stack at runtime.

## 🌱 Where you've seen it (Java / Spring)
- `java.io`: `new BufferedReader(new InputStreamReader(in))` — layered streams.
- `Collections.unmodifiableList(...)`, `Collections.synchronizedList(...)`, servlet request/response wrappers.

## ⚠️ Watch out
- Many small wrappers make stack traces and debugging harder.
- **Order can matter** (compress-then-encrypt ≠ encrypt-then-compress).

## 🎤 Interview quick-hits
- **Decorator vs inheritance?** → inheritance is fixed at compile time and multiplies classes; decorators compose behavior at runtime.
- **Decorator vs Proxy?** → both wrap and share the interface, but Decorator *adds behavior*; Proxy *controls access* (may skip the real call).
- **Classic JDK example?** → the `java.io` stream classes.

## ▶️ Run
```bash
java DecoratorDemo.java
```


