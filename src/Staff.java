import java.util.Objects;

/**
 * Represents a staff member working at the theme park.
 * Each staff member has an identifier, name, age and role.
 */
public class Staff{

    private int staffID;
    private String name;
    private int age;
    private String role;

    //Constructs a staff member with the specified details.
    public Staff(int staffID, String name, int age, String role){

        Objects.requireNonNull(name, "Staff name must not be null.");
        Objects.requireNonNull(role, "Staff role must not be null.");

        if (staffID <= 0) {
            throw new IllegalArgumentException("Staff ID must be positive.");
        }

        if (name.isBlank()){
            throw new IllegalArgumentException("Staff name must not be blank.");  
        }

        if (age <= 0) {
            throw new IllegalArgumentException("Staff age must not be negative.");
        }

        if (role.isBlank()){
            throw new IllegalArgumentException("Staff role must not be blank.");  
        }

        this.staffID = staffID;
        this.name = name.trim();
        this.age = age;
        this.role = role.trim();
    }

    //Returns the staff identifier.
    public int getStaffID(){
        return staffID;
    }

    //Returns the staff member's name.
    public String getName(){
        return name;
    }

    //Returns the staff member's age.
    public int getAge(){
        return age;
    }

    //Returns the role of this staff member.
    public String getRole() {
        return role;
    }

    /**   
     * Performs an inspection on any inspectable facility.
     * The facility remains closed during the inspection and reopens when the result has been recorded.
     */
    public void performInspection(Inspectable facility, String result){
        
        Objects.requireNonNull(facility, "Inspectable facility must not be null.");
        Objects.requireNonNull(result, "Inspection result must not be null.");

        if(result.isBlank()){
            throw new IllegalArgumentException("Inspection result must not be blank.");
        }

        System.out.println("\n[INSPECTIOIN] " + name 
                + "is inspecting " + facility.getName() + ".");
        
        facility.beginInspection();

        System.out.println("Open during inspection: " + facility.isOpen());

        facility.finishInspection(result);

        System.out.println("Open after inspection: " + facility.isOpen());

        System.out.println("Recorded result: " + facility.getLastInspectionResult());
    }

    //Returns a readdable description of the staff member.
    @Override 
    public String toString(){
        return "Staff [ID=" + staffID
                + ", Name=" + name
                + ", Age=" + age
                + ", Role=" + role
                + "]";
    }
}