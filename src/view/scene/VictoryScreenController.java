package view.scene;

import java.io.File;
import java.util.List;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import model.player.Player;

/**
 *
 * @author Andrea Manoni
 *
 */
public class VictoryScreenController extends AbstractController {

    private SceneMainController mainController;

    private ObservableList<Player> playersList = FXCollections.observableArrayList();

    private Button btnMenu;

    private ImageView menu;

    @FXML
    private Pane paneDialog;
    @FXML
    private Button btnYes;
    @FXML
    private Button btnNo;
    @FXML
    private ImageView yesButton;
    @FXML
    private ImageView noButton;
    @FXML
    private Rectangle rectExitScreen;

    @Override
    public final void setMainApp(final SceneMainController mainController) {
        this.mainController = mainController;
        btnMenu = (Button) getNodeNested(mainController, "btnMenu", "paneTot");
        menu = (ImageView) getNodeNested(mainController, "Menu", "paneTot");
        btnMenu.setLayoutY(mainController.getResolution().getY() - btnMenu.getPrefHeight() - 10);
        menu.setLayoutY(btnMenu.getLayoutY());
        btnMenu.setLayoutX(menu.getLayoutX());
        setListener();
        setImages();
    }

    private void setListener() {

        btnMenu.setOnAction(e -> mainController.sceneMenu());
        btnMenu.addEventFilter(MouseEvent.MOUSE_ENTERED, e -> {
            if (menu != null) {
                menu.setImage(new Image(File.separator + "victory_back_on.png"));
            }
        });
        btnMenu.addEventFilter(MouseEvent.MOUSE_EXITED, e -> {
            if (menu != null) {
                menu.setImage(new Image(File.separator + "victory_back_off.png"));
            }
        });
    }

    /**
     * Constructor with playerList as input.
     *
     * @param playersList
     *            playerList
     */
    public VictoryScreenController(final List<Player> playersList) {
        super();
        this.playersList = FXCollections.observableArrayList(playersList);
    }

    /**
     * Basic Constructor.
     */
    public VictoryScreenController() {
        super();
    }

    private void setImages() {
        menu.setImage(new Image(File.separator + "victory_back_off.png"));

        ((ImageView) getNodeNested(mainController, "posto1", "paneTot"))
                .setImage(new Image(File.separator + "victory_first.png"));
        ((ImageView) getNodeNested(mainController, "posto2", "paneTot"))
                .setImage(new Image(File.separator + "victory_second.png"));
        ((ImageView) getNodeNested(mainController, "posto3", "paneTot"))
                .setImage(new Image(File.separator + "victory_third.png"));
    }
}
