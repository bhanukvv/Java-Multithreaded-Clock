
/**
 * Main class for the Simple Clock Application.
 * Creates and starts the clock threads.
 */
public class ClockApplication {

    public static void main(String[] args) {

        // Create the clock object shared by both threads.
        Clock clock = new Clock();

        // Create the background updating thread.
        Thread updateThread = new Thread(
                clock::updateTime,
                "Background Updating Thread"
        );

        // Create the clock display thread.
        Thread displayThread = new Thread(
                clock::displayTime,
                "Clock Display Thread"
        );

        // Set thread priorities.
        updateThread.setPriority(Thread.MIN_PRIORITY);
        displayThread.setPriority(Thread.MAX_PRIORITY);

        // Display thread information.
        System.out.println("===== Java Multithreaded Clock =====");
        System.out.println();

        System.out.println(
                updateThread.getName()
                        + " Priority: "
                        + updateThread.getPriority()
        );

        System.out.println(
                displayThread.getName()
                        + " Priority: "
                        + displayThread.getPriority()
        );

        System.out.println();

        // Start both threads.
        updateThread.start();
        displayThread.start();
    }
}
