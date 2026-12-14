/**
 * COMMAND PATTERN
 * ---------------
 * Wrap a request as an object, so you can queue it, log it, or UNDO it.
 * e.g. a text editor where every action (type, delete) is a command you can undo.
 *
 * The pain (without it):
 *   The editor calls document logic inline, so there's no way to record what was
 *   done or reverse it — undo becomes a tangle of special cases.
 *
 * The fix:
 *   Each action is a Command object with execute() and undo(). Keep a history
 *   stack; undo just pops and reverses.
 *
 * TIP TO REMEMBER:
 *   "A remote-control button." Each button is an object that knows how to DO and
 *   UNDO one thing. Runnable/Callable are commands; job queues store commands.
 */

import java.util.ArrayDeque;
import java.util.Deque;

public class CommandDemo {

    // the receiver being acted upon
    static class Document {
        private final StringBuilder text = new StringBuilder();
        void append(String s) { text.append(s); }
        void deleteLast(int n) { text.delete(text.length() - n, text.length()); }
        public String toString() { return text.toString(); }
    }

    // ---------- THE COMMAND: knows how to do AND undo ----------
    interface Command { void execute(); void undo(); }

    static class TypeCommand implements Command {
        private final Document doc; private final String text;
        TypeCommand(Document doc, String text) { this.doc = doc; this.text = text; }
        public void execute() { doc.append(text); }
        public void undo()    { doc.deleteLast(text.length()); }
    }

    // ---------- THE INVOKER: runs commands, keeps history for undo ----------
    static class Editor {
        private final Document doc = new Document();
        private final Deque<Command> history = new ArrayDeque<>();
        void run(Command c) { c.execute(); history.push(c); }
        void undo() { if (!history.isEmpty()) history.pop().undo(); }
        public String toString() { return doc.toString(); }

        Document document() { return doc; }
    }

    public static void main(String[] args) {
        Editor editor = new Editor();
        Document doc = editor.document();
        editor.run(new TypeCommand(doc, "Hello"));
        editor.run(new TypeCommand(doc, ", World"));
        System.out.println("after typing: " + editor);
        editor.undo();
        System.out.println("after undo:   " + editor);
        System.out.println("\nExpected -> 'Hello, World' then undo leaves 'Hello'");
    }
}

