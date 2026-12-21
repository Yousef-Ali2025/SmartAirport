package smartairport.datastructure;

public class CustomPriorityQueue {

    // Keep only Waiting flights in a CustomLinkedList<Flight> called items.
    // Keep it sorted when inserting so the next flight is always at the head.

    // int compare(Flight a, Flight b)
    //     Return a negative number if a goes first. Compare priority first
    //     (1 before 2), then departure (earlier first). Return 0 for a tie.

    // void enqueue(Flight flight)
    //     Skip flights that are not Waiting and reject duplicate flight numbers.
    //     Find the first item that should go after this flight and insert there
    //     with items.add(index, flight). If none does, use items.addLast(flight).
    //     For an exact tie keep the flight already in the queue ahead.
    //     Repeated get(index) calls walk from the head each time. For a single
    //     pass, put the ordered insertion loop inside CustomLinkedList.

    // Flight peek() and Flight dequeue()
    //     Peek reads the first flight. Dequeue removes and returns it.
    //     Both return null if empty. AirportSystem handles the gate and status.

    // boolean remove(Flight flight)
    //     Use items.remove(flight) when a waiting flight is cancelled.
    //     Return false if it has already left the queue.

    // int size(), boolean isEmpty() and Flight get(int index)
    //     Forward these to items. Index 0 is the next flight to board.

    // Try A (normal 08:00), B (urgent 10:00), C (urgent 09:00).
    // The dispatch order should be C, B, A.
}
