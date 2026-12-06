import java.util.Objects;
import java.util.Queue;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;


/**
 * Represents an abstract attraction in the theme park.
 * All attractions share an identifier, name, capacity and an assigned staff operator.
 */
public abstract class Attraction {

    private String attractionID;
    private String name;
    private int capacity;
    private Staff operator;
    private Queue<Visitor> waitingLine = new ArrayDeque<>();
    private ArrayList<Visitor> visitHistory = new ArrayList<>();
    private int cycleCount = 0;

    //Constructs an attraction with its basic details.
    public Attraction(String attractionID, String name, int capacity){

        Objects.requireNonNull(attractionID, "Attraction ID must not be null.");
        Objects.requireNonNull(name, "Attraction name must not be null.");
        
        if (attractionID.isBlank()){
            throw new IllegalArgumentException("Attraction ID must not be blank.");
        }

        if (name.isBlank()){
            throw new IllegalArgumentException("Attraction name must not be blank.");
        }

        if (capacity <= 0){
            throw new IllegalArgumentException("Attraction capacity must be positive.");
        }

        this.attractionID = attractionID.trim();
        this.name = name.trim();
        this.capacity = capacity;
        this.operator = null;
    }

    //Returns the attraction identifier.
    public String getAttractionID(){
        return attractionID;
    }

    //Returns the attraction name.
    public String getName(){
        return name;
    }

    //Reutrns the maximum number of visitors per cycle.
    public int getCapacity(){
        return capacity;
    }

    //Returns the currently assigned operator.
    public Staff getOperator(){
        return operator;
    }

    //Checks whether an operator has been assigned.
    public boolean hasOperator(){
        return operator != null;
    }

    /**
     * Assigns a staff member to operate this attraction.
     * An existing operator is replaced if necessary.
     */
    public void assignOperator(Staff staff){
        Objects.requireNonNull(staff, "Staff must not be null.");

        if (operator != null){
            System.out.println("[OPERATOR]" + name
                    + ": replacing " + operator.getName()
                    + " with " + staff.getName());
        }

        this.operator = staff;

        System.out.println("[OPERATOR]" + staff.getName()
                + "assigned to " + name + ".");
    }

    //Removes the currently assigned operator.
    public void removeOperator(){

        if(operator == null){
            System.out.println("[OPERATOR] " + name
                    + " has no operator to remove.");
            return;
        }

        System.out.println("[OPERATOR] " + operator.getName()
                + " removed from " + name + ".");

        operator = null;
    }

    /**
     * Cheacks whether the attraction is open.
     * Attractions are open by default unless a subclass defines a specific closure condition.
     */
    public boolean isOpen(){
        return true;
    }

    //Defines whether the attraction may run a cycle without waiting visitors.
    public abstract boolean canRunWithEmptyQueue();

    //Returns a readdable descreiption of the attraction, including its operator and completed cycles.
    @Override 
    public String toString(){

        String operatorName = "Unassigned";

        if (operator != null){
            operatorName = operator.getName()
                    + " (ID=" + operator.getStaffID() + ")";
        }

        return "[ID=" + attractionID
                + ", Name=" + name
                + ", Capacity=" + capacity
                + ", Operator=" + operatorName
                + ", Status=" + (isOpen() ? "OPEN" : "CLOSED")
                + ", Waiting=" + waitingLine.size()
                + ", Total Visits=" + visitHistory.size()
                + ", Completed Cycles=" + cycleCount
                + "]";
    }
        //Add a visitor to the end of the waiting line.
    public void addVisitorToQueue(Visitor visitor){

        Objects.requireNonNull(visitor,"Visitor must not be null.");

        waitingLine.offer(visitor);

        System.out.println("[QUEUE] " + visitor.getName()
                + " (ID=" + visitor.getVisitorID() + ")"
                + " joined the waiting line for " + name + ".");
        
        System.out.println("[QUEUE] " + name
                + " waiting visitors: " + waitingLine.size());
    }

    //Removes and returns the next visitor from the waiting line.
    public Visitor removeNextVisitor(){

        Visitor visitor = waitingLine.poll();

        if (visitor == null) {

            System.out.println("[QUEUE] " + name + "has no visitors waiting.");
            return null;
        }

        System.out.println("[QUEUE] "+ visitor.getName()
                + " (ID=" + visitor.getVisitorID() + ")"
                + " removed from the waiting line for "
                + name + ".");

        System.out.println("[QUEUE] " + name
                + " waiting visitors: " + waitingLine.size());
        
        return visitor;
    }

    //Displays all waiting visitors in their arrival order.
    public void displayWaitingLine(){

        System.out.println("\n[Waiting Line - " + name + "]");
        System.out.println("Total waiting visitors: " + waitingLine.size());

        if (waitingLine.isEmpty()) {

            System.out.println("The waiting line is empty.");
            return;
        }

        Iterator<Visitor> iterator = waitingLine.iterator();

        int position = 1;

        while(iterator.hasNext()){

            Visitor visitor = iterator.next();

            System.out.println(position + ". " + visitor);

            position++;
        }
    }

    //Returns the number of visitors currently waiting.
    public int getWaitingCount(){
        return waitingLine.size();
    }

    //Checks whether there are visitors waiting.
    public boolean hasWaitingVisitors(){
        return !waitingLine.isEmpty();
    }

    //Returns the next waiting visitor without removing them.
    public Visitor peekNextVisitor(){
        return waitingLine.peek();
    }

