import java.util.Objects;

/**
 * Represents an abstract attraction in the theme park.
 * All attractions share an identifier, name, capacity and an assigned staff operator.
 */
public abstract class Attraction {

    private String attractionID;
    private String name;
    private int capacity;
    private Staff operator;

    //Constructs an attraction with its basic details.
    public Attraction(String attractionID, String name, int capacity){

        Objects.requireNonNull(attractionID, "Attraction ID must not be null.");
        Objects.requireNonNull(name, "Attraction name must not be null.");
        
        if (attractionID.isBlank()){
            throw new IllegalArgumentException("Attraction ID must not be blank.");
        }

        if (name.isBlank()){
            throw new IllegalArgumentException("Attraction name must not be blank.");
        }

        if (capacity <= 0){
            throw new IllegalArgumentException("Attraction capacity must be positive.");
        }

        this.attractionID = attractionID.trim();
        this.name = name.trim();
        this.capacity = capacity;
        this.operator = null;
    }

    //Returns the attraction identifier.
    public String getAttractionID(){
        return attractionID;
    }

    //Returns the attraction name.
    public String getName(){
        return name;
    }

    //Reutrns the maximum number of visitors per cycle.
    public int getCapacity(){
        return capacity;
    }

    //Returns the currently assigned operator.
    public Staff getOperator(){
        return operator;
    }

    //Checks whether an operator has been assigned.
    public boolean hasOperator(){
        return operator != null;
    }

    /**
     * Assigns a staff member to operate this attraction.
     * An existing operator is replaced if necessary.
     */
    public void assignOperator(Staff staff){
        Objects.requireNonNull(staff, "Staff must not be null.");

        if (operator != null){
            System.out.println("[OPERATOR]" + name
                    + ": replacing " + operator.getName()
                    + " with " + staff.getName());
        }

        this.operator = staff;

        System.out.println("[OPERATOR]" + staff.getName()
                + "assigned to " + name + ".");
    }

    //Removes the currently assigned operator.
    public void removeOperator(){

        if(operator == null){
            System.out.println("[OPERATOR] " + name
                    + " has no operator to remove.");
            return;
        }

        System.out.println("[OPERATOR] " + operator.getName()
                + " removed from " + name + ".");

        operator = null;
    }

    /**
     * Cheacks whether the attraction is open.
     * Attractions are open by default unless a subclass defines a specific closure condition.
     */
    public boolean isOpen(){
        return true;
    }

    //Defines whether the attraction may run a cycle without waiting visitors.
    public abstract boolean canRunWithEmptyQueue();

    //Returns a readdable descreiption of the attraction.
    @Override public String toString(){

        String operatorName = "Unassigned";

        if (operator != null){
            operatorName = operator.getName()
                    + " (ID=" + operator.getStaffID() + ")";
        }

        return "[ID=" + attractionID
                + ", Name=" + name
                + ", Capacity=" + capacity
                + ", Operator=" + operatorName
                + ", Status=" + (isOpen() ? "OPEN" : "CLOSED")
                + "]";
    }
}
