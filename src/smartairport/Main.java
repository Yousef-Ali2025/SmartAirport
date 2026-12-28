package smartairport;


//need to import, since they belong to different packages (java treats subpackages as separate packages)
import smartairport.menu.*;

public class Main {

    public static void main(String[] args) {
        
        
        
        

        boolean running = true;

        while (running) {

            System.out.println("""

                    ============================================
                             SMART AIRPORT SYSTEM
                    ============================================

                      AIRPORT MANAGEMENT
                      1. Manage Locations and Routes
                      2. Register Flight / Board Next Flight

                      PASSENGER AND BAGGAGE
                      3. Check In Passenger
                      4. Route Baggage
                      5. Load / Unload Baggage

                      FLIGHT MANAGEMENT
                      6. Depart Flight
                      7. Cancel Flight / Remove Passenger

                      INFORMATION
                      8. View Data
                      9. Search

                      SYSTEM
                      10. Undo Last Operation
                      0. Exit

                    ============================================
                    """);

            switch (Input.number("Select option: ")) {

                case 1:
                    Menu.manageLocation();
                    break;

                case 2:
                    Menu.assignFlight();
                    break;

                case 3:
                    Menu.checkInPassenger();
                    break;

                case 4:
                    Menu.routeBag();
                    break;

                case 5:
                    Menu.loadBag();
                    break;

                case 6:
                    Menu.departFlight();
                    break;

                case 7:
                    Menu.cancelFlight();
                    break;

                case 8:
                    Menu.viewData();
                    break;

                case 9:
                    Menu.search();
                    break;

                case 10:
                    Menu.undo();
                    break;

                case 0:
                    running = false;
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}
