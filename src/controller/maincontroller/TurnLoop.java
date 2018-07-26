package controller.maincontroller;

import model.battelfield.ModelBattelfield;
import view.maincontroller.View;

/**
 *
 * @author Oleg
 *
 */
public interface TurnLoop {
    /**
     *
     * @param battlefield
     *            world
     */
    void setBattlefield(ModelBattelfield battlefield);

    /**
     * Set view.
     *
     * @param view
     *            view
     */
    void setView(View view);

    /**
     *
     * @param gameLoop
     *            game loop
     */
    void setGameLoop(GameLoop gameLoop);

    /**
     * starts the turn loop.
     */
    void start();

    /**
     *
     * @return true if the turn is started, false otherwise.
     */
    boolean isTurnStarted();
    /**
     * stops the turn loop.
     */
    void stop();
}
