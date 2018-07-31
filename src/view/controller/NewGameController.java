package view.controller;

import javafx.fxml.FXML;
import view.maincontroller.ViewMainController;

/**
 *
 * Controller for the Scene NewGame.fxml.
 *
 * @author Mano
 *
 */
public class NewGameController extends AbstractController {

    private ViewMainController mainController;

    @Override
    public final void setMainApp(final ViewMainController mainController) {
        this.mainController = mainController;

    }

    @FXML
    private void actionQuit() {
        mainController.sceneMenu();
    }
}
