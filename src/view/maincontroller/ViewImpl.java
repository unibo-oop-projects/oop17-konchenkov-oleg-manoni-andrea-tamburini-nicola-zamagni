package view.maincontroller;

import controller.maincontroller.Controller;
import javafx.stage.Stage;
import view.renderer.Renderer;

/**
 *
 * @author Oleg
 *
 */
public final class ViewImpl implements View {

    private ViewMainController viewMainController;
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
    public void startViewMainController(final Stage primaryStage) {
        try {
            viewMainController = new ViewMainController();
            viewMainController.setController(controller);
            viewMainController.start(primaryStage);
        } catch (final Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

}
