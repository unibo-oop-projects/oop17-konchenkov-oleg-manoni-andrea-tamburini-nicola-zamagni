package controller.matchmanager;

import model.Model;

/**
 *
 * @author Oleg
 *
 */
public interface GameManager {

    /**
     * Starts turn management that in each turn calls turn loop.
     */
    void startNewTurn();

    /**
     * tanks deploying at the beginning of a match.
     */
    void tankDeploy();

    /**
     * sets turret angle and render it.
     */
    void turretAngle();

    /**
     * checks if the current angle of tanks turret is prohibited and sets a random
     * one.
     */
    void randomizeAngleIfProhibited();

    /**
     *
     * @return current turn
     */
    int getTurn();

    /**
     * If there are no alive players the game end with no winner, if there is one
     * player alive he's the winner.
     */
    void isGameEnded();

    /**
     * Stop game.
     */
    void stopTurnManager();

    /**
     *
     * @return model
     */
    Model getModel();

    /**
     *
     * @return turn manager
     */
    TurnManager getTurnManager();

}
