package smartairport.menu;

public interface MenuInterface{
    
    // I wanted to make it classy so that menu implements interface but it
    // backfired because every method in menu are static methods. You can't
    // inherit or implement a static method..
    
    static void manageLocation(){}
    
    static void checkInPassenger(){}
    
    static void viewData(){}
    
    static void assignFlight(){}
    
    static void routeBag(){}
    
    static void loadBag(){}
    
    static void departFlight(){}
    
    static void cancelFlight(){}
    
    static void undo(){}
    
    static void search(){}
}
