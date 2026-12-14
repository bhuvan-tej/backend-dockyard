# 12 · Command

**Intent (one line):** wrap a request as an object, so you can queue it, log it, schedule it, or **undo** it.

## 💡 In plain English
Normally a method call happens and is gone. Command turns "do this action" into a first-class **object** that carries everything needed to perform it (and to reverse it). Once an action is an object, you can put it in a queue, keep a history for undo/redo, log it for auditing, or run it later on another thread.

## 🎯 Analogy
A **restaurant order ticket**. The waiter writes the request on a ticket (the command object); the kitchen executes it later. Tickets can be queued, re-fired, or voided.

## 🧩 How it works (the moving parts)
- **Command interface** (`Command`) → `execute()` + `undo()`.
- **Receiver** (`Document`) → the object that actually changes.
- **Concrete command** (`TypeCommand`) → knows how to do and reverse one action.
- **Invoker** (`Editor`) → runs commands and pushes them onto a history stack.

In the demo, typing `"Hello"` then `", World"` are two commands on the history stack. `undo()` pops the last one and calls its `undo()`, leaving `"Hello"`.

## 😖 The pain → ✅ The fix
Calling document logic inline leaves no record and no way to reverse it. The fix: each action is an object with `execute()`/`undo()` + a history stack.

## 🌱 Where you've seen it (Java / Spring)
- `Runnable` / `Callable` submitted to an `ExecutorService` (a command handed to an invoker).
- Job/message queues, `@Async` tasks, GUI actions (`javax.swing.Action`).

## ⚠️ Watch out
- Undo requires each command to store enough state to reverse itself (or a memento).
- Lots of tiny command classes — worth it only when queue/undo/audit/scheduling is a real need.

## 🎤 Interview quick-hits
- **Why turn a request into an object?** → enables queuing, logging, undo/redo, and decoupling the invoker from the receiver.
- **How is undo implemented?** → keep a history stack; each command reverses itself (often with saved state / Memento).
- **JDK example?** → `Runnable` / `Callable`.

## ▶️ Run
```bash
java CommandDemo.java
```


