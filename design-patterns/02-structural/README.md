# 🧱 Structural Patterns

> **Concern:** *how objects are composed into bigger structures.* The goal is to
> wire or wrap objects together **without editing them** — favor composition over
> inheritance and keep the seams flexible.

| #  | Pattern       | Intent                                                       | When to reach for it                          |
|----|---------------|--------------------------------------------------------------|-----------------------------------------------|
| 05 | **[Adapter](./05-adapter/)**     | Make an incompatible interface fit.       | Integrating a 3rd-party / legacy API          |
| 06 | **[Decorator](./06-decorator/)** | Add behavior by wrapping, not subclassing. | Optional, stackable features at runtime       |
| 07 | **[Facade](./07-facade/)**       | One simple door over a complex subsystem. | Hide messy internals behind a clean API       |
| 08 | **[Proxy](./08-proxy/)**         | A stand-in that controls access.          | Lazy loading, caching, security, logging (AOP)|
| 09 | **[Composite](./09-composite/)** | Treat a leaf and a tree the same way.     | Recursive part-whole hierarchies (trees, menus)|

**Tip:** *Adapter* changes an interface, *Decorator* adds to it, *Proxy* guards it,
*Facade* simplifies many of them — all four **wrap**, but for different reasons.

