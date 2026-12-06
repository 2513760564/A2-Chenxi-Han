import java.util.Objects;

/**
 * Represents a ride that operates only when visitors are waitting and an operator is assigned.
 * A ride must also be closed during inspections.
 */
public class Ride extends Attraction implements Inspectable {

    private boolean inspectionInProgress;
    private String lastInspectionResult;

    //Comstructs a ride.
    public Ride(String attractionID, String name, int capacity){

        super(attractionID, name, capacity);
        this.inspectionInProgress = false;
        this.lastInspectionResult = "Not yet inspected.";
    }

    //Constructs a ride using previously saved operating state.
    private Ride(String attractionID, String name, int capacity, int cycleCount, boolean open, String result) {
        super(attractionID, name, capacity, cycleCount);
        Objects.requireNonNull(result, "Inspection result must not be null.");

        if (result.isBlank()) {
            throw new IllegalArgumentException("Inspection result not be blank.");
        }
        this.inspectionInProgress = !open;
        this.lastInspectionResult = result;
    }

    //Recreates a ride from previously saved data.
    static Ride restore(String attractionID, String name, int capacity, int cycleCount, boolean open, String result) {
        return new Ride(attractionID, name, capacity, cycleCount, open, result);
    }

    //Determines whether an empty ride cycle is permitted.
    @Override 
    public boolean canRunWithEmptyQueue(){
        return false;
    }

    //Checks whether the ride is open.
    @Override
    public boolean isOpen(){
        return !inspectionInProgress;
    }

    //Closes the ride and begins a safety inspection.
    @Override
    public void beginInspection(){

        if (inspectionInProgress) {
            throw new IllegalStateException(
                getName() + " is already under inspection.");
        }
        inspectionInProgress = true;

        System.out.println("[INSPECTION] " + getName()
                 + " is CLOSED for inspection.");
    }

    //Records the inspection result and reopens the ride.
    @Override 
    public void finishInspection(String result){

        Objects.requireNonNull(result, "Inspection result must not be null.");

        if (result.isBlank()){
            throw new IllegalArgumentException("Inspection result must not be blank.");
        }

        if (!inspectionInProgress){
            throw new IllegalStateException("No inspection is in progress.");
        }

        lastInspectionResult = result.trim();
        inspectionInProgress = false;

        System.out.println("[INSPECTION] " + getName()
                + "result: " + lastInspectionResult);

        System.out.println("[INSPECTION]" + getName()
                + " is now OPEN.");
    }

    //Returns the most recent safety inspection result.
    @Override 
    public String getLastInspectionResult(){
        return lastInspectionResult;
    }

    //Returns the ride details.
    @Override 
    public String toString(){

        return "Ride " + super.toString()
               + ", Last Inspection=" + lastInspectionResult;
    }
}
