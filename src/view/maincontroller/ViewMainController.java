package view.maincontroller;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import view.controller.MenuController;

/**
 * Controller for the View that controls all the scenes that have to be loaded.
 *
 * @author Author
 *
 */
public class ViewMainController extends Application {

    private Stage primaryStage;
    private AnchorPane rootAnchorPane;

    @Override
    public final void start(final Stage primaryStage) throws Exception {
        this.primaryStage = primaryStage;
        this.primaryStage.setTitle("Tank Fury");
        sceneMenu();
    }

    /**
     * Close the primaryStage.
     */
    public void closePrimaryStage() {
        primaryStage.close();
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
        } catch (final IOException e) {
            e.printStackTrace();
        }
    }

}
