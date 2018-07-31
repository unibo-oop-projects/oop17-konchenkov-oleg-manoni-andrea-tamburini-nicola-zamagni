package controller.maincontroller;

/**
 *
 * @author Oleg
 *
 */
public enum GameStatus {
    /**
     * Load json.
     */
    LOAD,
    /**
     * Get user inputs and start new match.
     */
    START_GAME,
    /**
     * Starts a demo of the game.
     */
    START_DEMO,
    /**
     * shoot a projectile.
     */
    SHOOT_PROJECTILE,
    /**
     * end of the match.
     */
    GAMEOVER,
    /**
     * stops the game loop.
     */
    STOP,
    /**
     * close the game.
     */
    EXIT;

}
