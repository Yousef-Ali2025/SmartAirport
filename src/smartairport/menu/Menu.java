package smartairport.menu;

import smartairport.entity.*;
import smartairport.datastructure.*;

public class Menu implements MenuInterface { // Later name this to airport system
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
    //All flights share one waiting queue. Each flight has its own stack for loaded bags.
    static CustomQueue<BaggageItem> waitingBags = new CustomQueue<>();

    //added this, used to generate unique baggage IDs. starts from one.
    static int nextBagId = 1;

//    ==================== Undo Management ====================
    //added this, stores successful operations in a stack so they can be undone in reverse order.
    static CustomStack<UndoAction> undoStack = new CustomStack<>();

// ******************** Stuff I added ends here ********************
    public static void manageLocation() {
        boolean manage = true;
        System.out.println("""
                           
                           ****************************************
                                       Manage Locations
                           ****************************************
                           1. Add Location
                           2. Add Route Between Location
                           3. Remove Location
                           4. Remove Route
                           5. Find Shortest Path
                           6. Display Paths
                           7. Display Code Names                           
                           ----------------------------------------
                           0. Finish Managing Location
                           ****************************************""");

        while (manage) {
            switch (Input.number("\nSelect Option (1-6 OR 0): ")) {

                case 1:
                    System.out.println("\n----------- Adding New Location ----------");
                    String locName = Input.text("Location Name: ");
                    String locId = Input.text("Location ID: ");
                    if(!terminalGraph.map.containsVertex(locId) && (!locId.equals("") && !locName.equals(""))){
                        terminalGraph.codeToName.put(locId, locName);
                        terminalGraph.map.addLocation(locId);
                    }
                    else System.out.println("Add Location Error! " + 
                            (terminalGraph.map.containsVertex(locId)? "Location " + locId + " already exist!" : "") + 
                            ((locId.equals("") || locName.equals(""))? "Location Name or Id cannot be empty!" : ""));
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
                    
                case 7 :
                   System.out.println("\n----------- Displaying Code to Name ----------");
                    terminalGraph.displayCode();
                    break;

                case 0:
                    manage = false;
                    break;
            }
        }
    }
    
    //    ==================== Baggage routing and loading ====================
    public static void routeBag() {
        BaggageItem toBeRouted = waitingBags.peek();
        
        if(toBeRouted != null){
            UndoAction action = new UndoAction(UndoAction.LOAD_BAG,
                    passengersById.get(toBeRouted.getOwnerId()),
                    flightsByNumber.get(toBeRouted.getFlightNumber()));
            action.saveBags();
            
            toBeRouted.setStatus(BaggageItem.DELIVERED);

            System.out.println("\n" + toBeRouted);
            System.out.println(terminalGraph.map.shortestPath("CI", toBeRouted.getGate()));
            
            System.out.println(toBeRouted.getId() + " Successfully Routed To Gate " + toBeRouted.getGate() + "\n");
            flightsByNumber.get(toBeRouted.getFlightNumber()).getLoaded().push(toBeRouted);
            waitingBags.dequeue();
        }
        
        else System.out.println("No Baggage Waiting in Queue!");
    }

    public static void loadBag() {
        String flightToLoad = Input.text("Input Flight Number To Load: ");
        if(flightsByNumber.containsKey(flightToLoad)){
            if(!flightsByNumber.get(flightToLoad).getLoaded().isEmpty()){
                CustomStack<BaggageItem> tempStack = flightsByNumber.get(flightToLoad).getLoaded();
                BaggageItem temp = tempStack.peek();

                System.out.println(tempStack);

                while(temp != null){
                    UndoAction action = new UndoAction(UndoAction.UNLOAD_BAG,
                            passengersById.get(temp.getOwnerId()),
                            flightsByNumber.get(temp.getFlightNumber()));
                    action.saveBags();

                    temp.setStatus(BaggageItem.LOADED);

                    System.out.println("\n" + temp);
                    System.out.println(terminalGraph.map.shortestPath("CI", temp.getGate()) + "\n");

                    System.out.println(temp.getId() + " Successfully Loaded To Flight " + temp.getFlightNumber());
                    tempStack.pop();
                    temp = tempStack.peek();
                }
            }
            else System.out.println("No Baggage Has Been Delivered");
        }
        else System.out.println("Flight Number" + flightToLoad + " Not Found!");
    }

