package smartairport.menu;

public interface MenuInterface{
    abstract void manageLocation(int input);
    
    abstract void checkInPassenger();
    
    abstract void viewData();
    
    abstract void assignFlight();
    
    abstract void routeBag();
    
    abstract void loadBag();
    
    abstract void departFlight();
    
    abstract void cancelFlight();
    
    abstract void undo();
    
    abstract void search();
}
