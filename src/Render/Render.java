package Render;

import java.awt.Graphics;
import java.awt.image.BufferStrategy;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Toolkit;

/**
 * Handles the rendering surface and buffer management.
 *
 * <p>Uses AWT's Canvas and BufferStrategy to provide
 * double-buffered rendering and reduce visual flickering.</p>
 *
 * <p>Manages the rendering lifecycle by clearing the screen,
 * executing the frame rendering pipeline, and presenting
 * the completed frame.</p>
 *
 * @author 0t0rino
 * @since 1.0
 */
public class Render extends Canvas {

    private BufferStrategy bufferStrategy;

    /**
     * Initializes the rendering system.
     *
     * <p>Creates a double-buffered rendering strategy for the
     * Canvas.</p>
     *
     * <p>Must be called after the Canvas has been added to a
     * displayable Window.</p>
     *
     * @throws IllegalStateException if the Canvas is not displayable
     */
    public void initialize() {
        if (!isDisplayable()) {
            throw new IllegalStateException("Canvas must be displayable before initialization.");
        }

        createBufferStrategy(2);
        bufferStrategy = getBufferStrategy();
    }

    /**
     * Renders and presents the current frame.
     *
     * <p>Clears the rendering surface, executes the frame
     * rendering pipeline, and presents the completed frame
     * using the active BufferStrategy.</p>
     *
     * @throws IllegalStateException if the rendering system
     * has not been initialized
     */
    public void render() {
        if (bufferStrategy == null) {
            throw new IllegalStateException("Render has not been initialized.");
        }

        Graphics2D graphics = (Graphics2D) bufferStrategy.getDrawGraphics();

        try {
            clearScreen(graphics);

            renderFrame(graphics);

        } finally {
            graphics.dispose();
        }

        bufferStrategy.show();
        Toolkit.getDefaultToolkit().sync();
    }

    /**
     * Clears the rendering surface using the configured
     * background color.
     *
     * @param graphics graphics context used to clear the screen
     */
    private void clearScreen(Graphics graphics){

        graphics.setColor(Color.WHITE);
        graphics.fillRect(0, 0, getWidth(), getHeight());

    }

    /**
     * Executes the rendering pipeline for the current frame.
     *
     * <p>Defines the order in which rendering operations
     * are performed, such as drawing backgrounds, entities,
     * and user interface elements.</p>
     *
     * @param graphics graphics context used for rendering
     */
    private void renderFrame(Graphics graphics){

        graphics.setColor(Color.RED);
        graphics.fillRect(0, 0, 300, 300);

    }
}