    // ****************************************
    //    ==================== Check-in ====================
    //this checks in a passenger. it registers id, name, flight, number of bags
    public static void checkInPassenger() {
        
        //get user input for passenger id
        String id = Input.text("Passenger ID: ");
        
        //check if this passenger ID already exists
        if (passengersById.containsKey(id)) {
            System.out.println("This passenger is already checked in.");
            return;
        }

        //get user input for passenger name (duplicate names are allowed)
        String name = Input.text("Passenger name: ");
        
        /*readFlight() asks the user for the flight number and retrieves the corresponding Flight 
        object from flightsByNumber.*/
        Flight flight = readFlight();
        
        //if the flight doesn't exist, stop the check-in process.
        if (flight == null) {
            return;
        }
        
        //passengers can only check in while their flight is still Waiting.
        if (!flight.isWaiting()) {
            System.out.println("Check-in is closed for this flight.");
            return;
        }

        //get the number of bags belonging to this passenger.
        int count = Input.number("Number of bags: ");
        
        //declared outside the try block because we'll need it later.
        Passenger passenger;
        try {
            //create a new Passenger object using the information we collected.
            //nextSequence keeps track of the original check-in order.
            passenger = new Passenger(id, name, flight.getNumber(), count, nextSequence);
        } catch (IllegalArgumentException e) {
            //the Passenger constructor already handles input validation.
            //if any input is invalid (e.g. negative bag count), it throws an exception.
            //getMessage() prints the specific error message we wrote in Passenger.java.
            System.out.println(e.getMessage());
            return;
        }

        //add this passenger to the key-value pairs. The key is his id, the value is the rest of his info
        passengersById.put(passenger.getId(), passenger);
        
        //add this passenger to the linked list we created for original check-in order
        passengers.addLast(passenger);
        
        //add 1 to sequence for next passenger.
        nextSequence++;

        //create one id per bag. if count is 0, we skip this loop.
        for (int i = 0; i < count; i++) {
             //generate a unique bag ID (B1, B2, B3, etc.) then increment nextBagId.
            String bagId = "B" + nextBagId++;
            
            //each bag inherits the passenger's id, flight number and gate.
            BaggageItem bag = new BaggageItem(bagId, id, flight.getNumber(), flight.getGate());
            
            //add the bag to the back of the waiting queue (FIFO).
            waitingBags.enqueue(bag);
            System.out.println("Tagged " + bag);
        }

        //One undo removes the passenger and all their bags together. we'll get to undo later.
        undoStack.push(new UndoAction(UndoAction.CHECK_IN, passenger, flight));
        System.out.println("Checked in " + passenger);
    }

    //    ==================== Viewing and searching ====================
    
    //this allows the user to view passengers, flights and waiting bags.
    //viewing data doesn't change anything, so we don't need undo here.
    public static void viewData() {
        
        //ask the user what type of data they want to view.
        int choice = Input.number("1. Passengers   2. Flights   3. Waiting bags   0. Back: ");
        switch (choice) {
            case 1:
                
                //ask the user how they want to sort the passengers.
                int order = Input.number("Sort by 1. Check-in   2. ID   3. Name: ");
                
                //reject invalid sorting options.
                if (order < 1 || order > 3) {
                    System.out.println("Invalid sort option.");
                    return;
                }
                
                /*showPassengers() takes 3 parameters (you can see the method later):
                1. flight number (leave blank to display all flights' passengers)
                2. passenger name (we leave this blank since we're not searching by name)
                3. sorting order (1, 2 or 3)*/
                showPassengers(Input.text("Filter by flight (enter for all): "), "", order);
                break;
            case 2:
                
                //ask the user which flight status they want to filter by.
                //leaving this blank will display all flights regardless of status.
                showFlights(Input.text("Status (Waiting/Boarding/Departed/Cancelled or enter for all): "));
                break;
            case 3:

                //check if the waiting queue is empty.
                if (waitingBags.isEmpty()) {
                    System.out.println("No bags waiting.");
                    break;
                }

                //print the column headers using the same spacing as BaggageItem.java (better format)
                System.out.printf("%-7s | %-10s | %-7s | %-10s | %-10s%n", "Bag ID", "Owner ID", "Flight", "Gate", "Status");

                //display all waiting bags in FIFO order without removing them.
                for (int i = 0; i < waitingBags.size(); i++) {
                    System.out.println(waitingBags.get(i));
                }
                break;
                
            //return to the main menu.
            case 0:
                break;
                
            //if the user enters anything other than 0, 1, 2 or 3.
            default:
                System.out.println("Invalid option.");
        }
    }

