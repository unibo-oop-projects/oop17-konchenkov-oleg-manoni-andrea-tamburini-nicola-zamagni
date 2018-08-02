package view;

import controller.Controller;
import javafx.stage.Stage;
import view.renderer.Renderer;

/**
 *
 * @author Oleg, Nicola Tamburini
 *
 */
public interface View {
    /**
     *
     * @return game renderer
     */
    Renderer getRenderer();

    /**
     *
     * @param controller
     *            controller
     */
    void setController(Controller controller);

    /**
     *
     * @param primaryStage
     *            primary stage
     */
    void startSceneMainController(Stage primaryStage);

}
