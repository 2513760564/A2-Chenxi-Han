import java.util.Objects;

/**
 * Represents a visitor attending the theme park.
 * Visitors are identified by their unique ID and can be ordered naturally by age.
 */
public class Visitor implements Comparable<Visitor>{

    private static final String DEFAULT_TICKET_TYPE = "Standard";

    private int visitorID;
    private String name;
    private int age;
    private String ticketType;

    //Constructs a visitor with the specified details.
    public Visitor(int visitorID, String name, int age, String ticketType){

        Objects.requireNonNull(name,"Visitor name must not be null.");
        Objects.requireNonNull(ticketType,"Ticket type must not be null.");

        if (visitorID <= 0){
            throw new IllegalArgumentException("Visitor ID must be positive.");
        }

        if (name.isBlank()){
            throw new IllegalArgumentException("Visitor name must not be blank.");
        }

        if (age <= 0){
            throw new IllegalArgumentException("Visitor age must not be negative.");
        }

        if (ticketType.isBlank()){
            throw new IllegalArgumentException("Ticket type must not be blank.");
        }

        this.visitorID = visitorID;
        this.name = name.trim();
        this.age = age;
        this.ticketType = ticketType.trim();
    }

    //Constructs a visitor with the default ticket type.
    public Visitor(int visitorID, String name, int age){
        this(visitorID, name, age, DEFAULT_TICKET_TYPE);
    }

    //Returns the visitor identifier.
    public int getVisitorID(){
        return visitorID;
    }

    //Returns the visitor's name.
    public String getName(){
        return name;
    }

    //Returns the visitor's age.
    public int getAge(){
        return age;
    }

    //Returns the visitor's ticket type.
    public String getTickerType(){
        return ticketType;
    }

    /**
     * Compares visitors by age in ascending order.
     * Visitor IDs are used to resolve equal ages.
    */

    @Override 
    public int compareTo(Visitor other){

        int ageComparison = Integer.compare(this.age, other.age);

        if(ageComparison != 0){
            return ageComparison;
        }

        return Integer.compare(this.visitorID, other.visitorID);
    }

    /**
     *Determines whether two objects represent the same visitor.
     Visitor identity is based on the unique visitor ID.
    */
   @Override 
   public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Visitor)) {
            return false;
        }

        Visitor other = (Visitor) obj;

        return this.visitorID == other.visitorID;
    }

    //Returns a hash code based on the visitor identifier.
    @Override 
    public int hashCode() {
        return Integer.hashCode(visitorID);
    }

    //Returns a readdable description of the visitor.
    @Override
    public String toString(){
        return "Visitor [ID=" + visitorID
            + ", Name=" + name
            + ", Age=" + age
            + ", Ticket Type=" + ticketType
            + "]";
    }
}
