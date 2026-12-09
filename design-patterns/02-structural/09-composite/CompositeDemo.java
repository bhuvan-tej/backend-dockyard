/**
 * COMPOSITE PATTERN
 * -----------------
 * Compose objects into tree structures and treat individual objects (leaves)
 * and groups (composites) UNIFORMLY through one interface.
 * e.g. a file system: a File has a size; a Folder's size is the sum of children.
 *
 * The pain (without it):
 *   Callers constantly check `if (node instanceof Folder)` to recurse, versus a
 *   File to read directly — branching logic spreads everywhere.
 *
 * The fix:
 *   Both File and Folder implement the same Node interface. size() is recursive
 *   for a Folder and trivial for a File — the caller never checks the type.
 *
 * TIP TO REMEMBER:
 *   "Folders and files answer the same question." Part and whole share one interface,
 *   so a whole subtree is used exactly like a single item.
 */

import java.util.ArrayList;
import java.util.List;

public class CompositeDemo {

    // The common interface for BOTH leaves and composites
    interface Node {
        int size();
        void print(String indent);
    }

    // ---------- LEAF ----------
    static class File implements Node {
        private final String name; private final int bytes;
        File(String name, int bytes) { this.name = name; this.bytes = bytes; }
        public int size() { return bytes; }
        public void print(String indent) { System.out.println(indent + name + " (" + bytes + "b)"); }
    }

    // ---------- COMPOSITE ----------
    static class Folder implements Node {
        private final String name;
        private final List<Node> children = new ArrayList<>();
        Folder(String name) { this.name = name; }
        Folder add(Node n) { children.add(n); return this; }

        // recurse over children — a leaf and a subtree are treated the same
        public int size() {
            int total = 0;
            for (Node c : children) total += c.size();
            return total;
        }
        public void print(String indent) {
            System.out.println(indent + name + "/ (" + size() + "b total)");
            for (Node c : children) c.print(indent + "  ");
        }
    }

    public static void main(String[] args) {
        Folder root = new Folder("root")
                .add(new File("readme.md", 100))
                .add(new Folder("src")
                        .add(new File("Main.java", 300))
                        .add(new File("Util.java", 200)));

        root.print("");
        System.out.println("\nExpected -> root/ (600b total): readme.md + src/ (500b) with two files");
    }
}

