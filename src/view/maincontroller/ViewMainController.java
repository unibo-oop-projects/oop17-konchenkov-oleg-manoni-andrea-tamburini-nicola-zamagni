package view.maincontroller;

import java.io.IOException;

import controller.jsoninput.LocationJSON;
import controller.jsoninput.LocationJSONImpl;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.util.Pair;
import model.location.LocationImpl;
import view.controller.MenuController;
import view.controller.SceneController;

/**
 * Controller for the View that controls all the scenes that have to be loaded.
 *
 * @author Andrea Manoni
 *
 */
public class ViewMainController extends Application {

    private Stage primaryStage;
    private AnchorPane rootAnchorPane;
    private boolean fullScreen;
    private final Screen screen = Screen.getPrimary();
    private final Rectangle2D bounds = screen.getVisualBounds();
    private Image background;

    @Override
    public final void start(final Stage primaryStage) throws Exception {
        this.primaryStage = primaryStage;
        this.primaryStage.setTitle("Tank Fury");
        final LocationJSON lj = new LocationJSONImpl();
        System.out.println(lj.getLocationList());
        System.out.println(((LocationImpl) lj.getLocationList().get(0)).getHeigth());
        System.out.println(((LocationImpl) lj.getLocationList().get(0)).getWidth());
        System.out.println(((LocationImpl) lj.getLocationList().get(0)).getWavelength());
        sceneMenu();
    }

    /**
     *
     * @return fullScreen
     *
     */
    public Boolean isFullScreen() {
        return fullScreen;
    }

    /**
     * Close the primaryStage.
     */
    public void closePrimaryStage() {
        primaryStage.close();
    }

    /**
     *
     * @return primaryStage
     */
    public Stage getPrimaryStage() {
        return primaryStage;
    }

    /**
     * Load the Menu.fxml Scene inside the Stage.
     */
    public void sceneMenu() {
        try {
            final FXMLLoader loader = new FXMLLoader();
            final MenuController menuController = new MenuController();
            loader.setController(menuController);
            loader.setLocation(ViewMainController.class.getResource("/Menu.fxml"));
            rootAnchorPane = loader.load();
            final Scene scene = new Scene(rootAnchorPane);
            primaryStage.setScene(scene);
            primaryStage.centerOnScreen();
            primaryStage.show();
            menuController.setMainApp(this);
            setLayout(menuController);
        } catch (final IOException e) {
            e.printStackTrace();
        }
    }

    /**
     *
     * Change the values of the options of the game.
     *
     * @param resolution
     *            resolution
     * @param fullScreen
     *            fullScreen
     */
    public void changeOptions(final String resolution, final boolean fullScreen) {
        this.fullScreen = fullScreen;
        sceneMenu();
    }

    private void setLayout(final SceneController controller) {
        final Pane paneTot = (Pane) controller.getNode(this, "paneTot");
        final ImageView backgroundImage = (ImageView) controller.getNode(this, "backgroundImage");
        final Rectangle screenBackGround = (Rectangle) controller.getNode(this, "screenBackGround");
        if (!fullScreen) {
            paneTot.setScaleX(getResolution().getKey() / getResolution().getKey());
            paneTot.setScaleY(getResolution().getValue() / getResolution().getValue());
            background = new Image("background.png", getResolution().getKey(), getResolution().getValue(), false,
                    false);
            backgroundImage.setFitWidth(getResolution().getKey());
            backgroundImage.setFitHeight(getResolution().getValue());
            primaryStage.setWidth(getResolution().getKey());
            primaryStage.setHeight(getResolution().getValue());
            paneTot.setLayoutX(0.0);
            paneTot.setLayoutY(0.0);
            paneTot.setTranslateX(getResolution().getKey() / 2 - paneTot.getPrefWidth() / 2);
            paneTot.setTranslateY(getResolution().getValue() / 2 - paneTot.getPrefHeight() / 2);
            screenBackGround.setWidth(getResolution().getKey());
            screenBackGround.setHeight(getResolution().getValue());
            primaryStage.centerOnScreen();
        } else {
            primaryStage.setFullScreen(true);
            background = new Image("background.png", bounds.getWidth(), bounds.getHeight(), false, false);
            backgroundImage.setFitWidth(bounds.getWidth());
            backgroundImage.setFitHeight(bounds.getHeight());
            primaryStage.setWidth(bounds.getWidth());
            primaryStage.setHeight(bounds.getHeight());
            paneTot.setLayoutX(0.0);
            paneTot.setLayoutY(0.0);
            paneTot.setScaleX(bounds.getWidth() / getResolution().getKey());
            paneTot.setScaleY(bounds.getHeight() / getResolution().getValue());
            paneTot.setTranslateX(bounds.getWidth() / 2 - paneTot.getPrefWidth() / 2);
            paneTot.setTranslateY(bounds.getHeight() / 2 - paneTot.getPrefHeight() / 2);
            screenBackGround.setWidth(bounds.getWidth());
            screenBackGround.setHeight(bounds.getHeight());
        }
        backgroundImage.setImage(background);
    }

    private Pair<Double, Double> getResolution() {
        return new Pair<>(1024.0, 700.0);
    }

}
