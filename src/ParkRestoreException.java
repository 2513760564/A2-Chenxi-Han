//Indicates that a park backup contains invalid or incomplete data and cannot be restored safely.
public class ParkRestoreException extends Exception{
    //Constructs an exception with restoration error details.
    public ParkRestoreException(String message) {
        super(message);
    }
}
