package controller.maincontroller;

import model.battelfield.ModelBattelfield;
import view.maincontroller.View;

/**
 *
 * @author Oleg
 *
 */
public interface GameLoop {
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
     * Starts turn management that in each turn calls turn lopp.
     */
    void startNewTurn();

    /**
     * Stop game.
     */
    void stopLoop();

    /**
     * If the are no alive players game end whit no winner, if the is one player
     * alive he's the winner.
     */
    void isGameEnded();

    /**
     *
     * @param battlefild
     *            model world
     */
    void setModelBattlefild(ModelBattelfield battlefild);

    /**
     *
     * @param turnLoop
     *            turn loop
     */
    void setTurnLoop(TurnLoop turnLoop);

    /**
     *
     * @param view
     *            view
     */
    void setView(View view);
    /**
     * tanks fall at the beginning of a match
     */
    void tankFall();
}
