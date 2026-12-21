package smartairport.entity;

public class Passenger {

    // One object represents one passenger, even if they check in several bags.

    // Passenger(String id, String name, String flightNumber, int bagCount, int sequence)
    //     Save all five values in fields with the same names. Keep id as a String
    //     so an ID like "0012" keeps its zeros. Names can contain spaces.
    //     Reject blank text and negative bag counts. Zero bags is valid.
    //     sequence is the check-in order assigned by AirportSystem, starting at 1.

    // String toString()
    //     Return a single line for the menu, for example
    //     P01 | Sara Ali | flight MH1234 | bags 2 | check-in #1

    // For the check-in and search code in AirportSystem, use id to distinguish
    // people with the same name. Search by name should return both of them.
    // Removing P01 should only remove bags whose ownerId is P01.

    // Try two passengers named Sara, one with 0 bags and one with 2.
    // Both should appear in a name search, but only one in an ID lookup.
}
