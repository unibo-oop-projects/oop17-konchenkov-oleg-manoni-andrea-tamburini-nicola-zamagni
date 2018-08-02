package view.maincontroller;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import controller.maincontroller.Controller;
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
import model.location.EnvironmentComponent;
import model.resolution.Resolution;
import view.controller.MenuController;
import view.controller.NewGameController;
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
    private Controller controller;
    private Resolution resolution;
    private NewGameController controllerNewGame;

    private List<EnvironmentComponent> locationsList;
    private List<Resolution> resList;

    @Override
    public final void start(final Stage primaryStage) throws Exception {
        this.primaryStage = primaryStage;
        this.primaryStage.setResizable(false);
        this.primaryStage.setTitle("Tank Fury");
        locationsList = controller.getLocationsJSON().getLocationList();
        resList = IntStream.range(0, controller.getResolutinsJSON().getResolutionList().size())
                .mapToObj(i -> controller.getResolutinsJSON().getResolutionList().get(i))
                .filter(res -> res.getX() < bounds.getWidth() + 1 && res.getY() < bounds.getHeight() + 1)
                .collect(Collectors.toList());
        resolution = resList.get(0);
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
     *
     * @return locationList
     */
    public List<EnvironmentComponent> getLocationsList() {
        return Collections.unmodifiableList(locationsList);
    }

    /**
     *
     * @return resList
     */
    public List<Resolution> getResolutionList() {
        return Collections.unmodifiableList(resList);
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
        resList.stream().filter(r -> r.getName().equals(resolution)).forEach(r -> this.resolution = r);
        sceneMenu();
    }

    /**
     * Load the NewGame.fxml Scene inside the Stage.
     */
    public void sceneNewGame() {
        try {
            final FXMLLoader loader = new FXMLLoader();
            controllerNewGame = new NewGameController();
            loader.setController(controllerNewGame);
            loader.setLocation(ViewMainController.class.getResource("/NewGame.fxml"));
            rootAnchorPane = loader.load();
            final Scene scene = new Scene(rootAnchorPane);
            primaryStage.setScene(scene);
            setLayout(controllerNewGame);
            primaryStage.centerOnScreen();
            primaryStage.show();
            controllerNewGame.setMainApp(this);
        } catch (final IOException e) {
            e.printStackTrace();
        }
    }

    private void setLayout(final SceneController controller) {
        final Pane paneTot = (Pane) controller.getNode(this, "paneTot");
        final ImageView backgroundImage = (ImageView) controller.getNode(this, "backgroundImage");
        final Rectangle screenBackGround = (Rectangle) controller.getNode(this, "screenBackGround");
        if (!fullScreen) {
            paneTot.setScaleX(getResolution().getX() / getResolution().getX());
            paneTot.setScaleY(getResolution().getY() / getResolution().getY());
            background = new Image("background.png", getResolution().getX(), getResolution().getY(), false, false);
            backgroundImage.setFitWidth(getResolution().getX());
            backgroundImage.setFitHeight(getResolution().getY());
            primaryStage.setWidth(getResolution().getX());
            primaryStage.setHeight(getResolution().getY());
            paneTot.setLayoutX(0.0);
            paneTot.setLayoutY(0.0);
            paneTot.setTranslateX(getResolution().getX() / 2 - paneTot.getPrefWidth() / 2);
            paneTot.setTranslateY(getResolution().getY() / 2 - paneTot.getPrefHeight() / 2);
            screenBackGround.setWidth(getResolution().getX());
            screenBackGround.setHeight(getResolution().getY());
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
            paneTot.setScaleX(bounds.getWidth() / getResolution().getX());
            paneTot.setScaleY(bounds.getHeight() / getResolution().getY());
            paneTot.setTranslateX(bounds.getWidth() / 2 - paneTot.getPrefWidth() / 2);
            paneTot.setTranslateY(bounds.getHeight() / 2 - paneTot.getPrefHeight() / 2);
            screenBackGround.setWidth(bounds.getWidth());
            screenBackGround.setHeight(bounds.getHeight());
        }
        backgroundImage.setImage(background);
    }

    /**
     *
     * @return resolution.
     */
    public Resolution getResolution() {
        return resolution;
    }

    /**
     * Sets the controller.
     *
     * @param controller
     *            controller
     */
    public void setController(final Controller controller) {
        this.controller = controller;
    }

}
