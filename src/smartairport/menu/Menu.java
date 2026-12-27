package smartairport.menu;

import smartairport.entity.*;
import smartairport.datastructure.*;

public class Menu implements MenuInterface { // Later name this to airport system

    String terminalData;
    String passengerData;
    String flightData;
    String baggageData; // these will later be used to store data.

    
    //    ==================== Terminal Management ====================
    
    static TerminalMap terminalGraph = new TerminalMap();
    
    //    ==================== Passenger Management ====================
    
    /*Stores passengers as key-value pairs for fast lookup.
      The key is the passenger's ID, and the value is a Passenger.java object containing all of his/her information. */
    static CustomHashMap<String, Passenger> passengersById = new CustomHashMap<>();

    // ******************** Stuff I added starts here ********************
    
    //added this, stores passengers in their original check-in order.
    static CustomLinkedList<Passenger> passengers = new CustomLinkedList<>();

    //added this, tracks the sequence number to assign to the next passenger. Starts at 1.
    static int nextSequence = 1;
    
    //    ==================== Flight Management ====================
    
    /*added this, stores flights as key-value pairs for fast lookup.
      The key is the flight number, the value is a Flight.java object containing all of its information*/
    static CustomHashMap<String, Flight> flightsByNumber = new CustomHashMap<>();

    //added this, determines which waiting flight should board next.
    static CustomPriorityQueue flightSchedule = new CustomPriorityQueue();

    /*added this, stores each occupied gate as key-value pairs for fast lookup.
      The key is the gate/vertex/location name, the value is the flight using it.*/
    static CustomHashMap<String, Flight> occupiedGates = new CustomHashMap<>();
    
    //    ==================== Baggage Management ====================


    //added this, used to generate unique baggage IDs.
    static int nextBagId = 1;


//    ==================== Undo Management ====================

    //added this, stores successful operations in a stack so they can be undone in reverse order.
    static CustomStack<Runnable> undoStack = new CustomStack<>();
    
// ******************** Stuff I added ends here ********************


    public static void manageLocation() {
        boolean manage = true;
        System.out.println("""
                           
                           ****************************************
                                       Manage Locations
                           ****************************************
                           1. Add Location
                           2. Add Route Between Location
                           ...
                           5. Find Shortest Path
                           6. Display Paths
                           ----------------------------------------
                           0. Finish Managing Location
                           ****************************************""");

        while (manage) {
            switch (Input.number("Select Option (1-6 OR 0): ")) {

                case 1:
                    System.out.println("\n----------- Adding New Location ----------");
                    String locName = Input.text("Location Name: ");
                    if (!terminalGraph.map.containsVertex(locName) && !locName.equals("")) {
                        terminalGraph.map.addLocation(locName);
                        System.out.println("Location " + locName + " successfully added.");
                    } else {
                        System.out.println("Add Location Error! Input cannot be: " + (!locName.equals("") ? locName : "null"));
                    }
                    break;
                case 2:
                    System.out.println("\n----------- Adding New Route ----------");
                    terminalGraph.map.addRoute(Input.text("Start Location: "),
                            Input.text("To Location: "),
                            Input.number("Route Distance (minutes): "));
                    break;
                // Case 3 remove location, Case 4 remove route, Case 5 find shortest path

                case 3:
                    System.out.println("\n----------- Removing Location ----------");
                    terminalGraph.map.removeLocation(Input.text("Input Location Name: "));
                    break;

                case 4:
                    System.out.println("\n----------- Removing Route ----------");
                    terminalGraph.map.removeRoute(Input.text("Input Start Location: "),
                            Input.text("Input To Location: "));
                    break;

                case 5:

                    System.out.println("\n----------- Finding Shortest Path ----------");
                    System.out.println(terminalGraph.map.
                            shortestPath(Input.text("Start Location: "),
                                    Input.text("To Location: ")));
                    break;

                case 6:
                    System.out.println(terminalGraph.map);
                    break;

                case 0:
                    manage = false;
                    break;
            }
        }
    }

    public static void checkInPassenger() {

    }

    public static void viewData() {
    }

    public static void assignFlight() {

    }

    public static void routeBag() {
    }

    public static void loadBag() {
    }

    public static void departFlight() {
    }

    public static void cancelFlight() {
    }

    public static void undo() {
    }

    public static void search() {
    }

}
