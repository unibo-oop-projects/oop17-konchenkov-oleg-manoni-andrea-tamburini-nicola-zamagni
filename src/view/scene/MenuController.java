package view.scene;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.Slider;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

/**
 *
 * @author Andrea Manoni
 *
 */
public class MenuController extends AbstractController {

    private SceneMainController mainController;
    private final ObservableList<String> resList = FXCollections.observableArrayList();
    private final List<Node> visibleList = new ArrayList<>();

    private Image quiton;

    private Image quitoff;

    private Image optionon;

    private Image optionoff;

    private Image newgameon;

    private Image newgameoff;

    private Image saveoptionon;

    private Image saveoptionoff;

    private Image quitoptionon;

    private Image quitoptionoff;

    private Image demooff;

    private Image demoon;

    private ImageView newGameButton;

    private ImageView optionButton;

    private ImageView quitButton;

    private ImageView demoButton;

    private ImageView backgroundImage;

    private ImageView saveOptionButton;

    private ImageView quitOptionButton;

    private Button newGame;

    private Button options;

    private Button quit;

    private Button demo;

    private Button saveOption;

    private Button quitOption;
    @FXML
    private ComboBox<String> optionCombo;

    private Slider soundSlider;
    private Slider musicSlider;

    private Label lblChangeSound;
    private Label lblChangeMusic;

    /**
     *
     * @param mainController
     *            mainController
     */
    @Override
    public final void setMainApp(final SceneMainController mainController) {
        this.mainController = mainController;
        newGame = (Button) getNodeNested(mainController, "newGame", "paneTot");
        options = (Button) getNodeNested(mainController, "Options", "paneTot");
        quit = (Button) getNodeNested(mainController, "Quit", "paneTot");
        demo = (Button) getNodeNested(mainController, "Demo", "paneTot");
        newGameButton = (ImageView) getNodeNested(mainController, "newGameButton", "paneTot");
        optionButton = (ImageView) getNodeNested(mainController, "optionButton", "paneTot");
        quitButton = (ImageView) getNodeNested(mainController, "quitButton", "paneTot");
        demoButton = (ImageView) getNodeNested(mainController, "demoButton", "paneTot");
        backgroundImage = (ImageView) getNode(mainController, "backgroundImage");
        saveOptionButton = (ImageView) getNodeNested(mainController, "saveOptionButton", "paneTot");
        quitOptionButton = (ImageView) getNodeNested(mainController, "quitOptionButton", "paneTot");
        newGame = (Button) getNodeNested(mainController, "newGame", "paneTot");
        options = (Button) getNodeNested(mainController, "Options", "paneTot");
        quit = (Button) getNodeNested(mainController, "Quit", "paneTot");
        demo = (Button) getNodeNested(mainController, "Demo", "paneTot");
        saveOption = (Button) getNodeNested(mainController, "SaveOption", "paneTot");
        quitOption = (Button) getNodeNested(mainController, "QuitOption", "paneTot");
        lblChangeSound = (Label) getNodeNested(mainController, "lblChangeSound", "paneTot");
        lblChangeMusic = (Label) getNodeNested(mainController, "lblChangeMusic", "paneTot");
        musicSlider = (Slider) getNodeNested(mainController, "musicSlider", "paneTot");
        soundSlider = (Slider) getNodeNested(mainController, "soundSlider", "paneTot");

        setVisibleList();
        setImages();
        setListener();
    }

    private void setVisibleList() {

        visibleList.add(getNodeNested(mainController, "optionRect", "paneTot"));
        visibleList.add(getNodeNested(mainController, "resolutionRect", "paneTot"));
        visibleList.add(getNodeNested(mainController, "musicRect", "paneTot"));
        visibleList.add(getNodeNested(mainController, "soundRect", "paneTot"));

        visibleList.add(getNodeNested(mainController, "lblRes", "paneTot"));
        visibleList.add(getNodeNested(mainController, "lblMusic", "paneTot"));
        visibleList.add(getNodeNested(mainController, "lblSound", "paneTot"));
        visibleList.add(lblChangeSound);
        visibleList.add(lblChangeMusic);
        visibleList.add(optionCombo);
        visibleList.add(soundSlider);
        visibleList.add(musicSlider);
        visibleList.add(saveOption);
        visibleList.add(quitOption);
        visibleList.add(saveOptionButton);
        visibleList.add(quitOptionButton);
        visibleList.add(getNode(mainController, "screenBackGround"));
        visibleList.add(getNodeNested(mainController, "checkFull", "paneTot"));
        optionCombo.setStyle("-fx-text-fill: white;  -fx-background-color: black;");
        optionCombo.setCellFactory(param -> {
            final ListCell<String> cell = new ListCell<String>() {
                {
                    super.setPrefWidth(100);
                }

                @Override
                public void updateItem(final String item, final boolean empty) {
                    super.updateItem(item, empty);
                    if (item != null) {
                        setText(item);
                        setTextFill(Color.WHITE);
                        setBackground(new Background(new BackgroundFill(Color.BLACK, null, null)));
                    } else {
                        setText(null);
                    }
                }
            };
            return cell;
        });
        visibleList.forEach(elem -> elem.setVisible(false));
    }

