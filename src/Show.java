/**
 * Represents a live performance at the theme park.
 * A show may operate even when no visitors are waiting, provided that an operator is assigned.
*/
public class Show extends Attraction {

    //Constructs a show.
    public Show(String attractionID, String name, int capacity){

        super(attractionID, name, capacity);
    }

    //Constructs a show using a saved cycle count.
    private Show(String attractionID, String name, int capacity, int cycleCount) {
        super(attractionID, name, capacity, cycleCount);
    }
    
    //Recreates a show from previously saved data.
    static Show restore(String attractionID, String name, int capacity, int cycleCount) {
        return new Show(attractionID, name, capacity, cycleCount);
    }

    //Determines whether an empty show cycle is permitted.
    @Override 
    public boolean canRunWithEmptyQueue(){
        return true;
    }

    //Returns a readdable decription of the show.
    @Override 
    public String toString(){
        return "Show " + super.toString();
    }  
}
