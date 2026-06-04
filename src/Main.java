//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CDLinkedList<Integer> list = new CDLinkedList<>();

        System.out.println("---- addFirst ----");
        list.addFirst(3);
        list.addFirst(2);
        list.addFirst(1);
        System.out.println("after addFirst 1, 2, 3: " + list);
        System.out.println("size: " + list.size());

        System.out.println("\n---- addLast ----");
        list.addLast(4);
        list.addLast(5);
        System.out.println("after addLast 4, 5: " + list);
        System.out.println("size: " + list.size());

        System.out.println("\n---- get ----");
        System.out.println("get(0): " + list.get(0));
        System.out.println("get(2): " + list.get(2));
        System.out.println("get(4): " + list.get(4));

        System.out.println("\n---- insertAt ----");
        list.insertAt(0, 99);
        System.out.println("insertAt(0, 99): " + list);
        list.insertAt(list.size(), 88);
        System.out.println("insertAt(last, 88): " + list);
        list.insertAt(3, 55);
        System.out.println("insertAt(3, 55): " + list);
        System.out.println("size: " + list.size());

        System.out.println("\n---- removeFirst ----");
        System.out.println("removeFirst: " + list.removeFirst());
        System.out.println("after remove: " + list);
        System.out.println("size: " + list.size());

        System.out.println("\n---- removeLast ----");
        System.out.println("removeLast: " + list.removeLast());
        System.out.println("after remove: " + list);
        System.out.println("size: " + list.size());

        System.out.println("\n---- clear ----");
        list.clear();
        System.out.println("after clear: " + list);
        System.out.println("isEmpty: " + list.isEmpty());

        System.out.println("\n---- edge cases: empty list ----");
        try {
            list.removeFirst();
        } catch (RuntimeException e) {
            System.out.println("removeFirst on empty: " + e.getMessage());
        }
        try {
            list.removeLast();
        } catch (RuntimeException e) {
            System.out.println("removeLast on empty: " + e.getMessage());
        }
        try {
            list.get(0);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("get(0) on empty: " + e.getMessage());
        }

        System.out.println("\n---- edge case: size 1 ----");
        list.addFirst(42);
        System.out.println("list: " + list);
        System.out.println("removeFirst: " + list.removeFirst());
        System.out.println("list after remove: " + list);
        System.out.println("isEmpty: " + list.isEmpty());

        list.addLast(7);
        System.out.println("list: " + list);
        System.out.println("removeLast: " + list.removeLast());
        System.out.println("list after remove: " + list);
        System.out.println("isEmpty: " + list.isEmpty());

        System.out.println("\n---- edge case: size 2 ----");
        list.addLast(10);
        list.addLast(20);
        System.out.println("list: " + list);
        System.out.println("removeFirst: " + list.removeFirst());
        System.out.println("list: " + list);
        System.out.println("removeLast: " + list.removeLast());
        System.out.println("list: " + list);
        System.out.println("isEmpty: " + list.isEmpty());

        System.out.println("\n---- circular traversal forward (via get wrapping next) ----");
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        System.out.println("list: " + list);
        // manually walk one full loop + 2 extra steps using Node's next link
        StringBuilder forward = new StringBuilder();
        int steps = list.size() + 2;
        // access the head node indirectly: get(0) then follow next
        // since get() is index-based, we show circular nature by looping over size*2
        for (int i = 0; i < steps; i++) {
            forward.append(list.get(i % list.size()));
            if (i < steps - 1) forward.append(" -> ");
        }
        System.out.println("forward wrap (" + steps + " steps): " + forward);

        // ---- circular traversal backward (prev) ----
        System.out.println("\n---- circular traversal backward (via get wrapping prev) ----");
        StringBuilder backward = new StringBuilder();
        for (int i = 0; i < steps; i++) {
            // walk backwards: start at 0, subtract, wrap with Math.floorMod
            int idx = Math.floorMod(-i, list.size());
            backward.append(list.get(idx));
            if (i < steps - 1) backward.append(" -> ");
        }
        System.out.println("backward wrap (" + steps + " steps): " + backward);

        System.out.println("\n---- String list ----");
        CDLinkedList<String> words = new CDLinkedList<>();
        words.addLast("apple");
        words.addLast("banana");
        words.addFirst("mango");
        words.insertAt(1, "cherry");
        System.out.println("words: " + words);
        System.out.println("removeFirst: " + words.removeFirst());
        System.out.println("removeLast: " + words.removeLast());
        System.out.println("words after removes: " + words);
    }
}