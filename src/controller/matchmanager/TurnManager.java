package controller.matchmanager;

import model.Model;
import view.View;

/**
 *
 * @author Oleg
 *
 */
public interface TurnManager {
    /**
     *
     * @param model
     *            model
     */
    void setModel(Model model);

    /**
     * Set view.
     *
     * @param view
     *            view
     */
    void setView(View view);

    /**
     *
     * @param gameManager
     *            game manager
     */
    void setGameManager(GameManager gameManager);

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
