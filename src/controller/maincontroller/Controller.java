package controller.maincontroller;

import view.maincontroller.View;

/**
 * 
 * @author Oleg, Nicola Tamburini
 *
 */
public interface Controller {
    /**
     * 
     * @param view
     *            view
     */
    void setView(View view);

    /**
     * 
     * @param status
     *            game status
     */
    void update(GameStatus status);

}
