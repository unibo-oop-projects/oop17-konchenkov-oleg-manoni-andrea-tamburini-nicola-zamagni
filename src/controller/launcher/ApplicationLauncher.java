package controller.launcher;

import controller.maincontroller.Controller;
import controller.maincontroller.ControllerImpl;
import controller.maincontroller.GameStatus;
import javafx.application.Application;
import javafx.stage.Stage;
import view.maincontroller.View;
import view.maincontroller.ViewImpl;

/**
 * Launch application.
 *
 * @author Oleg, Nicola Tamburini
 *
 */
public final class ApplicationLauncher extends Application {

    private static final double WIDTH = 1024;
    private static final double HEIGHT = 720;

    @Override
    public void start(final Stage primaryStage) throws Exception {
        primaryStage.setTitle("Tank Fury");
        primaryStage.setWidth(WIDTH);
        primaryStage.setHeight(HEIGHT);
        final View view = new ViewImpl();
        final Controller controller = ControllerImpl.getInstanceOf();
        controller.setView(view);
        controller.update(GameStatus.LOAD);
        view.setController(controller);
        view.startViewMainController(primaryStage);
    }

    /**
     * Main.
     *
     * @param args
     *            args
     */
    public static void main(final String... args) {
        launch(args);
    }

}
