package smartairport;

import smartairport.datastructure.*;

public class Main{

    // String ask(String prompt)
    //     Use one Scanner for the whole program. Print the question and read
    //     a full line with nextLine().trim() so names can contain spaces.

    // int number(String prompt)
    //     Call ask and try Integer.parseInt. If the user types letters, catch
    //     NumberFormatException and ask again. Keep both helpers static.

    public static void main(String[] args) {
        // Create one AirportSystem before the loop so the data survives
        // each menu choice. Use a switch and repeat until option 11.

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
        
        CustomGraph g = new CustomGraph();
          
        g.addLocation("Loc1");
        g.addLocation("Loc2");
        g.addLocation("Loc3");
        g.addLocation("Loc4");
        g.addLocation("Loc5");
        g.addLocation("Loc5");
        g.addLocation("Location");

        g.addRoute("Loc1", "Loc2", 2);
        g.addRoute("Loc1", "Loc3", 3);
        g.addRoute("Loc1", "Loc4", 1);
        
        g.addRoute("Loc2", "Loc5", 4);
        
        g.addRoute("Loc4", "Loc2", 4);
        g.addRoute("Loc4", "Location", 2);
        
        g.addRoute("Location", "Loc2", 5);
        g.addRoute("Loc1", "Loc17", 6);

        
        
        System.out.print(g);
        
        System.out.println("\n");
        
        System.out.println(g.shortestPath("Loc1", "Location"));
    
    }
}