    private void setImages() {

        newgameon = new Image("/menu_newgame_on.png");
        newgameoff = new Image("/menu_newgame_off.png");
        optionoff = new Image("/menu_options_off.png");
        optionon = new Image("/menu_options_on.png");
        quiton = new Image("/menu_quit_on.png");
        quitoff = new Image("/menu_quit_off.png");
        demoon = new Image("/menu_demo_on.png");
        demooff = new Image("/menu_demo_off.png");
        saveoptionon = new Image("/menu_options_apply_on.png");
        saveoptionoff = new Image("/menu_options_apply_off.png");
        quitoptionon = new Image("/menu_options_back_on.png");
        quitoptionoff = new Image("/menu_options_back_off.png");

        newGameButton.setImage(newgameoff);
        optionButton.setImage(optionoff);
        quitButton.setImage(quitoff);
        demoButton.setImage(demooff);
        backgroundImage.setImage(new Image(File.separator + "background.png"));
        saveOptionButton.setImage(saveoptionoff);
        quitOptionButton.setImage(quitoptionoff);
    }

    private void setListener() {

        newGame.addEventFilter(MouseEvent.MOUSE_ENTERED, e -> newGameButton.setImage(newgameon));
        newGame.addEventFilter(MouseEvent.MOUSE_EXITED, e -> newGameButton.setImage(newgameoff));
        options.addEventFilter(MouseEvent.MOUSE_ENTERED, e -> optionButton.setImage(optionon));
        options.addEventFilter(MouseEvent.MOUSE_EXITED, e -> optionButton.setImage(optionoff));
        quit.addEventFilter(MouseEvent.MOUSE_ENTERED, e -> quitButton.setImage(quiton));
        quit.addEventFilter(MouseEvent.MOUSE_EXITED, e -> quitButton.setImage(quitoff));
        demo.addEventFilter(MouseEvent.MOUSE_ENTERED, e -> demoButton.setImage(demoon));
        demo.addEventFilter(MouseEvent.MOUSE_EXITED, e -> demoButton.setImage(demooff));
        saveOption.addEventFilter(MouseEvent.MOUSE_ENTERED, e -> saveOptionButton.setImage(saveoptionon));
        saveOption.addEventFilter(MouseEvent.MOUSE_EXITED, e -> saveOptionButton.setImage(saveoptionoff));
        quitOption.addEventFilter(MouseEvent.MOUSE_ENTERED, e -> quitOptionButton.setImage(quitoptionon));
        quitOption.addEventFilter(MouseEvent.MOUSE_EXITED, e -> quitOptionButton.setImage(quitoptionoff));

        musicSlider.addEventFilter(MouseEvent.ANY, e -> {
            changedMusic();
        });
        musicSlider.addEventFilter(KeyEvent.ANY, e -> {
            changedMusic();
        });
        soundSlider.addEventFilter(MouseEvent.ANY, e -> {
            changedSound();
        });
        soundSlider.addEventFilter(KeyEvent.ANY, e -> {
            changedSound();
        });

    }

    @FXML
    private void changedMusic() {
        lblChangeMusic.setText(String.valueOf((int) Math.floor(musicSlider.getValue())));
    }

    @FXML
    private void changedSound() {
        lblChangeSound.setText(String.valueOf(((int) Math.floor(soundSlider.getValue()))));
    }

    @FXML
    private void sceneNewGame() {
        mainController.sceneNewGame();
    }

    @FXML
    private void actionDemo() {
        mainController.sceneDemo();
    }

    @FXML
    private void actionOption() {
        mainController.getResolutionList().stream().forEach(r -> resList.add(r.getName()));
        visibleList.forEach(elem -> elem.setVisible(true));
        newGame.setDisable(true);
        options.setDisable(true);
        quit.setDisable(true);
        demo.setDisable(true);
        optionCombo.setItems(resList);
        optionCombo.getSelectionModel().select(mainController.getResolution().getName());
        ((Rectangle) getNode(mainController, "screenBackGround")).setVisible(true);
        ((CheckBox) getNodeNested(mainController, "checkFull", "paneTot")).setSelected(mainController.isFullScreen());
        musicSlider.setValue(mainController.getSoundManager().getMusicVolume() * 100);
        soundSlider.setValue(mainController.getSoundManager().getSoundVolume() * 100);
        lblChangeSound.setText(String.valueOf((int) Math.floor(mainController.getSoundManager().getSoundVolume() * 100)));
        lblChangeMusic.setText(String.valueOf((int) Math.floor(mainController.getSoundManager().getMusicVolume() * 100)));
    }

    @FXML
    private void actionOptionSave() {
        visibleList.forEach(elem -> elem.setVisible(false));
        newGame.setDisable(false);
        options.setDisable(false);
        quit.setDisable(false);
        demo.setDisable(false);
        mainController.changeOptions(optionCombo.getSelectionModel().getSelectedItem(),
                ((CheckBox) getNodeNested(mainController, "checkFull", "paneTot")).isSelected() ? true : false, Math.floor(musicSlider.getValue()), Math.floor(soundSlider.getValue()));
    }

    @FXML
    private void actionOptionQuit() {
        visibleList.forEach(elem -> elem.setVisible(false));
        newGame.setDisable(false);
        options.setDisable(false);
        quit.setDisable(false);
        demo.setDisable(false);
        ((Rectangle) getNode(mainController, "screenBackGround")).setVisible(false);
    }

    @FXML
    private void actionQuit() {
        mainController.closePrimaryStage();
    }
}
