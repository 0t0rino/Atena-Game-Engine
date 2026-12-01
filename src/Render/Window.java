package Render;

import java.awt.Frame;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * Manages the application window.
 *
 * <p>Responsible for creating, displaying and closing
 * the main application window.</p>
 *
 * @since 1.0
 * @author 0t0rino
 */
public class Window {

    private Frame frame;

    /** Minimum allowed window width. */
    private static final int MIN_WINDOW_WIDTH = 128;

    /** Minimum allowed window height. */
    private static final int MIN_WINDOW_HEIGHT = 72;

    /** Maximum allowed window width. */
    private static final int MAX_WINDOW_WIDTH = 3840;

    /** Maximum allowed window height. */
    private static final int MAX_WINDOW_HEIGHT = 2160;

    /** Default application window title. */
    private static final String WINDOW_TITLE = "Atena Game Engine";

    /**
     * Creates and configures the application window.
     *
     * @param width desired window width in pixels
     * @param height desired window height in pixels
     * @param render rendering component to attach to the window
     *
     * @throws IllegalArgumentException if the dimensions are outside
     * the allowed range
     * @throws IllegalStateException if the window is already initialized
     */
    public void initWindow(int width, int height, Render render) {

        if (frame != null) {
            throw new IllegalStateException("Window is already initialized.");
        }

        if (width < MIN_WINDOW_WIDTH || width > MAX_WINDOW_WIDTH) {
            throw new IllegalArgumentException("Invalid window width.");
        }

        if (height < MIN_WINDOW_HEIGHT || height > MAX_WINDOW_HEIGHT) {
            throw new IllegalArgumentException("Invalid window height.");
        }

        frame = new Frame(WINDOW_TITLE);

        frame.add(render);
        frame.setSize(width, height);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);

        // Handle the window closing event.
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                close();
            }
        });
    }

    /**
     * Makes the application window visible.
     *
     * @throws IllegalStateException if the window has not been initialized
     */
    public void show() {
        if (frame == null) {
            throw new IllegalStateException("Window has not been initialized.");
        }

        frame.setVisible(true);
    }

    /**
     * Closes the application window and releases its resources.
     */
    public void close() {
        if (frame != null) {
            frame.dispose();
            frame = null;
        }
    }
}
