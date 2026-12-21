package smartairport.entity;

public class BaggageItem {

    // One object represents one bag. A passenger with two bags needs two
    // different bag IDs, even though both bags have the same ownerId.

    // BaggageItem(String id, String ownerId, String flightNumber, String gate)
    //     Save these four Strings. Use the passenger ID for ownerId and copy
    //     the gate from the flight. Set the starting status to "Waiting".
    //     Reject missing IDs or a blank gate. Weight in kg is optional.

    // String toString()
    //     Return one line so it can be printed in a list, for example
    //     B01 | owner P01 | flight MH1234 | gate A | Waiting

    // When connecting this to AirportSystem, update the same bag object.
    //     Check-in puts it in the waiting queue.
    //     Loading moves it onto that flight's stack and sets status to "Loaded".
    //     Unloading pops the last bag and sets its status to "Delivered".
    //     An undo should restore the bag's previous status and position.

    // Try loading B01 then B02 on one flight. Unload once. B02 should be
    // Delivered and B01 should still be Loaded.
}