    //this allows the user to search for passengers and flights.
    //similar to viewData(), we don't need undo here.
    public static void search() {
        System.out.println("1. Passenger ID   2. Passenger name   3. Passengers on a flight");
        System.out.println("4. Flight number  5. Flight status    0. Back");
        switch (Input.number("Select option: ")) {
            case 1:
                
                //get the passenger object from our hashmap using their ID as the key.
                Passenger passenger = passengersById.get(Input.text("Passenger ID: "));
                
                //get() returns null if the key doesn't exist.
                if (passenger == null) {
                    System.out.println("Passenger not found.");
                } 
                
                //if it wasn't null, call the toString method to print out things
                else {
                    //print the column headers using the same spacing as Passengers.java (better format)
                    System.out.printf("%-7s | %-30s | %-7s | %-6s | %s%n", "ID", "Passenger Name", "Flight", "Bags", "Check-in");
                    System.out.println(passenger);
                }
                break;
            case 2:
                
                /*search by passenger name (partial names are allowed).
                we leave the flight number blank since we're searching across all flights.
                1 means display the results in their original check-in order.*/
                showPassengers("", Input.text("Name or part of name: "), 1);
                break;
            case 3:
                
                /*display all passengers belonging to a specific flight.
                we leave the passenger name blank since we want everyone on that flight.
                1 means display the results in their original check-in order.*/
                showPassengers(Input.text("Flight number: "), "", 1);
                break;
            case 4:
                
                //readFlight() asks for the flight number and retrieves
                //the corresponding Flight object from flightsByNumber.
                Flight flight = readFlight();
                
                //readFlight() already prints an error if the flight doesn't exist.
                if (flight != null) {
                    System.out.println(flight);
                }
                break;
            case 5:
                
                //display all flights with the specified status.
                //e.g. Waiting, Boarding, Departed or Cancelled.
                showFlights(Input.text("Flight status: "));
                break;
            case 0:
                //return to the main menu.
                break;
            default:
                //reject invalid options.
                System.out.println("Invalid option.");
        }
    }

    
    /*this method is used by both viewData() and search(). number represents the flight number we're filtering by.
    name represents the passenger name we're searching for. order determines how we sort the 
    results (1 = check-in, 2 = id, 3 = name).*/
    private static void showPassengers(String number, String name, int order) {
        //create a temporary array to store the matching passengers.
        //we don't want to sort the original linked list and lose the check-in order.
        Passenger[] rows = new Passenger[passengers.size()];
        
        //keeps track of how many passengers match our filters.
        int count = 0;
        
        //go through every passenger in our linked list.
        for (int i = 0; i < passengers.size(); i++) {
            
            //retrieve the current passenger.
            Passenger p = passengers.get(i);
            
            //if a flight number was provided and it doesn't match, skip this passenger.
            if (!number.isEmpty() && !p.getFlightNumber().equalsIgnoreCase(number)) {
                continue;
            }
            
            /*check if the passenger's name contains the name entered by the user. .toLowerCase() makes the 
            search case insensitive. e.g. searching for "ali" will also return "Yousef Ali". if name is empty, 
            every passenger's name will match.*/
            if (!p.getName().toLowerCase().contains(name.toLowerCase())) {
                continue;
            }

            //==================== Insertion Sort ====================
            
            //start at the first empty position in our temporary array.
            int j = count;
            
            /*compare the current passenger with the previous passenger.
            if the previous passenger should come after the current one,
            shift the previous passenger one position to the right.*/
            while (j > 0 && comesAfter(rows[j - 1], p, order)) {
                rows[j] = rows[j - 1];
                j--;
            }
            
            //insert the current passenger into the correct position.
            rows[j] = p;
            
            //increment the number of matching passengers.
            count++;
        }
        
        //if no passengers matched our filters, stop here.
        if (count == 0) {
            System.out.println("No matching passengers.");
            return;
        }
        
        //print the column headers using the same spacing as Passenger.java
        System.out.printf("%-7s | %-30s | %-7s | %-6s | %s%n", "ID", "Passenger Name", "Flight", "Bags", "Check-in");
        
        //only print the filled positions in the array to avoid printing null values.
        for (int i = 0; i < count; i++) {
            System.out.println(rows[i]);
        }
    }

