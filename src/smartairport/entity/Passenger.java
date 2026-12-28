package smartairport.entity;

public class Passenger {

   
    //passenger's id (will use this to retrieve passenger's information quickly using the hash map)
    private String id;

    //passenger's name
    private String name;

    //passenger's flight number
    private String flightNumber;

    //passenger's amount of bags, can be 0
    private int bagCount;

    //sequence is the order in which the passenger checked in. it starts from 1 and goes up. Automatically assigned.
    private final int sequence;

    //note that flightNumber and id are strings becuase they can be something like MH1234
    
    
    //constructor will be used by Menu.java
    public Passenger(String id, String name, String flightNumber, int bagCount, int sequence) {

        //reject null or blank values for id, name, or flight number. (.isBlank represents "" or "  " etc)
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("ID cannot be empty!");
        } 
        else if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty!");
        } 
        else if (flightNumber == null || flightNumber.isBlank()) {
            throw new IllegalArgumentException("Flight number cannot be empty!");
        } 

        //reject negative numbers for bagCount (Zero is allowed here)
        else if (bagCount < 0) {
            throw new IllegalArgumentException("You can't have negative amount of baggages!");
        } 

        //reject sequence less than 1
        else if (sequence < 1) {
            throw new IllegalArgumentException("Sequence cannot be less than 1!");
        }

        //checking duplicate ids and other errors is already implemented in Menu.java (in checkInPassenger() specifically)
        
        
        //.trim trims unnecessary blanks off the string
        this.id = id.trim();
        this.name = name.trim();
        this.flightNumber = flightNumber.trim();
        this.bagCount = bagCount;
        this.sequence = sequence;
    }

    //getters
    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getFlightNumber() {
        return this.flightNumber;
    }

    public int getBagCount() {
        return this.bagCount;
    }

    public int getSequence() {
        return this.sequence;
    }

    //toString method printing out everything.
    @Override
    public String toString() {
        
        //formatted it for readability
        return String.format("%-7s | %-30s | %-7s | %-6d | #%d",
                this.id, this.name, this.flightNumber, this.bagCount, this.sequence);
    }

    //test main method:
    /*
    public static void main(String[] args) {
        Passenger p1 = new Passenger("P001", "Yousef Ali", "MH1234", 3, 1);
        Passenger p2 = new Passenger("P002", "Nafi", "MH1234", 0, 2);

        System.out.println(p1);
        System.out.println(p2);
    }
    */
}
