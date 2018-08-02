package view.controller;

import javafx.scene.Node;
import view.maincontroller.ViewMainController;

/**
 * Interface for a basic Controller for FXML scenes.
 *
 * @author Mano
 *
 */
public interface SceneController {
    /**
     * Gives the controller the possibility to communicate to the MainController.
     *
     * @param mainController
     *            mainController
     */
    void setMainApp(ViewMainController mainController);

    /**
     * Get a specific Node inside the primary Scene.
     *
     * @param mainView
     *            mainView
     * @param idNode
     *            idNode
     * @return Node
     *
     */

    Node getNode(ViewMainController mainView, String idNode);

    /**
     * Get a specific Node inside a specific Pane inside the primary Scene.
     *
     * @param mainView
     *            mainView
     * @param idNode
     *            idNode
     * @param nest
     *            nest
     * @return Node
     */
    Node getNodeNested(ViewMainController mainView, String idNode, String nest);
}
