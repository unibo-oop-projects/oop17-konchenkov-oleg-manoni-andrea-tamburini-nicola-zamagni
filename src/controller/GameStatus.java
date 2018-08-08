package controller;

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
     * get chosen projectile.
     */
    SET_COMBO_INVENTORY,
    /**
     * sets power and angle of the sliders whit data from the previous shoot of the
     * current player.
     */
    SET_POWER_AND_ANGLE_OF_SLIDER,
    /**
     * Get current turret angle.
     */
    SET_PROJECTILE_ELEVATION_ANGLE,
    /**
     * sets the chosen projectile.
     */
    SET_SELECTED_PROJECTYLE,
    /**
     * end of the match.
     */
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
