package controller.gamemode;

import controller.Controller;
import controller.matchmanager.GameManager;
import view.View;

/**
 *
 * @author Oleg
 *
 */
public interface GameModeCreator {
    /**
     *
     * @param gameModeType
     *            game mode type
     * @param controller
     *            controller
     * @param view
     *            view
     * @return game manager
     */
    GameManager createGameMode(GameModeType gameModeType, Controller controller, View view);
}
