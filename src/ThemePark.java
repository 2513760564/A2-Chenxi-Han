import java.util.HashMap;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Represents a theme park that manages multiple attractions
 * Provides attraction registration, direct lookup,
 * visit reporting and distinct visitor statistics.
 */
public class ThemePark {

    private final HashMap<String, Attraction> attractions = new HashMap<>();

    /**
     * Registers an attraction using its unique identifier.
     * Duplicate identifiers are rejected.
     */
    public boolean registerAttraction(Attraction attraction) {

        Objects.requireNonNull(attraction, "Attraction must not be null.");

        String attractionID = attraction.getAttractionID();

        if (attractions.containsKey(attractionID)) {

            System.out.println("[PARK] Registraction rejected: "
                + "attraction ID " + attractionID
                + " already exists.");

            return false;
        }

        attractions.put(attractionID, attraction);

        System.out.println("[PARK] Registered "
            + attraction.getName()
            + " ID=" + attractionID + ").");

        return true;
    }

    //Retrieves an attraction directily by its identifier.
    public Attraction findAttraction(String attractionID) {

        Objects.requireNonNull(attractionID, "Attraction ID must not be null.");

        if (attractionID.isBlank()) {
            throw new IllegalArgumentException("Attraction ID must not be blank");
        }

        Attraction attraction = attractions.get(attractionID.trim());

        if (attraction == null) {

            System.out.println("[PARK] Attraction not found: " + attractionID);

        } else {

            System.out.println("[PARK] Found attraction: "
                + attraction.getName()
                +" (ID=" + attraction.getAttractionID()
                + ").");
        }
        return attraction;
    }

    //Returns the number of registered attractions.
    public int getAttractionCount(){
        return attractions.size();
    }

    //Returns an immutable snapshot of registered attractions ordered by their identifiers.
    public List<Attraction> getAttractionsSnapshot(){

        ArrayList<String> sortedIDs = new ArrayList<>(attractions.keySet());

        Collections.sort(sortedIDs);

        ArrayList<Attraction> snapshot = new ArrayList<>();

        for (String attractionID : sortedIDs) {
            snapshot.add(attractions.get(attractionID));
        }

        return List.copyOf(snapshot);
    }

    //Displays all registered attractions.
    public void displayAttractions() {

        System.out.println("\n[Registered Attractions]");
        System.out.println("Total attractions: " + getAttractionCount());

        if (attractions.isEmpty()) {

            System.out.println("No attractions are registered.");

            return;
        }

        for (Attraction attraction : getAttractionsSnapshot()) {
            System.out.println(attraction);
        }
    }

    //Reports the total number of visits served by each registered attraction.
    public void reportAttractionVisits(){

        System.out.println("\n[Attraction Visit Report]");

        if (attractions.isEmpty()) {

            System.out.println("No attractions are available to report.");

            return;
        }

        for (Attraction attraction : getAttractionsSnapshot()) {

            int visits = attraction.getVisitHistorySnapshot().size();

            System.out.println(
                attraction.getAttractionID()
                + " - " + attraction.getName()
                + "; " + visits + " visits");
        }
    }

    /**
     * Calculates the total number of visits across the park.
     * Repeat visits are counted separately.
     */
    public int getTotalVisits() {

        int totalVisits = 0;

        for (Attraction attraction : attractions.values()) {

            totalVisits += attraction.getVisitHistorySnapshot().size();
        }

        System.out.println("[PARK] Total visits across park: " + totalVisits);

        return totalVisits;
    }

    /**
     * Calculates the number of distinct visitors seved accross all registered attraction.
     * Visitors are identified by their unique visitor IDs.
     * Repeat visits are counted only once.
     */
    public int getDistinctVisitorCount() {

        HashSet<Visitor> distinctVisitors = new HashSet<>();

        for (Attraction attraction : attractions.values()) {

            distinctVisitors.addAll(attraction.getVisitHistorySnapshot());
        }

        int count = distinctVisitors.size();

        System.out.println("[PARK] Total distinct visitors: " + count);

        return count;
    }    
}
