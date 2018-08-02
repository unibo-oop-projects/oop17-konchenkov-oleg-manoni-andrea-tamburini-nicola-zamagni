package view;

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
     * @param primaryStage
     *            primary stage
     */
    void startSceneMainController(Stage primaryStage);

}
