package view.controller;

import javafx.scene.Node;
import javafx.scene.layout.Pane;
import view.maincontroller.ViewMainController;

/**
 *
 * @author Andrea Manoni
 *
 */
public abstract class AbstractController implements SceneController {

    /**
     * Gives the controller the possibility to communicate to the MainController.
     *
     * @param mainController
     *            mainController
     */
    @Override
    public abstract void setMainApp(ViewMainController mainController);

    /**
     *
     * @param mainView
     *            mainView
     * @param idNode
     *            idNode
     * @return Node
     */
    // Get a specific Node inside the primary Scene
    @Override
    public Node getNode(final ViewMainController mainView, final String idNode) {
        for (final Node elem : mainView.getPrimaryStage().getScene().getRoot().getChildrenUnmodifiable()) {
            if (elem.getId() != null && elem.getId().equals(idNode)) {
                return elem;
            }
        }
        return null;
    }

    /**
     *
     * @param mainView
     *            mainView
     * @param idNode
     *            idNode
     * @param nest
     *            nest
     * @return Node
     */
    // Get a specific Node inside a specific Pane inside the primary Scene
    @Override
    public Node getNodeNested(final ViewMainController mainView, final String idNode, final String nest) {
        for (final Node parent : mainView.getPrimaryStage().getScene().getRoot().getChildrenUnmodifiable()) {
            if (parent.getId() != null && parent.getId().equals(nest)) {
                for (final Node elem : ((Pane) parent).getChildren()) {
                    if (elem.getId() != null && elem.getId().equals(idNode)) {
                        return elem;
                    }
                }
            }
        }
        return null;
    }
}
