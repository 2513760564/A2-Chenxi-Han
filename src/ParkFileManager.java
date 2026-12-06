import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

/**
 * Manages the backup and restoration of theme park data.
 * Uses a tagged text format to preserve attraction state, staff details, waiting lines and visit histories.
 */
public class ParkFileManager {

    private static final String HEADER = "PARK|1";
    private static final String FOOTER = "END";

    //Saves the complete attraction state of a theme park.
    public static  void savePark(ThemePark park, String filename)
            throws IOException {

            Objects.requireNonNull(park, "Park must not be null.");
            System.out.println("[BACKUP] Saving park to " + filename);
            ArrayList<String> records = new ArrayList<>();
            records.add(HEADER);

            for (Attraction attraction : park.getAttractionsSnapshot()) {

                String type;
                String inspectionResult = "-";

                if (attraction instanceof Ride) {

                    type = "RIDE";
                    Ride ride = (Ride) attraction;
                    inspectionResult = ride.getLastInspectionResult();
                } else if(attraction instanceof Show) {

                    type = "SHOW";
                } else {
                    throw new IOException("Unsupported attraction type.");
                }

                //Save the attraction's basic and operating state.
                records.add("A"
                        + "|" + type
                        + "|" + text(attraction.getAttractionID())
                        + "|" + text(attraction.getName())
                        + "|" + attraction.getCapacity()
                        + "|" + attraction.getCycleCount()
                        + "|" + attraction.isOpen()
                        + "|" + text(inspectionResult));

                //Save the assigned operator, if one exists.
                Staff operator = attraction.getOperator();

                if (operator != null) {

                    records.add("O"
                        + "|" + text(attraction.getAttractionID())
                        + "|" + operator.getStaffID()
                        + "|" + text(operator.getName())
                        + "|" + operator.getAge()
                        + "|" + text(operator.getRole()));    
                }

                //Save waiting visitors in FIFO order.
                for (Visitor visitor : attraction.getWaitingLineSnapshot()) {

                    records.add(visitorRecord("Q", attraction, visitor));
                }

                //Save history in its original recording order.
                for (Visitor visitor : attraction.getVisitHistorySnapshot()) {

                    records.add(visitorRecord("H", attraction, visitor));
                }
            }

            records.add(FOOTER);

            //Open the file only after preparing all records.
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))){

                for (String record : records) {

                    writer.write(record);
                    writer.newLine();
                }
            }

            System.out.println("[BACKUP] Back completed successfully.");
            System.out.println("[BACKUP] Attractions saved: " + park.getAttractionCount());
            System.out.println("[BACKUP] Lines written: " + records.size());
        }

        //Creates a waiting-line or history record for a visitor.
        private static String visitorRecord(String tag, Attraction attraction, Visitor visitor) throws IOException{

            return tag
                     + "|" + text(attraction.getAttractionID())
                     + "|" + visitor.getVisitorID()
                     + "|" + text(visitor.getName())
                     + "|" + visitor.getAge()
                     + "|" + text(visitor.getTicketType());
        }

        //Validates text for the selected backup format.
        private static String text(String value) throws IOException{

            if (value == null || value.isBlank()) {

                throw new IOException("Backup contains an empty text field.");
            }

            if (value.contains("|")
                    || value.contains("\n")
                    || value.contains("\r")) {

                throw new IOException("Text fields cannot contaion delimiters " + "or line breaks: " + value);

            }
            return value;
        }
        /** 
         * Restores a theme park from a backup file.
         * All records are checked before the new park is returned.
        */
       public static  ThemePark loadPark(String filename) throws IOException, ParkRestoreException {

        System.out.println("[RESTORE] Loading park from " + filename);

        //Build a separate candidate park.
        ThemePark restoredPark = new ThemePark();
        ArrayList<String> errors = new ArrayList<>();

        //Reuse people with matching IDs and details.
        HashMap<Integer, Visitor> visitors = new HashMap<>();
        HashMap<Integer, Staff> staffMembers = new HashMap<>();

        boolean footerFound = false;
        int lineNumber = 1;

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {

            String header = reader.readLine();

            if (!HEADER.equals(header)) {

                errors.add("Line 1: Ivalid or missing backup header.");
            }
            String line;
            while ((line = reader.readLine()) != null) {
                lineNumber++;

                //Do not allow additional records after END.
                if (footerFound) {
                    errors.add("Line " + lineNumber + ": Unexpected data after END.");
                    continue;
                }

                if(FOOTER.equals(line)) {
                    footerFound = true;
                    continue;
                }

                try {
                    restoreRecord(line, restoredPark, visitors, staffMembers);

                } catch (IllegalArgumentException e) {

                    //Collect the error and continue reading.
                    errors.add("Line " + lineNumber + ": " + e.getMessage());  
                }
            }
        }

        if (!footerFound) {
            errors.add("Missing END record. " + "Backup may be incomplete.");
        }

        //Reject the candidate park if any record was invalid.
        if (!errors.isEmpty()) {
            String message = "Backup contains " + errors.size() + " error(s).";
            for (String error : errors) {
                message += "\n" + error;
            }

            throw new ParkRestoreException(message);
        }
        System.out.println("[RESTORE] Restroation completed successfully.");
        System.out.println("[RESTORE] Attractions restored: " + restoredPark.getAttractionCount());

        return restoredPark;
    }
    //Parses and restores a single tagged backup record.
    private  static void restoreRecord(
        String line,
        ThemePark park,
        HashMap<Integer, Visitor> visitors,
        HashMap<Integer, Staff> staffMembers) {

        String[] fields = line.split("\\|", -1);

        switch (fields[0]) {

            case "A":
                restoreAttraction(fields, park);
                break;

            case "O" :{
                requireFieldCount(fields, 6);

                Attraction attraction = requireAttraction(park, fields[1]);

                if(attraction.hasOperator()) {
                    throw new IllegalArgumentException("Duplicate operator record for " + fields[1]);
                }

                Staff staff = restoreStaff(fields, staffMembers);
                attraction.assignOperator(staff);
                break;
            }

            case "Q": {

                requireFieldCount(fields, 6);
                Attraction attraction = requireAttraction(park,fields[1]);
                Visitor visitor = restoreVisitor(fields, visitors);
                attraction.addVisitorToQueue(visitor);
                break;
            }

            case "H": {

                requireFieldCount(fields, 6);
                Attraction attraction = requireAttraction(park, fields[1]);
                Visitor visitor = restoreVisitor(fields, visitors);
                attraction.recordVisitor(visitor);
                break;
            }

            default:
                throw new IllegalArgumentException("Unknown record type: " + fields[0]);
        }
    }
    //Recreates an attraction and registers it in the candidate park.
    private static void restoreAttraction(String[] fields, ThemePark park) {

        requireFieldCount(fields,8);

        String type = fields[1];
        String attractionID = fields[2];
        String name = fields[3];

        int capacity = Integer.parseInt(fields[4]);
        int cycleCount = Integer.parseInt(fields[5]);

        boolean open = parseOpeningStatus(fields[6]);
        String inspectionResult = fields[7];
        Attraction attraction;

        if ("RIDE".equals(type)) {
            attraction = Ride.restore(attractionID, name, capacity, cycleCount, open, inspectionResult);

        } else if ("SHOW".equals(type)) {

            if (!open || !"-".equals(inspectionResult)) {

                throw new IllegalArgumentException("Invalid inspection state for a show.");
            } 

            attraction = Show.restore(attractionID, name, capacity, cycleCount);
        } else {

            throw new IllegalArgumentException("Unknown attraction type: " + type);
        }

        if (!park.registerAttraction(attraction)) {

            throw new IllegalArgumentException("Dupicate attraction ID: " + attractionID);
        }

        System.out.println("[RESTORE] Restored " + attractionID + " with " + cycleCount + " completed cycles.");
    }

    //Restores a visitor while preserving identity across records.
    private static Visitor restoreVisitor( String[] fields, HashMap<Integer, Visitor> visitors) {

        int visitorID = Integer.parseInt(fields[2]);
        String name = fields[3];
        int age = Integer.parseInt(fields[4]);
        String ticketType = fields[5];

        Visitor candidate = new Visitor(visitorID, name, age, ticketType);
        Visitor existing = visitors.get(visitorID);

        if (existing != null) {

            if (!existing.getName().equals(candidate.getName())
                    || existing.getAge() !=candidate.getAge()
                    || !existing.getTicketType().equals(candidate.getTicketType())) {

                throw new IllegalArgumentException("Conflicting details for visitor ID " + visitorID);
            }

            return existing;
        }

        visitors.put(visitorID, candidate);

        return candidate;
    }

    //Restores a staff member while checking identity consistency.
    private static Staff restoreStaff( String[] fields, HashMap<Integer, Staff> staffMembers) {

        int staffID = Integer.parseInt(fields[2]);
        String name = fields[3];
        int age = Integer.parseInt(fields[4]);
        String role = fields[5];

        Staff candidate = new Staff( staffID, name, age, role);
        Staff existing = staffMembers.get(staffID);

        if (existing != null) {

            if (!existing.getName().equals(candidate.getName())
                    || existing.getAge() != candidate.getAge()
                    || !existing.getRole().equals(candidate.getRole())) {

            throw new IllegalArgumentException("Conflicting details for staff ID " + staffID);
            }

            return existing;
        }

        staffMembers.put(staffID, candidate);
        return candidate;

    }

    //Retrieves the attraction referenced by a backup record.
    private static Attraction requireAttraction(ThemePark park, String attractionID) {

        Attraction attraction = park.findAttraction(attractionID);

        if (attraction == null) {

            throw new IllegalArgumentException("Unknown attraction reference: " + attractionID);
        }

        return attraction;
    }

    //Checks that a record contains the expected number of fields.
    private static void requireFieldCount(String[] fields, int expected) {

        if (fields.length != expected) {

            throw new IllegalArgumentException("Expected " + expected + " fields but found " + fields.length + ".");
        }
    }

    //Parses an opening status using strict boolean validation.
    private static boolean parseOpeningStatus(String value) {

        if ("true".equals(value)) {
            return true;
        }

        if ("false".equals(value)) {
            return false;
        }

        throw new IllegalArgumentException("Invalid opening status: " + value);
    }   
}