    //returns true if passenger a should come after passenger b.
    private static boolean comesAfter(Passenger a, Passenger b, int order) {
        if (order == 2) {
            return a.getId().compareToIgnoreCase(b.getId()) > 0;
        }
        
        //sort by passenger ID.
        if (order == 3) {
            return a.getName().compareToIgnoreCase(b.getName()) > 0;
        }
        
        //otherwise, sort by original check-in sequence.
        return a.getSequence() > b.getSequence();
    }

    //display all flights if the user left the status blank, otherwise only display the matching flights.
    private static void showFlights(String status) {
        //The schedule only contains waiting flights, so use the hashmap here.
        //.keys() gives us a linked list of flight numbers. we'll use each number to get its Flight object.
        CustomLinkedList<String> numbers = flightsByNumber.keys();
        //keep track of whether we printed at least one flight.
        boolean found = false;
        while (!numbers.isEmpty()) {
            //removeFirst() only removes the number from our temporary list. the flight stays in the hashmap.
            Flight flight = flightsByNumber.get(numbers.removeFirst());
            //.equalsIgnoreCase() allows the user to enter e.g. "waiting" instead of "Waiting".
            if (status.isEmpty() || flight.getStatus().equalsIgnoreCase(status)) {
                System.out.println(flight);
                found = true;
            }
        }
        //print this once after checking all the flights.
        if (!found) {
            System.out.println("No matching flights.");
        }
    }

    //    ==================== Flight management ====================
    //Returns null if the number is unknown. The calling method should stop in that case.
    private static Flight readFlight() {
        //we stored the flight numbers in uppercase, so "sa123" and "SA123" should give us the same flight.
        Flight flight = flightsByNumber.get(Input.text("Flight number: ").toUpperCase());
        if (flight == null) {
            System.out.println("Flight not found.");
        }
        return flight;
    }

    //Option 1 adds a flight. Option 2 lets the priority queue choose who boards next.
    public static void assignFlight() {
        int choice = Input.number("1. Register flight   2. Board next flight   0. Back: ");
        if (choice == 0) {
            return;
        }
        //registerFlight() adds the flight to the schedule. boarding is a separate option.
        if (choice == 1) {
            registerFlight();
            return;
        }
        if (choice != 2) {
            System.out.println("Invalid option.");
            return;
        }

        //Check the gate before removing the highest priority flight.
        //peek() lets us check which flight is next without removing it from the priority queue.
        Flight flight = flightSchedule.peek();
        if (flight == null) {
            System.out.println("No flights waiting.");
            return;
        }
        String gate = flight.getGate();
        //check if the gate still exists on the map and whether another flight is using it.
        if (!terminalGraph.map.containsVertex(gate) || occupiedGates.containsKey(gate)) {
            System.out.println("Gate unavailable: " + gate + ". Flight stays in the queue.");
            return;
        }

        //we pass null for the passenger since we're assigning a gate to the whole flight.
        UndoAction action = new UndoAction(UndoAction.ASSIGN_FLIGHT, null, flight);
        //save the original order before dequeue() removes the flight.
        action.saveSchedule();
        flightSchedule.dequeue();
        //the key is the gate name and the value is the flight that's using it.
        occupiedGates.put(gate, flight);
        flight.setStatus(Flight.BOARDING);
        undoStack.push(action);
        System.out.println("Now boarding " + flight);
    }

