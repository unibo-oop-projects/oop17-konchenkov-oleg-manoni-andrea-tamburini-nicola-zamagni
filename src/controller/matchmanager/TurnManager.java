package controller.matchmanager;

/**
 *
 * @author Oleg
 *
 */
public interface TurnManager {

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

    /**
     *
     * @param gameManager
     *            game manager
     */
    void setGameManger(GameManager gameManager);
}
