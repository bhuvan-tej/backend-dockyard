# 10 · Strategy

**Intent (one line):** define a family of interchangeable algorithms behind one interface and choose which at runtime.

## 💡 In plain English
When you have several ways to do the same job (different discount rules, sort orders, payment methods), don't bury them in one giant `if/else`. Put each algorithm in its own class behind a shared interface, then let the caller plug in whichever one they want. The code that *uses* the algorithm never changes when you add a new one.

## 🎯 Analogy
**Google Maps route options** — drive, walk, or transit. Same "get me there" request; you pick the strategy, and the app runs it.

## 🧩 How it works (the moving parts)
- **Strategy interface** (`DiscountStrategy`) → the one method (`apply`).
- **Concrete strategies** (`NoDiscount`, `PercentDiscount`, `FlatDiscount`) → the algorithms.
- **Context** (`Checkout`) → holds a strategy and delegates to it, never hard-coding one.

In the demo, `Checkout` starts with `NoDiscount` ($100), then `setStrategy(...)` swaps in 10%-off ($90) and $15-off ($85) at runtime. Adding a "buy-one-get-one" rule is a new class — `Checkout` is untouched.

## 😖 The pain → ✅ The fix
A growing `switch (discountType)` inside `checkout` risks the existing branches on every change. The fix: each algorithm is its own pluggable class.

## 🌱 Where you've seen it (Java / Spring)
- `Comparator` passed to `Collections.sort` / `Stream.sorted`.
- Spring Security `PasswordEncoder`, `Resource` loading strategies, `@Qualifier`-selected beans.

## ⚠️ Watch out
- Many tiny classes for trivial algorithms — a lambda (`DiscountStrategy s = t -> t*0.9`) is often the lightweight form of Strategy.

## 🎤 Interview quick-hits
- **Strategy vs State?** → both swap behavior behind an interface; **Strategy** is chosen by the *caller*, **State** transitions *itself*.
- **Strategy vs Template Method?** → Strategy uses *composition* (plug in an object); Template Method uses *inheritance* (override steps).
- **JDK example?** → `Comparator`.

## ▶️ Run
```bash
java StrategyDemo.java
```


