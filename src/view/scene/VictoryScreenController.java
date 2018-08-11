package view.scene;

import java.io.File;
import java.util.List;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.TextAlignment;
import model.player.Player;

/**
 *
 * @author Andrea Manoni
 *
 */
public class VictoryScreenController extends AbstractController {

    private static final String PANETOT = "paneTot";
    private SceneMainController mainController;
    private final ObservableList<Player> playersList;
    private Button btnMenu;
    private ImageView menu;
    @FXML
    private TableView<Player> tblViewScore;
    @FXML
    private TableColumn<Player, String> nameColumn;
    @FXML
    private TableColumn<Player, Integer> killColumn;
    @FXML
    private TableColumn<Player, Integer> scoreColumn;
    @FXML
    private TableColumn<Player, Integer> rankingColumn;
    /* DIALOG */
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
    /* END DIALOG */

    @Override
    public final void setMainApp(final SceneMainController mainController) {
        this.mainController = mainController;
        btnMenu = (Button) getNodeNested(mainController, "btnMenu", PANETOT);
        menu = (ImageView) getNodeNested(mainController, "Menu", PANETOT);
        btnMenu.setLayoutY(mainController.getResolution().getY() - btnMenu.getPrefHeight() - 10);
        menu.setLayoutY(btnMenu.getLayoutY());
        btnMenu.setLayoutX(menu.getLayoutX());
        setListener();
        setImages();
        setDialog();
        initialize();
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
        mainController.getPrimaryStage().addEventFilter(KeyEvent.KEY_PRESSED, e -> {
            if (e.getCode().equals(KeyCode.ESCAPE)) {
                if (paneDialog.isVisible()) {
                    closeDialog();
                    e.consume();
                } else {
                    openDialog();
                    e.consume();
                }
            }
        });
        mainController.getPrimaryStage().setOnCloseRequest(e -> {
            openDialog();
            e.consume();
        });
    }

    /**
     * Constructor with playerList as input.
     *
     * @param playersList
     *            playerList
     */
    public VictoryScreenController(final List<Player> playersList) {
        this.playersList = FXCollections.observableArrayList(playersList);
    }

    private void setImages() {
        menu.setImage(new Image(File.separator + "victory_back_off.png"));

        ((ImageView) getNodeNested(mainController, "posto1", PANETOT))
                .setImage(new Image(File.separator + "victory_first.png"));
        ((ImageView) getNodeNested(mainController, "posto2", PANETOT))
                .setImage(new Image(File.separator + "victory_second.png"));
        ((ImageView) getNodeNested(mainController, "posto3", PANETOT))
                .setImage(new Image(File.separator + "victory_third.png"));
    }

    /* DIALOG */
    /**
     * Describes the action of pressing the button "Yes".
     */
    @FXML
    public void actionYesDialog() {
        mainController.closePrimaryStage();
    }

    /**
     * Describes the action of pressing the button "No".
     */
    @FXML
    public void actionNoDialog() {
        paneDialog.setVisible(false);
        rectExitScreen.setVisible(false);
    }

    private void setImagesDialog() {
        yesButton.setImage(new Image(File.separator + "dialog_yes_off.png"));
        noButton.setImage(new Image(File.separator + "dialog_no_off.png"));
    }

    private void setListenerDialog() {
        btnYes.setOnAction(event -> actionYesDialog());
        btnNo.setOnAction(event -> actionNoDialog());
        btnYes.addEventFilter(MouseEvent.MOUSE_ENTERED,
                event -> yesButton.setImage(new Image(File.separator + "dialog_yes_on.png")));
        btnYes.addEventFilter(MouseEvent.MOUSE_EXITED,
                event -> yesButton.setImage(new Image(File.separator + "dialog_yes_off.png")));
        btnNo.addEventFilter(MouseEvent.MOUSE_ENTERED,
                event -> noButton.setImage(new Image(File.separator + "dialog_no_on.png")));
        btnNo.addEventFilter(MouseEvent.MOUSE_EXITED,
                event -> noButton.setImage(new Image(File.separator + "dialog_no_off.png")));
    }

    private void initialize() {

        setRankingOfPlayers();
        tblViewScore.setItems(playersList);
        nameColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getName()));
        killColumn.setCellValueFactory(
                cellData -> new SimpleIntegerProperty(cellData.getValue().getScoreManager().getKill()).asObject());
        scoreColumn.setCellValueFactory(
                cellData -> new SimpleIntegerProperty(cellData.getValue().getScoreManager().getScore()).asObject());
        rankingColumn.setCellValueFactory(
                cellData -> new SimpleIntegerProperty(cellData.getValue().getScoreManager().getRanking()).asObject());

        for (int j = 0; j < 3; j++) {
            if (playersList.size() > j) {
                ((Label) getNodeNested(mainController, "label" + j, PANETOT)).setText(playersList.get(j).getName());
                ((Label) getNodeNested(mainController, "label" + j, PANETOT)).setTextAlignment(TextAlignment.CENTER);
            } else {
                ((Label) getNodeNested(mainController, "label" + j, PANETOT)).setText("");
                ((Rectangle) getNodeNested(mainController, "rec" + j, PANETOT)).setVisible(false);
            }

        }

    }

    private void setRankingOfPlayers() {
        playersList.sort((p1, p2) -> {
            if (p1.getScoreManager().getScore() < p2.getScoreManager().getScore()) {
                return p2.getScoreManager().getScore();
            }
            return p1.getScoreManager().getScore();
        });
        for (int i = 0; i < playersList.size(); i++) {
            playersList.get(i).getScoreManager().setRanking(i + 1);
        }
    }

    private void setDialog() {
        setImagesDialog();
        setListenerDialog();
    }

    private void openDialog() {
        paneDialog.setVisible(true);
        rectExitScreen.setVisible(true);
    }

    private void closeDialog() {
        paneDialog.setVisible(false);
        rectExitScreen.setVisible(false);
    }
}
