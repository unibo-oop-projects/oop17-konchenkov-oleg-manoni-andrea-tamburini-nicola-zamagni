package controller.matchmanager;

import controller.Controller;
import model.Model;
import view.View;

/**
 *
 * @author Oleg
 *
 */
public interface GameManager {
    /**
     *
     * @return current turn
     */
    int getTurn();

    /**
     *
     * @param controller
     *            controller
     *
     */
    void setController(Controller controller);

    /**
     * Starts turn management that in each turn calls turn loop.
     */
    void startNewTurn();

    /**
     * Stop game.
     */
    void stopLoop();

    /**
     * If there are no alive players the game end with no winner,
     *  if there is one player alive he's the winner.
     */
    void isGameEnded();

    /**
     *
     * @param model
     *            model
     */
    void setModel(Model model);

    /**
     *
     * @param turnManager
     *            turn manager
     */
    void setTurnLoop(TurnManager turnManager);

    /**
     *
     * @param view
     *            view
     */
    void setView(View view);
    /**
     * tanks fall at the beginning of a match.
     */
    void tankFall();
}
