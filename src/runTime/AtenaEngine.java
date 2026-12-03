package runTime;

import core.GameLoop;
import core.Time;
import render.Render;
import render.Window;

/**
 * @since 1.0
 * @author 0t0rino
 */
public class AtenaEngine {

    private Window window;
    private Render render;
    private Time time;

    private GameLoop gameLoop;

    public void run(){

        loadSystems();

    }

    private void loadSystems(){

        initializeWindow(1600, 900);
        initializeTime();
        initializeGameLoop();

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
        render.render();
    }
    /**
     * Initializes the application's time system.
     */
    private void initializeTime(){
        time = new Time();
        time.initialize();
    }
    private void initializeGameLoop(){
        gameLoop = new GameLoop(time, render);
        gameLoop.start();
    }
}
