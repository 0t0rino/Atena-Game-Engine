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
 * @author 0t0rino
 * @since 1.0
 */
public class Render extends Canvas {

    private BufferStrategy bufferStrategy;

    /**
     * Initializes the rendering system.
     *
     * <p>Must be called after the Canvas has been added
     * to a displayable Window.</p>
     */
    public void initialize() {
        if (!isDisplayable()) {
            throw new IllegalStateException(
                    "Canvas must be displayable before initialization."
            );
        }

        createBufferStrategy(2);
        bufferStrategy = getBufferStrategy();
    }

    /**
     * Renders the current frame.
     *
     * <p>Clears the screen and executes the rendering
     * pipeline. Specialized renderers should be called
     * where indicated.</p>
     */
    public void render() {
        if (bufferStrategy == null) {
            throw new IllegalStateException("Render has not been initialized.");
        }

        Graphics2D graphics = (Graphics2D) bufferStrategy.getDrawGraphics();

        try {
            clearScreen(graphics);

            // Call specialized renderers here.

        } finally {
            graphics.dispose();
        }

        bufferStrategy.show();
        Toolkit.getDefaultToolkit().sync();
    }

    private void clearScreen(Graphics graphics){

        graphics.setColor(Color.BLACK);
        graphics.fillRect(0, 0, getWidth(), getHeight());

    }
}
