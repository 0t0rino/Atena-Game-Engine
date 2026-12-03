package core;

import render.Render;

/**
 * Controls the main execution loop of the engine.
 *
 * <p>Coordinates time updates and rendering while the application
 * is running.</p>
 *
 * @author 0t0rino
 * @since 1.0
 */
public class GameLoop {

    private volatile boolean running;
    private final Time time;
    private final Render render;

    /**
     * Creates a GameLoop with the required time and rendering systems.
     *
     * @param time the time system used to track elapsed time
     * @param render the rendering system used to draw frames
     */
    public GameLoop(Time time, Render render) {
        this.time = time;
        this.render = render;
    }

    /**
     * Starts the main execution loop.
     *
     * <p>Continuously updates the time system and renders frames
     * until the loop is stopped.</p>
     *
     * @throws IllegalStateException if the game loop is already running
     */
    public void start() {
        if (running) {
            throw new IllegalStateException("Game loop is already running.");
        }

        running = true;

        while (running) {
            update();
            render();
        }
    }

    /**
     * Requests the main execution loop to stop.
     */
    public void stop() {
        running = false;
    }

    /**
     * Updates the time system for the current iteration.
     */
    private void update() {
        time.update();
    }

    /**
     * Renders the current frame.
     */
    private void render() {
        render.render();
    }
}