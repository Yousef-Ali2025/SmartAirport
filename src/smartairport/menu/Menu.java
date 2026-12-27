package smartairport.menu;

import smartairport.entity.*;
import smartairport.datastructure.*;

public class Menu implements MenuInterface{ // Later name this to airport system
    String terminalData;
    String passengerData;
    String flightData;
    String baggageData; // these will later be used to store data.
    
    static TerminalMap terminalGraph = new TerminalMap();
    static CustomHashMap<String, Passenger> passengersById = new CustomHashMap<>();
    
    public static void manageLocation(){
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
        
        while(manage){
            switch(Input.number("Select Option (1-6 OR 0): ")){

                case 1 :
                    System.out.println("\n----------- Adding New Location ----------");
                    String locName = Input.text("Location Name: ");
                    if(!terminalGraph.map.containsVertex(locName) && !locName.equals("")){
                        terminalGraph.map.addLocation(locName);
                        System.out.println("Location " + locName + " successfully added.");
                    }
                    else System.out.println("Add Location Error! Input cannot be: " + (!locName.equals("")? locName : "null"));
                    break;
                case 2 :
                    System.out.println("\n----------- Adding New Route ----------");
                    terminalGraph.map.addRoute(Input.text("Start Location: "),
                    Input.text("To Location: "),
                    Input.number("Route Distance (minutes): "));
                    break;
                // Case 3 remove location, Case 4 remove route, Case 5 find shortest path
                  
                case 3 :
                    System.out.println("\n----------- Removing Location ----------");
                    terminalGraph.map.removeLocation(Input.text("Input Location Name: "));
                    break;
                    
                case 4 :
                    System.out.println("\n----------- Removing Route ----------");
                    terminalGraph.map.removeRoute(Input.text("Input Start Location: "),
                            Input.text("Input To Location: "));
                    break;
                    
                case 5 :
                    
                    System.out.println("\n----------- Finding Shortest Path ----------");
                    System.out.println(terminalGraph.map.
                        shortestPath(Input.text("Start Location: "),
                        Input.text("To Location: ")));
                    break;
                
                case 6 :
                    System.out.println(terminalGraph.map);
                    break;
                    
                case 0 :
                    manage = false;
                    break;
            }
        }
    }
    
    public static void checkInPassenger(){
        
    }
    
    public static void viewData(){
    }
    
    public static void assignFlight(){
        
    }
    
    public static void routeBag(){
    }
    
    public static void loadBag(){}
    
    public static void departFlight(){}
    
    public static void cancelFlight(){}
    
    public static void undo(){}
    
    public static void search(){}
    
}
