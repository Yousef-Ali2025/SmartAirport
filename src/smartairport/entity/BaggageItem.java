package smartairport.entity;

public class BaggageItem {

    //The bag starts as Waiting when the passenger checks in. (made it final to avoid typos)
    public static final String WAITING = "Waiting";
    public static final String LOADED = "Loaded";
    public static final String DELIVERED = "Delivered";

    
    //each bag has its own ID. two bags can have the same ownerId
    private String id;
    private String ownerId;
    
    //We will get both of these from the passenger's flight during check-in.
    private String flightNumber;
    private String gate;
    private String status;
    
    //Note that id, ownerId, and flightNumber are strings becuase they're usually something like SA1332

    //constructor, will be used by Menu.java
    public BaggageItem(String id, String ownerId, String flightNumber, String gate) {

        //reject null or blank values for bag ID, passenger ID, flight number and gate. (.isBlank represents "" or "  " etc)
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Bag ID cannot be empty!");
        } 
        else if (ownerId == null || ownerId.isBlank()) {
            throw new IllegalArgumentException("Passenger ID cannot be empty!");
        } 
        else if (flightNumber == null || flightNumber.isBlank()) {
            throw new IllegalArgumentException("Flight number cannot be empty!");
        } 
        else if (gate == null || gate.isBlank()) {
            throw new IllegalArgumentException("Gate cannot be empty!");
        }
        
        //Menu.java automatically generates a unique baggage ID using nextBagId.
        
        //.trim trims unnecessary blanks off the string
        this.id = id.trim();
        this.ownerId = ownerId.trim();
        this.flightNumber = flightNumber.trim();
        this.gate = gate.trim();
        this.status = WAITING;
    }

    //getters
    public String getId() {
        return this.id;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public String getFlightNumber() {
        return this.flightNumber;
    }

    public String getGate() {
        return this.gate;
    }

    public String getStatus() {
        return this.status;
    }
    

    //sets the baggage status
    public void setStatus(String status) {
        if (!WAITING.equals(status) && !LOADED.equals(status) && !DELIVERED.equals(status)) {
            throw new IllegalArgumentException("Invalid baggage status!");
        }
        this.status = status;
    }

    //Print one bag per row so we can see who owns it and where it's going.
    @Override
    public String toString() {
        
        //formatted it for readability
        return String.format("%-7s | %-10s | %-7s | %-10s | %-10s",
                this.id, this.ownerId, this.flightNumber, this.gate, this.status);
    }
    
    //test main method:
    /*
    public static void main(String[] args) {
        BaggageItem p1 = new BaggageItem("Bag1", "P001", "SA1562", "a");
        BaggageItem p2 = new BaggageItem("Bag2", "P002", "SA4824", "b");

        System.out.println(p1);
        System.out.println(p2);
    }
    */
}
