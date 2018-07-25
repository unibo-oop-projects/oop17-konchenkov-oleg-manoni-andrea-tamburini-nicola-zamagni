package controller.maincontroller;

import view.maincontroller.View;

/**
 * 
 * @author Oleg, Nicola Tamburini
 *
 */
public final class ControllerImpl implements Controller {

    private static final ControllerImpl C = null;

    private ControllerImpl() {
    }

    /**
    *
    * @return e new istance of cotroller.
    */
   public static ControllerImpl getIstanceOf() {
       return ControllerImpl.C == null ? new ControllerImpl() : ControllerImpl.C;
   }

    @Override
    public void setView(final View view) {
        // TODO Auto-generated method stub
    }

    @Override
    public void update(final GameStatus status) {
        // TODO Auto-generated method stub
    }

}
