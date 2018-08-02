package view.scene;

import javafx.fxml.FXML;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;

/**
 *
 * Controller for the Scene NewGame.fxml.
 *
 * @author Mano
 *
 */
public class NewGameController extends AbstractController {

    private SceneMainController mainController;

    @Override
    public final void setMainApp(final SceneMainController mainController) {
        this.mainController = mainController;
        setRadioButtons();

    }
    private void setRadioButtons() {
        final ToggleGroup groupWind = new ToggleGroup();
        ((RadioButton) getNodeNested(mainController, "radioWind1", "paneTot")).setToggleGroup(groupWind);
        ((RadioButton) getNodeNested(mainController, "radioWind2", "paneTot")).setToggleGroup(groupWind);
        ((RadioButton) getNodeNested(mainController, "radioWind1", "paneTot")).setSelected(true);
    }

    @FXML
    private void actionQuit() {
        mainController.sceneMenu();
    }
}