    //Check that the flight number is unique and the gate exists on the terminal map.
    private static void registerFlight(){  
        String number = Input.text("Flight number: ").toUpperCase();
        //check for duplicate flight numbers before asking for the rest of the details.
        if (flightsByNumber.containsKey(number)) {
            System.out.println("Flight number already exists.");
            return;
        }
        String destination = Input.text("Destination: ");
        int hour = Input.number("Departure hour (0-23): ");
        int minute = Input.number("Departure minute (0-59): ");
        //check the hour and minute separately so the user can't enter something like 10:75.
        if (hour < 0 || hour > 23 || minute < 0 || minute > 59) {
            System.out.println("Invalid departure time.");
            return;
        }

        int priority = Input.number("Priority (1 urgent, 2 normal): ");
        String gate = Input.text("Gate location: ");
        //the gate has to be one of the locations we added to the graph.
        if (!terminalGraph.map.containsVertex(gate)) {
            System.out.println("Add this gate in Manage Locations first.");
            return;
        }

        Flight flight;
        try {
            //Flight stores the departure time in minutes after midnight.
            //e.g. if the flight leaves at 9:30, we store (9 * 60) + 30 = 570.
            flight = new Flight(number, destination, hour * 60 + minute, priority, gate);
        } catch (IllegalArgumentException e) {
            //display the error message we wrote in the Flight constructor.
            System.out.println(e.getMessage());
            return;
        }
        //if we can't add the flight to the priority queue, stop here so we don't register it in the hashmap.
        if (!flightSchedule.enqueue(flight)) {
            System.out.println("Could not schedule this flight.");
            return;
        }
        //use the same Flight object in both data structures.
        flightsByNumber.put(number, flight);
        undoStack.push(new UndoAction(UndoAction.REGISTER_FLIGHT, null, flight));
        System.out.println("Registered " + flight);
    }

    //Keep the flight in the hashmap so we can still search for it after departure.
    public static void departFlight() {
        Flight flight = readFlight();
        //readFlight() already prints an error if the flight doesn't exist.
        if (flight == null) {
            return;
        }
        if (!Flight.BOARDING.equals(flight.getStatus())) {
            System.out.println("Only boarding flights can depart.");
            return;
        }
        //all flights share the same waiting queue, so we only check for bags with this flight number.
        for (int i = 0; i < waitingBags.size(); i++) {
            if (waitingBags.get(i).getFlightNumber().equals(flight.getNumber())) {
                System.out.println("This flight still has bags waiting to be loaded.");
                return;
            }
        }

        //create the undo record while the flight's status is still Boarding.
        UndoAction action = new UndoAction(UndoAction.DEPART_FLIGHT, null, flight);
        //Save the stack before clearing it in case we undo the departure.
        action.saveLoaded();
        while (!flight.getLoaded().isEmpty()) {
            flight.getLoaded().pop();
        }
        //free the gate so another flight can use it.
        occupiedGates.remove(flight.getGate());
        flight.setStatus(Flight.DEPARTED);
        undoStack.push(action);
        System.out.println("Departed " + flight);
    }

    //Cancel the whole flight or remove just one passenger and their bags.
    public static void cancelFlight() {
        int choice = Input.number("1. Cancel flight   2. Remove passenger   0. Back: ");
        if (choice == 0) {
            return;
        }
        //we only need a Passenger object if the user chooses option 2.
        Passenger passenger = null;
        Flight flight;
        //type tells undo() whether we cancelled a whole flight or removed one passenger.
        String type;
        if (choice == 1) {
            flight = readFlight();
            type = UndoAction.CANCEL_FLIGHT;
        } else if (choice == 2) {
            //get the passenger from the hashmap using their id.
            passenger = passengersById.get(Input.text("Passenger ID: "));
            if (passenger == null) {
                System.out.println("Passenger not found.");
                return;
            }
            //get the flight number from the passenger's record so we don't have to ask the user for it again.
            flight = flightsByNumber.get(passenger.getFlightNumber());
            type = UndoAction.REMOVE_PASSENGER;
        } else {
            System.out.println("Invalid option.");
            return;
        }
        if (flight == null) {
            return;
        }
        //we can only make changes while the flight is Waiting or Boarding.
        if (!flight.isWaiting() && !Flight.BOARDING.equals(flight.getStatus())) {
            System.out.println("This flight has already departed or been cancelled.");
            return;
        }

        UndoAction action = new UndoAction(type, passenger, flight);
        //Save the original positions before removing passengers and their bags.
        action.savePassengers();
        action.saveBags();

        //A null passenger means we're removing everyone on this flight.
        if (passenger == null) {
            //a waiting flight is still in the priority queue. a boarding flight already has a gate.
            if (flight.isWaiting()) {
                action.saveSchedule();
                flightSchedule.remove(flight);
            } else {
                occupiedGates.remove(flight.getGate());
            }
            flight.setStatus(Flight.CANCELLED);
        }

        //go through the saved array since we're removing passengers from the original linked list.
        for (Passenger p : action.oldPassengers) {
            //both the hashmap and linked list refer to the same passenger object, so we can use p == passenger here.
            if (p.getFlightNumber().equals(flight.getNumber()) && (passenger == null || p == passenger)) {
                //remove the passenger from both structures so they won't show up when we search by id or name.
                passengers.remove(p);
                passengersById.remove(p.getId());
            }
        }
        removeBags(flight, passenger);
        //one undo should bring back all the passengers and bags we just removed.
        undoStack.push(action);
        if (passenger == null) {
            System.out.println("Cancelled flight " + flight.getNumber());
        } else {
            System.out.println("Removed passenger " + passenger.getId());
        }
    }

