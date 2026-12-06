import java.util.Objects;

//Represents a task operates one attraction idependently in a worker thread.
public class AttractionTask implements Runnable{

    private Attraction attraction;
    private ThemePark park;
    private int numberOfCycles;

    //Constructs a task for operating an attraction.
    public AttractionTask(Attraction attraction, ThemePark park, int numberOfCycles) {

        this.attraction = Objects.requireNonNull(attraction, "Attraction must not be null.");
        this.park = Objects.requireNonNull(park, "Park must not be null.");

        if (numberOfCycles <= 0) {
            throw new IllegalArgumentException("Number of cycles must be positive.");
        }

        this.numberOfCycles = numberOfCycles;
    }

    //Operates the attraction and updates the park's shared visitor counter after each cycle.
    @Override 
    public void run() {
        String threadName = Thread.currentThread().getName();
        System.out.println("[THREAD] " + threadName + " started " + attraction.getName() + ".");

        try {

            for (int i = 0; i < numberOfCycles; i++) {

                System.out.println("[THREAD] " + threadName + " attempting cycle " + (i + 1) + " for " + attraction.getName());

                //Simulate a short operating interval.
                Thread.sleep(50);

                //Reuse the operating logic from part 5.
                int served = attraction.runCycle();

                //Update the same shared counter.
                park.recordConcurrentVisits(served);
            }

            System.out.println("[THREAD] " + threadName + " finished " + attraction.getName() + ".");

            park.recordConcurrentTaskCompletion();

        } catch (InterruptedException e) {

            System.out.println("[THREAD ERROR] " 
                    + attraction.getName()
                    + ": " + e.getMessage());
        }
    }   
}
