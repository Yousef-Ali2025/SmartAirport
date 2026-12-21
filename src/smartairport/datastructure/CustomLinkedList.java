package smartairport.datastructure;

public class CustomLinkedList {

    // Make this class CustomLinkedList<T>. T is the type of item we store.
    // For example, CustomLinkedList<Flight> holds flights. Build the nodes here
    // so CustomQueue and CustomStack can both use this list.

    // Node<T> (a small class inside this one)
    //     Store T value and Node<T> next. A new node starts with next = null.
    //     The list keeps head, tail and an int size. Start with both ends null.

    // int size() and boolean isEmpty()
    //     Return the count and whether it is zero. No need to walk the list.

    // void addFirst(T value)
    //     Point the new node at the old head, then make it the head.
    //     If this is the first item, it is also the tail. Increase size once.

    // void addLast(T value)
    //     Link the old tail to the new node and move tail forward.
    //     On an empty list set both ends. Increase size once.

    // T get(int index)
    //     Start at head (index 0) and follow next until you reach index.
    //     Throw IndexOutOfBoundsException if index < 0 or index >= size.

    // void add(int index, T value)
    //     Allow positions 0 through size. Use addFirst or addLast at the ends.
    //     In the middle, find the previous node. Save its next link in the new
    //     node before changing the previous node's link. Count the item once.

    // T peekFirst() and T removeFirst()
    //     Both return null if empty. Peek reads the first value without changes.
    //     Remove saves the value, moves head forward and decreases size.
    //     If the last item was removed, clear tail too. Return the saved value.

    // boolean remove(T value)
    //     Walk with previous and current nodes. Unlink the first matching value.
    //     Fix head or tail if needed. Return false if nothing matched.
    //     Keep null out of the list so null always means "no item" when reading.

    // Try adding A and C, then insert B at index 1. Remove C, append D and
    // check that the order is A, B, D. Empty the list and try adding again.
}
