//Defines the common behaviour of facilities that require staff inspections.
public interface Inspectable {

    //Returns the name of the inspectable facility.
    String getName();

    //Checks whether the facility is open for use.
    boolean isOpen();

    //Closes the facility and begins an inspection.
    void beginInspection();

    //Records the inspection result and repoens the facility.
    void finishInspection(String result);

    //Returns the most recent inspection result.
    String getLastInspectionResult();
}
