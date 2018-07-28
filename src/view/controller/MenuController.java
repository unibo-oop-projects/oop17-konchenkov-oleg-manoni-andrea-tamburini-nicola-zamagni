package view.controller;

import javafx.fxml.FXML;
import view.maincontroller.ViewMainController;

/**
 *
 * @author Mano
 *
 */
public class MenuController {

    private ViewMainController mainController;

    /**
     *
     * @param mainController
     *            mainController
     */
    public final void setMainApp(final ViewMainController mainController) {
        this.mainController = mainController;
    }

    @FXML
    private void actionQuit() {
        mainController.closePrimaryStage();
    }
}
