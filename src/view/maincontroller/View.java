package view.maincontroller;

import controller.maincontroller.Controller;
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
    void startViewMainController(Stage primaryStage);

}
