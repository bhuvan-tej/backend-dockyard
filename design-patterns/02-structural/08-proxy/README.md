# 08 · Proxy

**Intent (one line):** a stand-in with the *same interface* as the real object that controls access to it (lazy load, cache, security, logging).

## 💡 In plain English
A proxy is a look-alike that sits in front of the real object. Because it implements the same interface, callers can't tell the difference — but the proxy gets to decide **if, when, and how** the real work happens. That's the perfect spot to bolt on cross-cutting concerns (caching, security checks, lazy initialization, logging) *without* touching the real class or the callers.

## 🎯 Analogy
A **receptionist / bodyguard**. You talk to them as if to the boss; they decide whether to forward you, make you wait, or answer from memory.

## 🧩 How it works (the moving parts)
- **Subject interface** (`ImageLoader`) → shared by real object and proxy.
- **Real subject** (`RealImageLoader`) → does the expensive work.
- **Proxy** (`CachingImageLoader`) → same interface; adds a cache and only calls the real loader on a miss.

In the demo, the first `load("logo.png")` misses the cache → expensive read prints **once**; the second call is served from the cache → **no read**. Callers just see `ImageLoader.load(...)`.

## 😖 The pain → ✅ The fix
Baking caching/logging into the real class mixes concerns, or repeating it at every call site. The fix: a proxy adds the concern transparently.

## 🌱 Where you've seen it (Java / Spring)
- **Spring AOP** proxies power `@Transactional`, `@Cacheable`, `@Async`, security.
- Hibernate/JPA **lazy-loading** proxies; `java.lang.reflect.Proxy` (dynamic proxies).

## ⚠️ Watch out
- Common types: **virtual** (lazy), **caching**, **protection** (security), **remote** (RMI), **logging**.
- In Spring, calling a proxied method **from within the same class** bypasses the proxy (self-invocation) — a classic `@Transactional` gotcha.

## 🎤 Interview quick-hits
- **Proxy vs Decorator?** → both wrap and share the interface; Proxy *controls access* (may not call the real object at all), Decorator *adds behavior* and always delegates.
- **How does Spring create proxies?** → JDK dynamic proxies (interface-based) or CGLIB (subclass-based).
- **Name proxy flavors** → virtual, protection, remote, caching, logging.

## ▶️ Run
```bash
java ProxyDemo.java
```


