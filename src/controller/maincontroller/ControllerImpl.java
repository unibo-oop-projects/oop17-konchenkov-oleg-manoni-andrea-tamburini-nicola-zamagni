package controller.maincontroller;

/**
 * 
 * @author Oleg, Nicola Tamburini
 *
 */
public final class ControllerImpl implements Controller {

    private static final ControllerImpl C = null;

    private ControllerImpl() {
    }

    public static ControllerImpl getIstanceOf() {
        return ControllerImpl.C == null ? new ControllerImpl() : ControllerImpl.C;
    }

    @Override
    public void update() {
        // TODO Auto-generated method stub

    }

    @Override
    public void setView() {
        // TODO Auto-generated method stub

    }

}