    private static void removeBags(Flight flight, Passenger passenger) {
        //Only go through the original queue once. Keep other bags in the same order.
        //store the size before the loop since some bags won't be added back.
        int size = waitingBags.size();
        for (int i = 0; i < size; i++) {
            BaggageItem bag = waitingBags.dequeue();
            boolean sameFlight = bag.getFlightNumber().equals(flight.getNumber());
            //if passenger is null, we're removing all bags belonging to this flight regardless of who owns them.
            boolean sameOwner = passenger == null || bag.getOwnerId().equals(passenger.getId());
            //add the bag back to the queue if it belongs to a different flight or a different passenger.
            if (!sameFlight || !sameOwner) {
                waitingBags.enqueue(bag);
            }
        }

        //Use a second stack so the remaining bags don't end up reversed.
        CustomStack<BaggageItem> loaded = flight.getLoaded();
        CustomStack<BaggageItem> keep = new CustomStack<>();
        while (!loaded.isEmpty()) {
            BaggageItem bag = loaded.pop();
            //if we're removing one passenger, keep the other passengers' bags in a temporary stack.
            if (passenger != null && !bag.getOwnerId().equals(passenger.getId())) {
                keep.push(bag);
            }
        }
        //moving the bags back reverses the order a second time, so the remaining bags stay in their original order.
        while (!keep.isEmpty()) {
            loaded.push(keep.pop());
        }
    }

    //    ==================== Undo ====================
    //Peek first and only pop the record once we finish reversing the operation.
    public static void undo() {
        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }
        //e.g. if we checked in P001 then P002, P002 will be the first one we undo (LIFO).
        UndoAction action = undoStack.peek();
        Flight flight = action.flight;
        Passenger passenger = action.passenger;

        switch (action.actionType) {
            case UndoAction.REGISTER_FLIGHT:
                //remove the flight from both the schedule and the hashmap.
                flightSchedule.remove(flight);
                flightsByNumber.remove(flight.getNumber());
                break;
            case UndoAction.CHECK_IN:
                //undo the whole check-in, including the bags we tagged for this passenger.
                passengersById.remove(passenger.getId());
                passengers.remove(passenger);
                removeBags(flight, passenger);
                break;
            case UndoAction.ASSIGN_FLIGHT:
                //free the gate and change the status back to Waiting. restoreRecords() will put the flight back in the queue.
                occupiedGates.remove(flight.getGate());
                flight.setStatus(action.oldStatus);
                break;
            case UndoAction.CANCEL_FLIGHT:
            case UndoAction.DEPART_FLIGHT:
                //both cases use the old status. a flight could've been Waiting or Boarding before we cancelled it.
                flight.setStatus(action.oldStatus);
                if (Flight.BOARDING.equals(action.oldStatus)) {
                    //only give the gate back if the flight was using it before.
                    occupiedGates.put(flight.getGate(), flight);
                }
                break;
            case UndoAction.REMOVE_PASSENGER:
            case UndoAction.LOAD_BAG:
            case UndoAction.UNLOAD_BAG:
                //These operations only need the saved lists and bag statuses below.
                break;
            default:
                System.out.println("Unknown operation.");
                return;
        }

        //restore the saved data first, then remove this action from the undo stack.
        action.restoreRecords();
        undoStack.pop();
        System.out.println("Undone: " + action.actionType);
    }
    
}

//One record per successful operation. Only save the lists that will change.
class UndoAction {

    //use constants here so we don't have to type the operation names every time we create an UndoAction.
    static final String REGISTER_FLIGHT = "REGISTER_FLIGHT";
    static final String CHECK_IN = "CHECK_IN";
    static final String ASSIGN_FLIGHT = "ASSIGN_FLIGHT";
    static final String LOAD_BAG = "LOAD_BAG";
    static final String UNLOAD_BAG = "UNLOAD_BAG";
    static final String DEPART_FLIGHT = "DEPART_FLIGHT";
    static final String CANCEL_FLIGHT = "CANCEL_FLIGHT";
    static final String REMOVE_PASSENGER = "REMOVE_PASSENGER";

