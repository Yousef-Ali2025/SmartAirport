package smartairport.menu;

import smartairport.entity.*;

public class AirportSystem {
    
    
    // Keep one set of airport records here. Main reads input and prints results.
    // Use HashMaps for passenger ID and flight number. TerminalGraph handles
    // location names. Keep passenger check-in order separately for display.
    // Use one waiting bag queue, a FlightPriorityQueue and an undo stack.
    // Each Flight has its own loaded stack. Store the same objects in each lookup.

    // AirportSystem()
    //     Start with empty collections and a TerminalGraph called graph.
    //     Add "Baggage Hall" and a gate with a route for the first test run.

    // void addFlight(String number, String destination, int departure, int priority, String gate)
    //     Check for a duplicate number and unknown gate. Put the new Flight in
    //     the flight map and schedule. Only Waiting flights belong in the schedule.

    // void checkIn(String id, String name, String flightNumber, int bagCount)
    //     Check for a new ID, a Waiting flight and a valid count before saving.
    //     Create a Passenger with the next check-in sequence. For each bag make
    //     a unique ID, copy the flight's gate and enqueue the new BaggageItem.
    //     Treat the passenger and all their bags as one action for undo.

    // String boardNext()
    //     Peek at the schedule. If empty or the gate is busy, explain why and
    //     leave the queue alone. Otherwise dequeue, reserve the gate, change
    //     the status to Boarding and return the flight details.

    // String routeBags(String number)
    //     Check the flight is Boarding. Find the shortest path from Baggage Hall
    //     to its gate. Show the path, minutes and matching bag IDs in queue order.
    //     If there is no path, leave every bag where it is. Keep this a preview.

    // String load(String number)
    //     Check the route again. Process exactly the original queue size.
    //     Dequeue each bag. Push matching bags onto that flight's loaded stack
    //     and mark them Loaded. Enqueue other bags again in the same order.
    //     Return the number loaded. Save the original order for undo.

    // String unload(String number)
    //     Pop the top bag from this flight only. If empty, say so. Otherwise
    //     mark the bag Delivered and return its details.

    // String depart(String number)
    //     Require Boarding. Save the loaded bags for undo, remove them from
    //     active storage, free the gate and set status to Departed.

    // void cancel(String number) and void removePassenger(String id)
    //     For cancellation, remove the flight from scheduling, free its gate
    //     if held, set Cancelled and remove its passengers and active bags.
    //     For one passenger, remove just their record and bags, including loaded
    //     ones. Leave other passengers' bags in the same order.

    // String undo()
    //     After each successful change, push one action onto the history stack.
    //     An action can be a Runnable that restores the old values and positions.
    //     Pop and run it without recording another action. If empty, say so.
    //     Searches, previews and failed operations should not change history.

    // String searchPassengers(String query), String searchFlights(String query)
    //     Look up exact IDs or numbers using the maps. Also support passenger
    //     name or flight number, and flight status. Blank means show all.
    //     Return all matches, even when two passengers share a name.

    // String waitingBags()
    //     Read the queue from front to back without removing anything.

    // Try bags A1, B1, A2 for flights A and B. Load A, leaving B1 waiting.
    // Undo once. The waiting order should be A1, B1, A2 again.
}
