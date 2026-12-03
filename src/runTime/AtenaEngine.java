package runTime;

import Render.Render;
import Render.Window;

/**
 * @since 1.0
 * @author 0t0rino
 */
public class AtenaEngine {

    Window window;
    Render render;

    public void run(){

        loadSystems();

    }

    private void loadSystems(){

        initializeWindow(1600, 900);

    }

    /**
     * Initializes and configures the window and rendering systems.
     *
     * <p>Creates the rendering component, initializes the application
     * window and prepares the rendering system for execution.</p>
     *
     * @param width desired window width in pixels
     * @param height desired window height in pixels
     */
    private void initializeWindow(int width, int height){

        render = new Render();
        window = new Window();

        window.initWindow(width, height, render);
        window.show();

        render.initialize();

    }

}