    final String actionType;
    //this is null if the operation didn't involve a specific passenger.
    final Passenger passenger;
    final Flight flight;
    final String oldStatus;
    //we only fill the arrays we need for this operation. e.g. departing a flight doesn't change the passenger list.
    Passenger[] oldPassengers;
    private Flight[] schedule;
    private BaggageItem[] waiting;
    private BaggageItem[] loaded;
    //waitingStatuses[i] stores the previous status of waiting[i]. the same applies to the loaded bags.
    private String[] waitingStatuses;
    private String[] loadedStatuses;

    UndoAction(String actionType, Passenger passenger, Flight flight) {
        this.actionType = actionType;
        this.passenger = passenger;
        this.flight = flight;
        //The same flight object can change status later, so save its current status separately.
        this.oldStatus = flight.getStatus();
    }

    //get(i) lets us save the order without removing any flights from the priority queue.
    void saveSchedule() {
        schedule = new Flight[Menu.flightSchedule.size()];
        for (int i = 0; i < schedule.length; i++) {
            schedule[i] = Menu.flightSchedule.get(i);
        }
    }

    //e.g. if we removed P002 from P001, P002, P003, undo should put P002 back in the middle.
    void savePassengers() {
        oldPassengers = new Passenger[Menu.passengers.size()];
        for (int i = 0; i < oldPassengers.length; i++) {
            oldPassengers[i] = Menu.passengers.get(i);
        }
    }

    //Save the order and statuses before moving any bags.
    void saveBags() {
        //save the whole queue since bags from different flights can be mixed together.
        waiting = new BaggageItem[Menu.waitingBags.size()];
        waitingStatuses = new String[waiting.length];
        for (int i = 0; i < waiting.length; i++) {
            waiting[i] = Menu.waitingBags.get(i);
            waitingStatuses[i] = waiting[i].getStatus();
        }
        //a bag can move from the waiting queue to the flight's stack, so we need to save both.
        saveLoaded();
    }

    //we can call this separately when departing a flight since the waiting queue stays the same.
    void saveLoaded() {
        loaded = new BaggageItem[flight.getLoaded().size()];
        loadedStatuses = new String[loaded.length];
        for (int i = 0; i < loaded.length; i++) {
            loaded[i] = flight.getLoaded().get(i);
            loadedStatuses[i] = loaded[i].getStatus();
        }
    }

    //Only restore the structures we saved for this operation.
    void restoreRecords() {
        //null means we didn't save this structure. an array of size 0 means it was empty before the operation.
        if (schedule != null) {
            //Reinsert in the saved order in case two flights had the same priority and time.
            while (!Menu.flightSchedule.isEmpty()) {
                Menu.flightSchedule.dequeue();
            }
            for (Flight f : schedule) {
                Menu.flightSchedule.enqueue(f);
            }
        }
        if (oldPassengers != null) {
            //clear the list before adding everyone back so we don't duplicate the passengers who stayed.
            while (!Menu.passengers.isEmpty()) {
                Menu.passengers.removeFirst();
            }
            for (Passenger p : oldPassengers) {
                Menu.passengers.addLast(p);
                //put the same passenger object back in the hashmap so we can search for it by id.
                Menu.passengersById.put(p.getId(), p);
            }
        }
        if (waiting != null) {
            while (!Menu.waitingBags.isEmpty()) {
                Menu.waitingBags.dequeue();
            }
            //add the bags back from front to rear (FIFO) and give each bag its previous status.
            for (int i = 0; i < waiting.length; i++) {
                waiting[i].setStatus(waitingStatuses[i]);
                Menu.waitingBags.enqueue(waiting[i]);
            }
        }
        if (loaded != null) {
            //Index 0 was the top bag, so push it last.
            while (!flight.getLoaded().isEmpty()) {
                flight.getLoaded().pop();
            }
            //e.g. if B1 was on top of B2, we push B2 first and then B1.
            for (int i = loaded.length - 1; i >= 0; i--) {
                loaded[i].setStatus(loadedStatuses[i]);
                flight.getLoaded().push(loaded[i]);
            }
        }
    }
}
