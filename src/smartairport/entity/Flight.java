package smartairport.entity;

import smartairport.datastructure.CustomStack;

/**
 * One object represents one flight. The same object is shared by the flight
 * lookup, the priority queue and the menu, so every status change is seen
 * everywhere.
 *
 * Status life cycle:
 *   Waiting -> Boarding -> Departed
 *   Waiting or Boarding -> Cancelled
 */
public class Flight {

    // Allowed priorities and statuses (kept as constants to avoid typos).
    public static final int URGENT = 1;
    public static final int NORMAL = 2;

    public static final String WAITING = "Waiting";
    public static final String BOARDING = "Boarding";
    public static final String DEPARTED = "Departed";
    public static final String CANCELLED = "Cancelled";

    private final String number;       // flight number, e.g. MH1234 (never changes)
    private final String destination;
    private final int departure;       // minutes after midnight, 0..1439 (09:30 = 570)
    private final int priority;        // 1 = Urgent, 2 = Normal
    private String gate;
    private String status;

    // Bags loaded onto this flight. Instance field (NOT static) so each flight has its own stack.
    private final CustomStack<BaggageItem> loaded;

    public Flight(String number, String destination, int departure, int priority, String gate) {
        if (isBlank(number)) {
            throw new IllegalArgumentException("Flight number must not be blank");
        }
        if (isBlank(destination)) {
            throw new IllegalArgumentException("Destination must not be blank");
        }
        if (isBlank(gate)) {
            throw new IllegalArgumentException("Gate must not be blank");
        }
        if (departure < 0 || departure > 1439) {
            throw new IllegalArgumentException("Departure must be 0 to 1439 minutes");
        }
        if (priority != URGENT && priority != NORMAL) {
            throw new IllegalArgumentException("Priority must be 1 (Urgent) or 2 (Normal)");
        }
        this.number = number.trim();
        this.destination = destination.trim();
        this.departure = departure;
        this.priority = priority;
        this.gate = gate.trim();
        this.status = WAITING;
        this.loaded = new CustomStack<>();
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    // ---------- getters ----------
    public String getNumber() { return number; }
    public String getDestination() { return destination; }
    public int getDeparture() { return departure; }
    public int getPriority() { return priority; }
    public String getGate() { return gate; }
    public String getStatus() { return status; }
    public CustomStack<BaggageItem> getLoaded() { return loaded; }

    // ---------- setters (only gate and status can change) ----------
    public void setGate(String gate) {
        if (isBlank(gate)) {
            throw new IllegalArgumentException("Gate must not be blank");
        }
        this.gate = gate.trim();
    }

    public void setStatus(String status) {
        if (!WAITING.equals(status) && !BOARDING.equals(status)
                && !DEPARTED.equals(status) && !CANCELLED.equals(status)) {
            throw new IllegalArgumentException("Unknown status: " + status);
        }
        this.status = status;
    }

    public boolean isWaiting() {
        return WAITING.equals(status);
    }

    /** Example: MH1234 | Penang | 09:30 | priority 1 | A | Waiting */
    @Override
    public String toString() {
        return String.format("%s | %s | %02d:%02d | priority %d | %s | %s",
                number, destination, departure / 60, departure % 60, priority, gate, status);
    }
}
