package smartairport;

import smartairport.menu.*;

public class Main{

    public static void main(String[] args) {
        // Create one AirportSystem before the loop so the data survives
        // each menu choice. Use a switch and repeat until option 11.
        boolean run = true;
        
        while(run){
            System.out.println("""
            
            ========================================
                    what's our project name?
            ========================================
            1. Manage Terminal Locations
            2. Option 2
            3. Option 3
            ...
            10. Option 10                                                         
            ----------------------------------------
            0. Exit Program
            ========================================""");
            switch(Input.number("Select Option (1-10 OR 0): ")){
                case 1:
                    Menu.manageLocation();
                    break;
                    
                case 2:
                    Menu.checkInPassenger();
                    break;
                    
                case 3:
                    Menu.viewData();
                    break;
                    
                case 4:
                    Menu.assignFlight();
                    break;
                    
                case 5:
                    Menu.routeBag();
                    break;
                    
                case 6:
                    Menu.loadBag();
                    break;
                    
                case 7:
                    Menu.departFlight();
                    break;
                    
                case 8:
                    Menu.cancelFlight();
                    break; 
                    
                case 9:
                    Menu.undo();
                    break;
                    
                case 10:
                    Menu.search();
                    break;
                    
                case 0:
                    System.out.println("Exiting Program...");
                    run = false;
                    
                default:
                    System.out.println("Option not found!");
                    break;
            }    
        }
        
    }
    
}

// 1. Manage locations and routes using airport.graph. Include
                //    a way to add flights before the first passenger checks in.
                // 2. Ask for passenger ID, name, flight number and bag count.
                //    Pass them to checkIn. The system creates the bag IDs.
                // 3. List passengers, flights or waiting bags. A blank search
                //    shows all records. Let the user filter flights by status.
                // 4. Call boardNext and show which flight was selected.
                // 5. Ask for a flight number and print routeBags(number).
                // 6. Offer load(number) or unload(number) for that flight.
                // 7. Call depart(number) and show the result.
                // 8. Offer cancel(number) or removePassenger(id).
                // 9. Call undo once and print what changed.
                // 10. Search passengers or flights and print all matches.
                // 11. Exit. For any other choice show the valid numbers.

                // Catch invalid input inside the loop. Try typing "abc", then 12,
                // then 11. The first two should show a message and 11 should exit.