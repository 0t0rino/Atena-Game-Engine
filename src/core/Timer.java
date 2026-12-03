package core;

/**
 * Measures elapsed time and tracks timing information during application execution.
 *
 * <p>Uses {@link System#nanoTime()} to measure time intervals with high precision.
 * Provides the elapsed time between updates and the total time since initialization.</p>
 *
 * @author 0t0rino
 * @since 1.0
 */
public class Timer {

    private double deltaTime;
    private long lastTime;
    private double elapsedTime;
    /**
     * Returns the time elapsed since the previous update, in seconds.
     *
     * @return the time elapsed between the last two updates
     */
    public double getDeltaTime() {
        return deltaTime;
    }
    /**
     * Returns the total elapsed time since initialization, in seconds.
     *
     * @return the total elapsed time
     */
    public double getElapsedTime() {
        return elapsedTime;
    }
    /**
     * Returns the timestamp of the previous update.
     *
     * @return the timestamp in nanoseconds
     */
    public double getLastTime() {
        return lastTime;
    }
    /**
     * Initializes the timer by recording the current system timestamp.
     *
     * <p>Should be called before the first update.</p>
     */
    public void initialize() {
        lastTime = System.nanoTime();
    }
    /**
     * Updates the timer by calculating the time elapsed since the previous update.
     *
     * <p>Calculates the delta time in seconds, updates the last recorded timestamp,
     * and accumulates the elapsed time since initialization.</p>
     */
    public void update() {
        long currentTime = System.nanoTime();

        deltaTime = (currentTime - lastTime) / 1_000_000_000.0;
        lastTime = currentTime;
        elapsedTime += deltaTime;
    }
}
