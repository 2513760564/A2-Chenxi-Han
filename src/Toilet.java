import java.util.Objects;
/**
 * Represents a toilet facility in the theme park.
 * A toilet is not an attraction but requires inspections.
 */

public class Toilet implements Inspectable {

    private String toiletID;
    private String name;
    private boolean inspectionInProgress;
    private String lastInspectionResult;

    //Constructs a toilet facility.
    public Toilet(String toiletID, String name){

        Objects.requireNonNull(toiletID, "Toilet ID must not be null.");
        Objects.requireNonNull(name, "Toilet name must not be null.");

        if (toiletID.isBlank()){
            throw new IllegalArgumentException("Toilet ID must not be blank.");
        }
        if (name.isBlank()){
            throw new IllegalArgumentException("Toilet name must not be blank.");
        }

        this.toiletID = toiletID.trim();
        this.name = name.trim();
        this.inspectionInProgress = false;
        this.lastInspectionResult = "Not yet inspected.";
    }

    //Returns the toilet identifier.
    public String getToiletID(){
        return toiletID;
    }

    //Returns the toilet name.
    public String getName(){
        return name;
    }

    //Checks whether the toilet is open for use.
    @Override 
    public boolean isOpen(){
        return !inspectionInProgress;
    }

    //Closes the toilet and begins a safety inspection.
    @Override
    public void beginInspection(){

        if (inspectionInProgress){
            throw new IllegalStateException(name + " is already under inspection.");
        }

        inspectionInProgress = true;

        System.out.println("[INSPECTION] " + name + " is CLOSED for inspection.");
    }

    //Records the inspection result and reopens the toilet.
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

        System.out.println("[INSPECTION]" + name 
                +" result: " + lastInspectionResult);
        System.out.println("[INSPECTION]" + name
                + " is now OPEN.");
    }

    //Returns the most recent inspection result.
    @Override
    public String getLastInspectionResult(){
        return lastInspectionResult;
    }

    //Returns a readable description of the toilet.
    @Override 
    public String toString(){
        return "Toilet [ID=" + toiletID
               + ",name=" + name
               + ",Status=" + (isOpen() ? "OPEN" : "CLOSED")
               + ", Last Inspection=" + lastInspectionResult
               + "]";       
    }    
}
