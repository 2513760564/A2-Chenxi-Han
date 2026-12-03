import java.util.ArrayList;
import java.util.Collections;

/**
 * Demonstrates the theme park attraction and visitor management system.
 * The application is divided into eight logical parts to demonstrate the functionality of the system.
 */
public class AssignmentTwo {
    //Entry point of the application.
    public static void main(String[] args){
        System.out.println("====================================");
        System.out.println("THEME PARK MANAGEMENT SYSTEM");
        System.out.println("====================================");

        //Part 1 - Modelling the park's people

        System.out.println("\nPart 1 - MODELLING THE PARK'S PEOPLE");
        System.out.println("------------------------------------");

        //Create staff members.
        Staff staffA = new Staff(
                  1001, "Emma Wilson", 32, "Ride Operator");
    
        Staff staffB = new Staff(
                  1002,"James Brown", 40, "Safety Inspector");

        Staff staffC = new Staff(
                  1003, "Olivia Taylor", 28, "Show Operator");
                
        //Create visitors using both constructors.
        Visitor visitorA = new Visitor(
                2001,"Alex Lee", 25, "Premium");

        Visitor visitorB = new Visitor(
                2002, "Emily Cheni", 18);

        Visitor visitorC = new Visitor(
                2003,"Daniel Smith", 12);

        Visitor visitorD = new Visitor(
                2004, "Alex Lee", 25,"Standard");
            
        // Store visitors in an ArrayList.
        ArrayList<Visitor> visitors = new ArrayList<>();

        visitors.add(visitorA);
        visitors.add(visitorB);
        visitors.add(visitorC);
        visitors.add(visitorD);

        //Display visitors in their original order.
        System.out.println("\n[Visitor Details]");

        for (Visitor visitor : visitors){
            System.out.println(visitor);
        }

        //Sort visitors using their natural ordering.
        Collections.sort(visitors);

        System.out.println("\n[Visitors Sorted by Age]");

        for (Visitor visitor : visitors){
            System.out.println(visitor);
        }

        //Demonstrate visitor identify.
        Visitor sameVisitor = new Visitor(
                2001, "Alex Lee", 25, "Premium");
        
        System.out.println("\n[Visitor Identity Check]");

        System.out.println("Same Object reference: "
                + (visitorA == sameVisitor));
        
        System.out.println("Same Visitor ID: "
                + visitorA.equals(sameVisitor));
        
        System.out.println("Matching hash codes: "
                + (visitorA.hashCode() == sameVisitor.hashCode()));
        
        System.out.println("Visitor found is collection: "
                + visitors.contains(sameVisitor));
        
        //Demonstrate argument validation.
        System.out.println("\n[Argument Validation]");

        try {
            new Visitor(2005, "Invalid Visitor", -5);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected invalid visitor: "
                + e.getMessage());
        }

        try {
            new Visitor(2006, null, 20);
        } catch (NullPointerException e){
            System.out.println("Rejected missing name: "
                + e.getMessage());
        }
        
        System.out.println("\nPart 1 demonstration completed.");
        
        
        //Park 2 - Modelling the park's attractions

        System.out.println("\nPART 2 - MODELLING THE PARK'S ATTRACTIONS");
        System.out.println("--------------------------------------------");
        {
            //Create independent staff for Part 2.
            Staff rideOperator = new Staff(
                    1101, "Sophia Wilson", 29, "Show Operator"); 
            Staff showOperator = new Staff(
                    1102, "Sophia Wilson", 29, "Show Operator");
            Staff inspector = new Staff(
                    1103, "William Taylor", 42, "Safety Inspector");

            //Create attractions and an independent facility.
            Ride rollerCoaster = new Ride(
                    "R001", "Roller Coaster", 4);

            Ride ferrisWheel = new Ride(
                    "R002", "Ferris Wheel", 6);

            Show magicShow = new Show(
                    "S001", "Magic Show", 8);

            Toilet centralToilet = new Toilet(
                    "T001", "Central Park Toilet");
            
            //Display the initial facility details.
            System.out.println("\n[Initial Facility Details");
            System.out.println(rollerCoaster);
            System.out.println(ferrisWheel);
            System.out.println(magicShow);
            System.out.println(centralToilet);

            //Demonstrate operator assignment.
            System.out.println("\n[Operator Assignment]");

            rollerCoaster.assignOperator(rideOperator);
            magicShow.assignOperator(showOperator);

            System.out.println(rollerCoaster);
            System.out.println(magicShow);

            //Demonstrate operator removal and reassignment.
            System.out.println("\n[Operator Removal]");

            rollerCoaster.removeOperator();

            System.out.println("Roller Coaster has operator: "
                    + rollerCoaster.hasOperator());

            //Demostrate polymorphic attraction behaviour.
            System.out.println("\n[Attraction Operation Rules]");

            ArrayList<Attraction> attractions = new ArrayList<>();

            attractions.add(rollerCoaster);
            attractions.add(ferrisWheel);
            attractions.add(magicShow);

            for (Attraction attraction : attractions){
                
                System.out.println(attraction.getName()
                    + " allows an empty cycle: "
                    + attraction.canRunWithEmptyQueue());
            }

            //Inspect different facilities through one interface.
            System.out.println("\n[Ride Safety Inspection]");
            inspector.performInspection(rollerCoaster, "Passed");
            System.out.println("\n[Toilet Inspection]");
            inspector.performInspection(centralToilet, "Clean and operational");

            //Display the resulting inspection records.
            System.out.println("\n[Final Facility Details]");

            System.out.println(rollerCoaster);
            System.out.println(centralToilet);

            //Demonstrate argument validation.
            System.out.println("\n[Argument Validation]");

            try{
                new Ride("R003", "Invalid Ride", 0);

            } catch (IllegalArgumentException e) {

                System.out.println("Rejected invalid attraction: " + e.getMessage());
            }

            //Demonstrate invlid inspection state handling.
            System.out.println("\n[Inspection State Validation]");

            try {
                centralToilet.finishInspection("Passed");

            } catch (IllegalStateException e) {

                System.out.println("Rejected invalid inspection: " + e.getMessage());
            }

            System.out.println("\nPart 2 demonstration comppeted.");





        }

        //Park 3 - The waiting line

        //Park 4 - The visit history

        //Park 5 - Operating an attraction

        //Park 6 - Managing the park

        //Park 7 - Backing up and restoring the park

        //Park 8 - Running the park concurrently
    }
}
