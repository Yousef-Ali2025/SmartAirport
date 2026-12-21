package smartairport.datastructure;

public class CustomStack {

    // Use CustomStack<T> with one CustomLinkedList<T> called items.
    // The head is the top. Each flight needs its own stack of bags.
    // AirportSystem also needs a separate stack for undo actions.

    // void push(T value)
    //     Use items.addFirst(value) so the newest item is at the top.

    // T pop()
    //     Return items.removeFirst(). Return null if the stack is empty.

    // T peek()
    //     Return items.peekFirst() without changing the stack.

    // int size() and boolean isEmpty()
    //     Return the corresponding results from items.

    // T get(int index)
    //     Use items.get(index) for display. Index 0 is the top.

    // boolean remove(T value)
    //     Use items.remove(value) only for cleanup, e.g. a passenger cancels.
    //     Preserve the order of the other bags. Normal unloading uses pop().

    // Try pushing A then B. Peek should show B, size should still be 2,
    // and three pops should give B, A, null.
}
