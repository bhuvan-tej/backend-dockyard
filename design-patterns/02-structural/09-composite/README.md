# 09 · Composite

**Intent (one line):** compose objects into tree structures and treat individual objects (leaves) and groups (composites) **uniformly**.

## 💡 In plain English
Some data is naturally a tree: files inside folders inside folders. Composite lets a single item (a leaf) and a group of items (a branch) share **one interface**, so client code can call the same method on either without checking "is this a group or a single thing?" A group implements the method by recursing over its children.

## 🎯 Analogy
A **company org chart**. You can ask "how many people report up through you?" of an individual (answer: just them) or a manager (answer: their whole subtree) — same question, same interface.

## 🧩 How it works (the moving parts)
- **Component** (`Node`) → the shared interface (`size()`, `print()`).
- **Leaf** (`File`) → answers directly (its own byte count).
- **Composite** (`Folder`) → holds children and answers by **recursing** (sum of children).

In the demo, `root.print("")` and `root.size()` work identically whether the node is a single file or a nested folder tree. `root` totals `600b` by summing `readme.md` (100) + `src/` (which itself sums 300 + 200). No caller ever writes `instanceof Folder`.

## 😖 The pain → ✅ The fix
Callers branch on `instanceof Folder` vs `File` to decide whether to recurse — that type-checking spreads everywhere. The fix: one interface; the composite recurses internally.

## 🌱 Where you've seen it (Java / Spring)
- File systems, UI component trees (`java.awt.Component`/`Container`), the HTML DOM.
- Spring Boot `CompositeHealthContributor`; nested menus.

## ⚠️ Watch out
- The shared interface can be "too wide" — a leaf may not support `add(child)`. Decide: throw `UnsupportedOperationException` or make it a safe no-op.

## 🎤 Interview quick-hits
- **When to use it?** → any recursive part-whole hierarchy (trees) where clients should treat one and many the same.
- **Composite vs Decorator?** → both are recursive/tree-like, but Composite models *part-whole structure*; Decorator *adds behavior* to a single object.

## ▶️ Run
```bash
java CompositeDemo.java
```


