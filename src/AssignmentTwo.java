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

        System.out.println("\n[Staff Details");
        System.out.println(staffA);
        System.out.println(staffB);
        System.out.println(staffC);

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

        System.out.println("\nPART 3 - THE WAITING LINE");
        System.out.println("-------------------------------");

        {
                //Create an independent attraction for part 3.
                Attraction adventureRide = new Ride("R301", "Adventure Ride", 2);

                //Create visitors for the waiting line.
                Visitor visitor1 = new Visitor(3001, "Alice Johnson", 24, "Premium");
                Visitor visitor2 = new Visitor(3002, "Ben Smith", 19);
                Visitor visitor3 = new Visitor(3003, "Chole wilson", 30);
                Visitor visitor4 = new Visitor(3004, "David Brown", 16);

                //Display the initial empty waiting line.
                System.out.println("\n[Initial Waiting Line]");

                adventureRide.displayWaitingLine();

                //Add visitors in arrival order.
                System.out.println("\n[Adding Visitors to Queue]");

                adventureRide.addVisitorToQueue(visitor1);
                adventureRide.addVisitorToQueue(visitor2);
                adventureRide.addVisitorToQueue(visitor3);
                adventureRide.addVisitorToQueue(visitor4);

                //Demonstrate that waiting capacity is unrestricted.
                System.out.println("\n[Capacity and Queue Size]");
                System.out.println("Maximum visitors perr cycle: "
                        + adventureRide.getCapacity());
                System.out.println("Current waiting visitors: "
                        +adventureRide.getWaitingCount());
                
                //Display all waiting visitors in FIFO order.
                adventureRide.displayWaitingLine();

                //Inspect the next visitor without removing them.
                System.out.println("\n[Next Visitor Check]");
                System.out.println("Next visitor: " + adventureRide.peekNextVisitor());
                System.out.println("Queue size after peek: " + adventureRide.getWaitingCount());

                //Remove the first visitor.
                System.out.println("\n[Removing Next Visitor]");
                Visitor removedVisitor = adventureRide.removeNextVisitor();
                System.out.println("Removed visitor: " + removedVisitor);
                System.out.println("FIFO order correct: " + visitor1.equals(removedVisitor));

                //Display the remaining visitors.
                adventureRide.displayWaitingLine();

                //Remove all remaining visitors.
                System.out.println("\n[Clearing Waiting Line]");

                while (adventureRide.hasWaitingVisitors()){
                        adventureRide.removeNextVisitor();
                }

                //Demonstrate handling an empty queue.
                System.out.println("\n[Empty Queue Handling]");

                adventureRide.removeNextVisitor();
                adventureRide.displayWaitingLine();

                System.out.println("Visitors still waiting: " + adventureRide.hasWaitingVisitors());

                //Demonstrate argument validation.
                System.out.println("\n[Argument Validation]");

                try {
                     adventureRide.addVisitorToQueue(null);

                } catch (NullPointerException e) {

                        System.out.println("Rejected invalid visitor: " + e.getMessage());
                }

                System.out.println("\nPart 3 demonstration completed.");
        }

        //Park 4 - The visit history

        System.out.println("\nPART 4 - THE VISIT HISTORY");
        System.out.println("-----------------------------------");

        {
                //Create an independent attraction for Part 4.
                Attraction historyRide = new Ride("R401", "Sky Adventure", 4);

                //Create visitors with diffrent ages and ticket types.
                Visitor visitor1 = new Visitor(4001, "Alex Lee", 25, "Premium");
                Visitor visitor2 = new Visitor(4002, "Emliy Chen", 18);
                Visitor visitor3 = new Visitor(4003, "Alex Lee", 12, "Standard");
                Visitor visitor4 = new Visitor(4004, "Daniel Smith", 30);

                //Demonstrate the initial empty history.
                System.out.println("\n[Recording Visitor History]");

                historyRide.recordVisitor(visitor1);
                historyRide.recordVisitor(visitor2);
                historyRide.recordVisitor(visitor3);

                //Record a repeat visit by the same visitor.
                historyRide.recordVisitor(visitor1);
                historyRide.recordVisitor(visitor4);

                //Display the original history.
                historyRide.displayVisitHistory();

                //Demostrate menbership using a new equal object.
                System.out.println("\n[Visitor History Search]");

                Visitor existingVisitor = new Visitor(4001, "Alex Lee", 25, "Premium");
                Visitor unknownVisitor = new Visitor(4999,"Unknown Visitor", 22);

                System.out.println("EXisting visitor found: " + historyRide.hasServedVisitor(existingVisitor));
                System.out.println("Unknown visitor found: " + historyRide.hasServedVisitor(unknownVisitor));

                //Display the total number of visits.
                System.out.println("\n[Visit History Count]");

                int totalVisits = historyRide.getServedCount();

                System.out.println("Total recorded visits: " + totalVisits);
                System.out.println("Repeat visits retained: " + (totalVisits == 5));

                //Take a snapshot of the original order.
                ArrayList<Visitor> orginalHistory = 
                      new ArrayList<>(historyRide.getVisitHistorySnapshot());

                //Display the history using natural ordering.
                System.out.println("\n[Natural Ordering]");

                historyRide.displayVisitHistoryByAge();

                //Display the history using alternative ordering.
                System.out.println("\n[Alternative Ordering]");

                historyRide.displayVisitHistoryByName();

                //Confirm that sorting did not change the history;
                System.out.println("\n[Original History Verfication]");
                System.out.println("Original order preserved: "
                        + orginalHistory.equals(historyRide.getVisitHistorySnapshot()));

                historyRide.displayVisitHistory();

                //Demostrate encapsulation of the history.
                System.out.println("\n[History Encapsulation]");

                try {
                        historyRide.getVisitHistorySnapshot().clear();
                } catch (UnsupportedOperationException e) {

                        System.out.println("External modification rejected.");
                }

                System.out.println("History count after modification attempt: "
                        + historyRide.getServedCount());

                //Demostrate argument validation.
                System.out.println("\n[Argument Validation]");

                try {
                        historyRide.recordVisitor(null);
                } catch (NullPointerException e) {

                        System.out.println("Rejected invalid visitor: "
                                + e.getMessage());
                }

                System.out.println("\nPart 4 demostration completed.");                
        }

        //Park 5 - Operating an attraction

        System.out.println("\nPART5 - OPERATING AN ATTRACTION");
        System.out.println("-------------------------------------");

        {
                //Create staff members.
                Staff rideOperator = new Staff(5101, "Michael Brown", 35, "Ride Operator");
                Staff showOperator = new Staff(5102, "Sophia Wilson", 29, "Show Operator");

                //Create attrctions with independent operating states.
                Ride thunderCoaster = new Ride("R501", "Thunder Coaster",2);
                Show dolphinShow = new Show("S501", "Doplhin Show", 3);

                //Create visitors.
                Visitor visitor1 = new Visitor(5001,"Alice Johnson", 24, "Premium");
                Visitor visitor2 = new Visitor(5002,"Ben Smith", 19);
                Visitor visitor3 = new Visitor(5003,"Chloe Wilson", 30);
                Visitor visitor4 = new Visitor(5004,"David Brown", 16);
                Visitor visitor5 = new Visitor(5005,"Emily Taylor", 22);

                //============================
                //Ride operation demontration
                //============================

                System.out.println("\n[RIDE OPERATION]");

                thunderCoaster.addVisitorToQueue(visitor1);
                thunderCoaster.addVisitorToQueue(visitor2);
                thunderCoaster.addVisitorToQueue(visitor3);

                System.out.println("\n[Initial Ride State]");

                displayCycleState(thunderCoaster);

                //Attempt to operation without an operator.
                System.out.println("\n[Test 1 - Ride Without Operator]");

                thunderCoaster.runCycle();
                displayCycleState(thunderCoaster);

                //Assign an operator.
                thunderCoaster.assignOperator(rideOperator);

                //Close the ride for inspection.
                System.out.println("\n[Test 2 - Ride Under Inspection]");

                thunderCoaster.beginInspection();
                thunderCoaster.runCycle();
                displayCycleState(thunderCoaster);
                thunderCoaster.finishInspection("Passed");

                //Run the first successful cycle.
                System.out.println("\n[Test 3 - First Ride Cycle]");

                int firstBatch = thunderCoaster.runCycle();

                System.out.println("First batch served: " + firstBatch);
                displayCycleState(thunderCoaster);

                //Run the second cycle with fewer visitors.
                System.out.println("\n[Test 4 - Second Ride Cycle]");

                int secondBatch = thunderCoaster.runCycle();

                System.out.println("Second batch served: " + secondBatch);

                displayCycleState(thunderCoaster);

                //Attempt to run with an empty waiting line.
                System.out.println("\n[Test 5 - Ride With Empty Queue]");

                thunderCoaster.runCycle();
                displayCycleState(thunderCoaster);

                //=============================
                //Show operation demonstration
                //=============================

                System.out.println("\n[SHOW OPERATION]");

                dolphinShow.addVisitorToQueue(visitor4);
                dolphinShow.addVisitorToQueue(visitor5);

                System.out.println("\n[Initial Show State]");

                displayCycleState(dolphinShow);

                //Demostrate that show also require an operator.
                System.out.println("\n[Test 6 - Show Without Operator]");

                dolphinShow.runCycle();

                displayCycleState(dolphinShow);

                dolphinShow.assignOperator(showOperator);

                //Run a show with visitors.
                System.out.println("\n[Test 7 - Show With Audience]");

                int showVisitors = dolphinShow.runCycle();

                System.out.println("Show visitors served: " + showVisitors);

                displayCycleState(dolphinShow);

                //Run a show without visitors.
                System.out.println("\n[Test 8 - Show Without Audience");

                int emptyShowVisitors = dolphinShow.runCycle();

                System.out.println("Empty show visitors served: " + emptyShowVisitors);

                displayCycleState(dolphinShow);

                //===============================
                //Final operation summary
                //===============================
                System.out.println("\n[Final Operation Summary]");

                System.out.println(thunderCoaster);
                System.out.println(dolphinShow);

                System.out.println("Ride completed cycles: " 
                        + thunderCoaster.getCycleCount());
                System.out.println("Show completed cycles: " 
                        + dolphinShow.getCycleCount());
                System.out.println("Combined visitors served: "
                        +(thunderCoaster.getServedCount()
                        + dolphinShow.getServedCount()));

                System.out.println("Ride cycle count correct: "
                        +(thunderCoaster.getCycleCount() == 2));

                System.out.println("Show cycle count courrect: "
                        + (dolphinShow.getCycleCount() == 2));

                System.out.println("Ride history correct: " 
                        + (thunderCoaster.getServedCount() == 3));

                System.out.println("Show history correct: "
                        + (dolphinShow.getServedCount() == 2));

                System.out.println("\nPart 5 demonstration completed.");        
        }

        //Park 6 - Managing the park
        System.out.println("\nPART 6 - MANAGING THE PARK");
        System.out.println("-------------------------------------");

        {
                //Create an independent theme park for park 6.
                ThemePark park = new ThemePark();

                //Create staff members,
                Staff staff1 = new Staff(6101, "Michael Brown", 35, "Ride Operator");
                Staff staff2 = new Staff(6102, "Sophia Wilson", 29, "Show Operator");
                Staff staff3 = new Staff(6103, "James Taylor", 42, "Ride Operator");

                //Create different types of attractions.
                Ride adventureCoaster = new Ride("R601", "Adventure Coaster", 2);
                Show magicTheatre = new Show("S601", "Magic Theatre", 3);
                Ride giantWheel = new Ride("R602", "Giant Wheel", 2);

                //Demonstrate the initial empty park.
                System.out.println("\n[Initial Park State]");

                park.displayAttractions();

                System.out.println("Initial distinct visitors: " + park.getDistinctVisitorCount());

                //Register attractions.
                System.out.println("\n[Attraction Registraction]");

                park.registerAttraction(adventureCoaster);
                park.registerAttraction(magicTheatre);
                park.registerAttraction(giantWheel);

                park.displayAttractions();

                //Demonstrate duplicate identifier protection.
                System.out.println("\n[Duplicate ID Validation]");

                Ride duplicateRide = new Ride("R601", "Duplicate Ride", 4);

                boolean duplicateRegistered = park.registerAttraction(duplicateRide);

                System.out.println("Duplicate registration rejected: " + !duplicateRegistered);
                System.out.println("Registered attractions: " + park.getAttractionCount());

                //Demonstrate direct lookup by attraction ID.
                System.out.println("\n[Attraction Lookup]");
                Attraction foundAttraction = park.findAttraction("R601");
                System.out.println("Lookup result: " + foundAttraction);
                System.out.println("Original attraction preserved: " + (foundAttraction == adventureCoaster));
                Attraction missingAttraction = park.findAttraction("UNKNOWN");
                System.out.println("Unknown attraction handled: " + (missingAttraction == null));

                //Assign operators to all attractions.
                System.out.println("\n[Operator Assignment]");

                adventureCoaster.assignOperator(staff1);
                magicTheatre.assignOperator(staff2);
                giantWheel.assignOperator(staff3);

                //Create visitors shared across attractions.
                Visitor visitor1 = new Visitor(5001, "Alice Johnson", 24, "Premium");
                Visitor visitor2 = new Visitor(5002, "Ben Smith", 19);
                Visitor visitor3 = new Visitor(5003, "Chloe Wilson", 30);
                Visitor visitor4 = new Visitor(5004, "David Brown", 16);
                Visitor visitor5 = new Visitor(5005, "Emily Taylor", 22);

                //A sparate object representing the same visitor.
                Visitor repeaVisitor = new Visitor(5001, "Alice Johnson", 24, "Premium");

                //=============================
                //Adventure Coaster: 3 visits
                //=============================
                System.out.println("\n[Operating Adventure Coaster]");

                adventureCoaster.addVisitorToQueue(visitor1);
                adventureCoaster.addVisitorToQueue(visitor2);
                adventureCoaster.runCycle();

                //Alice returns for another ride.
                adventureCoaster.addVisitorToQueue(repeaVisitor);
                adventureCoaster.runCycle();

                //=============================
                //Magic Theatre: 3 visits
                //=============================
                System.out.println("\n[Operating Magic Theatre]");

                magicTheatre.addVisitorToQueue(visitor1);
                magicTheatre.addVisitorToQueue(visitor3);
                magicTheatre.addVisitorToQueue(visitor4);
                magicTheatre.runCycle();

                //=============================
                //Giant Wheel: 2 visits
                //=============================
                System.out.println("\n[Operating Giant Wheel]");

                giantWheel.addVisitorToQueue(visitor2);
                giantWheel.addVisitorToQueue(visitor5);
                giantWheel.runCycle();

                //Add a visitor who has not yet been served.
                Visitor waitingVisitor = new Visitor(5006, "Oliver Green", 21);
                giantWheel.addVisitorToQueue(waitingVisitor);

                //Display the final state of all attractions.
                System.out.println("\n[Final Attraction States]");
                park.displayAttractions();

                //Report the visit count for every attraction.
                park.reportAttractionVisits();

                //Calculate park-wide statistics.
                System.out.println("\n[Park-Wide Statistics]");
                int totalVisits = park.getTotalVisits();
                int distinctVisitors = park.getDistinctVisitorCount();
                System.out.println("Total visits: " + totalVisits);
                System.out.println("Distinct visitors: " + distinctVisitors);
                System.out.println("Additional repeat visits: " + (totalVisits - distinctVisitors));

                //Verify expected results.
                System.out.println("\n[Statistics Verification]");
                System.out.println("Attraction count correct: " + (park.getAttractionCount() == 3));
                System.out.println("Adventure Coaster visits correct: " + (adventureCoaster.getServedCount() == 3));
                System.out.println("Magic Theatre visits correct: " + (magicTheatre.getServedCount() == 3));
                System.out.println("Giant Wheel visits correct: " + (giantWheel.getServedCount() == 2));
                System.out.println("Total visits correct: " + (totalVisits == 8));
                System.out.println("Distinct visitor count correct: " + (distinctVisitors ==5));
                System.out.println("Duplicate visitor identify recognised: " + visitor1.equals(repeaVisitor));
                System.out.println("Waiting visitor excluded from history: " + !giantWheel.hasServedVisitor(waitingVisitor));
                System.out.println("Visitors still waiting at Giant Wheel: " + giantWheel.getWaitingCount());
                
                //Demonstrate collection encapsulation.
                System.out.println("\n[Park Encapsulation]");
                try {
                        park.getAttractionsSnapshot().clear();
                } catch (UnsupportedOperationException e) {

                        System.out.println("External modification rejected.");
                }

                System.out.println("Attractions after modification attempt: " + park.getAttractionCount());

                //Demonstrate invalid argument handling.
                System.out.println("\n[Argument Validation]");
                try {
                        park.registerAttraction(null);
                } catch (NullPointerException e) {

                        System.out.println("Rejected invalid attraction: " + e.getMessage());
                }

                System.out.println("\nPart 6 demonstraction completed.");
        }

        //Park 7 - Backing up and restoring the park

        //Park 8 - Running the park concurrently
    }
    //Displays the current operating state of an attraction.
    private static void displayCycleState(Attraction attraction) {
        
        System.out.println("\n[Current Attraction State]");
        System.out.println(attraction);
        System.out.println("Completed cycles: " + attraction.getCycleCount());

        attraction.displayWaitingLine();
        attraction.displayVisitHistory();
    }
}
