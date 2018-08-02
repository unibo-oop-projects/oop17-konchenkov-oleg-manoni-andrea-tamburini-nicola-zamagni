package view;

import controller.Controller;
import javafx.stage.Stage;
import view.renderer.Renderer;
import view.scene.SceneMainController;

/**
 *
 * @author Oleg
 *
 */
public final class ViewImpl implements View {

    private SceneMainController viewMainController;
    private Controller controller;

    @Override
    public Renderer getRenderer() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void setController(final Controller controller) {
        this.controller = controller;

    }

    @Override
    public void startSceneMainController(final Stage primaryStage) {
        try {
            viewMainController = new SceneMainController();
            viewMainController.setController(controller);
            viewMainController.start(primaryStage);
        } catch (final Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

}
