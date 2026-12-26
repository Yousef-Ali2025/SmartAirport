package smartairport.entity;

import smartairport.datastructure.CustomGraph;

public class TerminalMap {
    public CustomGraph map = new CustomGraph();
    
}

// One location is one point on the map, such as "Baggage Hall" or "Gate A".

    // TerminalMap(String name)
    //     Check for null before trimming spaces. Reject an empty name.
    //     Save the trimmed name in a String field called name.
    //     TerminalGraph checks for duplicate names before adding a location.

    // String toString()
    //     Return just the name. The graph will join these names into a path.

    // For example, "  Gate A " should display as "Gate A". Adding "Gate A"
    // again should not create a second location or erase its existing routes.