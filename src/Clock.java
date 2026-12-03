
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * The Clock class stores and manages the current date and time.
 */
public class Clock {

    // Stores the latest date and time.
    private LocalDateTime currentTime;

    // Defines the required date and time format.
    private final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("HH:mm:ss dd-MM-yyyy");

    /**
     * Initializes the clock with the current system time.
     */
    public Clock() {
        currentTime = LocalDateTime.now();
    }

    /**
     * Continuously updates the stored time.
     */
    public void updateTime() {
        while (!Thread.currentThread().isInterrupted()) {
            synchronized (this) {
                currentTime = LocalDateTime.now();
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                // Restore the interrupted status and stop the thread.
                Thread.currentThread().interrupt();
            }
        }
    }

    /**
     * Reads and prints the current date and time.
     */
    public void displayTime() {
        while (!Thread.currentThread().isInterrupted()) {
            synchronized (this) {
                System.out.println(
                        "Current Date and Time: "
                                + currentTime.format(formatter)
                );
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
            }
        }
    }
}
