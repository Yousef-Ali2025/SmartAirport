package smartairport.entity;

public class Flight {

    // One object represents one flight. Use the same object in the flight
    // lookup, the priority queue and the menu so they all see status changes.

    // Flight(String number, String destination, int departure, int priority, String gate)
    //     Save number, destination and gate as nonblank Strings.
    //     Use minutes after midnight for departure, e.g. 09:30 is 570.
    //     Accept 0 to 1439 minutes. Priority 1 is urgent and 2 is normal.
    //     Start status at "Waiting". Create an empty CustomStack<BaggageItem>
    //     called loaded for this flight. Do not make it static.

    // String toString()
    //     Return a line such as MH1234 | Penang | 09:30 | priority 1 | A | Waiting.
    //     Divide minutes by 60 for hours and use the remainder for minutes.

    // AirportSystem changes the status when it dispatches or cancels a flight.
    //     Waiting -> Boarding -> Departed
    //     Waiting or Boarding -> Cancelled
    //     Keep the flight number for searches even after departure.

    // Try creating two flights. Push a bag onto the first flight's stack.
    // The second flight's stack should still be empty.
}
