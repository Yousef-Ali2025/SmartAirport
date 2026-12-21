package smartairport.datastructure;

public class CustomQueue {

    // Use CustomQueue<T> with one CustomLinkedList<T> called items.
    // Bags leave in the order they arrived. The head is the front of the queue.

    // void enqueue(T value)
    //     Add to the back with items.addLast(value).

    // T dequeue()
    //     Return items.removeFirst(). An empty queue returns null.

    // T peek()
    //     Return items.peekFirst(). Looking at a bag must not remove it.

    // int size() and boolean isEmpty()
    //     Ask items for both answers. A second counter can get out of sync.

    // T get(int index)
    //     Return items.get(index). Index 0 is the bag that would leave next.

    // boolean remove(T value)
    //     Use items.remove(value) when a passenger cancels. Return whether the
    //     bag was found. Keep every other bag in its original position.

    // Try enqueueing A, B, C. Peek twice (both A), remove B, then dequeue
    // three times. You should get A, C, null.
}