    //Returns an immutable snapshot of the waiting line.
    public List<Visitor> getWaitingLineSnapshot(){
        return List.copyOf(waitingLine);
    }

    /**
     * Records a visitor who has been served by this attraction.
     * Repeat visits are retained as separate history ertries.
     */
    public void recordVisitor(Visitor visitor) {

        Objects.requireNonNull(visitor, "Visitor must not be null.");
        
        visitHistory.add(visitor);

        System.out.println("[HISTORY] " + visitor.getName()
                + " (ID=" + visitor.getVisitorID() + ")"
                + " recorded in the visit history of "
                + name + ".");

        System.out.println("[HISTORY] " + name 
                + " total visits: " + visitHistory.size());
    }

    //Checks whether a visitor appears in the visit history.
    public boolean hasServedVisitor(Visitor visitor) {

        Objects.requireNonNull(visitor, "Visitor must not be null.");

        boolean found = visitHistory.contains(visitor);

        System.out.println("[HISTORY] Searching for visitor "
                + visitor.getName()
                + " (ID=" + visitor.getVisitorID() + ")"
                + " in " + name + ": " + found);
        
        return found;
    }

    /**
     * Returns the total number of visits recorded.
     * Repeat visits are counted separately.
     */
    public int getServedCount() {

        int count = visitHistory.size();

        System.out.println("[HISTORY] " + name + " total visits served: " + count);

        return count;
    }

    //Displays the supplied history entries in their current order.
    private void displayHistoryEntries(List<Visitor> history, String title) {

        System.out.println("\n[" + title + " - " + name + "]");
        System.out.println("Total visits: " + history.size());

        if (history.isEmpty()) {
            System.out.println("The visit history is empty.");
            return;
        }

        Iterator<Visitor> iterator = history.iterator();

        int position = 1;

        while (iterator.hasNext()) {

            Visitor visitor = iterator.next();

            System.out.println(position + ". " + visitor);

            position++;
        }
    }

    //Displays the visit history in its original recording order.
    public void displayVisitHistory(){

        displayHistoryEntries(visitHistory, "Visit History");
    }

    /**
     * Display the visit history ordered by visitor age.
     * The original visit history remains unchanged.
     */
    public void displayVisitHistoryByAge(){

        ArrayList<Visitor> sortedHistory = new ArrayList<>(visitHistory);

        Collections.sort(sortedHistory);

        displayHistoryEntries(sortedHistory, "Visit History Sorted by Age.");
    }

    //Displays the visit history ordered by visitor name and ticket type without nodifying the original history.
    public void displayVisitHistoryByName(){
        ArrayList<Visitor> sortedHistory = new ArrayList<>(visitHistory);

        sortedHistory.sort(new VisitorNameComparator());

        displayHistoryEntries(sortedHistory, "Visit History Sorted by Name and Ticket Type.");
    }

    //Returns an immutable snapshot of the visit history.
    public List<Visitor> getVisitHistorySnapshot(){

        return List.copyOf(visitHistory);
    }

    //Returns the number of sucessfully completed cycles.
    public int getCycleCount() {
        return cycleCount;
    }

    /**
     * Runs one operating cycle of this attraction.
     * The attraction must have an operator, be open and satisfy its specific operating rules.
     * Visitors are rermoved from the waiting line in FIFO order and recorded in the visit history.
     */
    public int runCycle(){

        System.out.println("\n[CYCLE] Attempting to run " + name + ".");

        //Check whether an operator is assigned.
        if (!hasOperator()) {

            System.out.println("[CYCLE] " + name + " cannot run: no operator assigned.");

            return 0;
        }

        //Check whether the attraction is open.
        if (!isOpen()) {

            System.out.println("[CYCLE] " + name + " cannot run: closed for inspection.");

            return 0;
        }

        //Apply the operationg rule of the specific attraction.
        if (!hasWaitingVisitors() && !canRunWithEmptyQueue()){

            System.out.println("[CYCLE] " + name + "cannot run: no visitors waiting.");
            
            return 0;
        }

        System.out.println("[CYCLE] Starting cycle " 
                + (cycleCount + 1) + " for " + name + ".");
        System.out.println("[CYCLE] Operator: " 
                + operator.getName());
        
        int servedThisCycle = 0;

        //Serve visitors up to the attraction's capacity.
        while (servedThisCycle < capacity && hasWaitingVisitors()){

            Visitor visitor = removeNextVisitor();

            recordVisitor(visitor);

            servedThisCycle++;
        }

        //Report an empty but valid cycle.
        if (servedThisCycle == 0) {

            System.out.println("[CYCLE] " + name + " ran without an audience.");
        }

        //Count only successfuly completed cycles.
        cycleCount++;

        System.out.println("[CYCLE] " + name + " completed cycle " + cycleCount + ".");
        System.out.println("[CYCLE] Visitors served this cycle: " + servedThisCycle);
        System.out.println("[CYCLE] Visitors still waiting: " + getWaitingCount());
        System.out.println("[CYCLE] Total visits served: " + visitHistory.size());
        System.out.println("[CYCLE] Total completed cycles: " + cycleCount);

        return servedThisCycle;
    }

    //Contructs an attraction with a restored cycle count.
    protected Attraction(String attractionID, String name, int capacity, int cycleCount){
        this(attractionID, name, capacity);

        if(cycleCount < 0) {
            throw new IllegalArgumentException("Cycle count must not be negative.");
        }
        this.cycleCount = cycleCount;
    }
}
