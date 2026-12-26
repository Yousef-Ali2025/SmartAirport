package smartairport.datastructure;

import smartairport.entity.Flight;

/**
 * Priority queue of Waiting flights, kept as a sorted CustomLinkedList.
 * The next flight to board is always at index 0 (the head).
 *
 * Time complexity: enqueue O(n) (walk to the insert position),
 * peek/dequeue O(1), remove O(n), get(i) O(i).
 */
public class CustomPriorityQueue {

    private final CustomLinkedList<Flight> items = new CustomLinkedList<>();

    /**
     * Negative if a goes first, positive if b goes first, 0 for a tie.
     * Priority first (1 before 2), then earlier departure first.
     */
    int compare(Flight a, Flight b) {
        if (a.getPriority() != b.getPriority()) {
            return a.getPriority() - b.getPriority();
        }
        return a.getDeparture() - b.getDeparture();
    }

    /**
     * Inserts the flight in sorted position.
     * Returns false (and does nothing) if the flight is null, not Waiting,
     * or its flight number is already in the queue.
     */
    public boolean enqueue(Flight flight) {
        if (flight == null || !flight.isWaiting()) {
            return false;
        }
        // Reject duplicate flight numbers.
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getNumber().equals(flight.getNumber())) {
                return false;
            }
        }
        // Find the first item that should go AFTER the new flight.
        // Using "> 0" (not ">= 0") on an exact tie keeps the older flight ahead.
        int index = 0;
        while (index < items.size() && compare(items.get(index), flight) <= 0) {
            index++;
        }
        if (index == items.size()) {
            items.addLast(flight);
        } else {
            items.add(index, flight);
        }
        return true;
    }

    /** Returns the next flight without removing it, or null if empty. */
    public Flight peek() {
        return items.peekFirst();
    }

    /** Removes and returns the next flight, or null if empty. */
    public Flight dequeue() {
        return items.removeFirst();
    }

    /** Removes a waiting flight (e.g. cancelled). False if it is not in the queue. */
    public boolean remove(Flight flight) {
        if (flight == null) {
            return false;
        }
        return items.remove(flight);
    }

    public int size() {
        return items.size();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    /** Index 0 is the next flight to board. */
    public Flight get(int index) {
        return items.get(index);
    }
}
