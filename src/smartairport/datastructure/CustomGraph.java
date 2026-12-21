package smartairport.datastructure;

public class CustomGraph {

    // Use a HashMap<String, TerminalLocation> for finding locations by name.
    // For each name keep a list of outgoing edges. An Edge can be a small class
    // inside this one with the neighbour's name and the travel time in minutes.

    // boolean contains(String name)
    //     Trim the name and check the map. Return false for null or blank input.

    // void addLocation(String name)
    //     Create the TerminalLocation and an empty list of edges. If the name
    //     already exists, report it and leave all its routes alone.

    // void addRoute(String a, String b, int minutes)
    //     Check both places exist and minutes is positive before adding an edge.
    //     For a two-way route add a -> b and b -> a with the same time.
    //     If the route already exists, update its time instead of duplicating it.

    // String describe()
    //     Show every location, including ones without routes. For example
    //     Hall -> Security (2 min), Gate A (9 min)

    // String shortestPath(String start, String end)
    //     Use Dijkstra's algorithm because each route can take a different time.
    //     1. Check both names. Set the start distance to 0 and the rest to infinity.
    //     2. Pick the unvisited location with the smallest finite distance.
    //        If there isn't one, the remaining locations are unreachable.
    //     3. For each neighbour, add the edge time to the current distance.
    //        If this is faster, save the new distance and who we came from.
    //     4. Mark the current location visited. Repeat until end is picked.
    //     5. Follow the saved names backwards from end and reverse the path.
    //        Return the path and total minutes. Use null for no route so that
    //        AirportSystem knows to leave those bags in the queue.

    // Try Hall -> Gate A (9), Hall -> Security (2), Security -> Gate A (3).
    // The answer should be Hall -> Security -> Gate A (5 min).
    // Going from Hall to itself takes 0 minutes.
}
