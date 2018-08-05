package controller;

import controller.jsoninput.LocationJSON;
import controller.jsoninput.LocationJSONImpl;
import controller.jsoninput.ResolutionsJSON;
import controller.jsoninput.ResolutionsJSONImpl;
import controller.jsoninput.TankShapeJSON;
import controller.jsoninput.TankShapeJSONImpl;
import view.View;

/**
 *
 * @author Oleg, Nicola Tamburini
 *
 */
public final class ControllerImpl implements Controller {

    private static final ControllerImpl C = null;

    private LocationJSON locationJSON;
    private ResolutionsJSON resolutionsJSON;
    private TankShapeJSON tankShapeJSON;

    private ControllerImpl() {
    }

    /**
     *
     * @return instance of controller.
     */
    public static ControllerImpl getInstanceOf() {
        return ControllerImpl.C == null ? new ControllerImpl() : ControllerImpl.C;
    }

    @Override
    public void setView(final View view) {
        // TODO Auto-generated method stub
    }

    @Override
    public void update(final GameStatus status) {
        switch (status) {

        case LOAD:
            locationJSON = new LocationJSONImpl();
            resolutionsJSON = new ResolutionsJSONImpl();
            tankShapeJSON = new TankShapeJSONImpl();
            break;

        case START_GAME:

            break;

        case START_DEMO:

            break;
        case SET_PROJECTILE_ELEVATION_ANGLE:

            break;

        case SET_COMBO_INVENTORY:

            break;

        case SET_POWER_AND_ANGLE_OF_SLIDER:

            break;

        case SET_SELECTED_PROJECTYLE:

            break;

        case SHOOT_PROJECTILE:

            break;

        case GAMEOVER:

            break;

        case STOP:

            break;

        case EXIT:

            break;

        default:
            break;
        }
    }

    @Override
    public LocationJSON getLocationsJSON() {
        return locationJSON;
    }

    @Override
    public ResolutionsJSON getResolutinsJSON() {
        return resolutionsJSON;
    }

    @Override
    public TankShapeJSON getTankShapeJSON() {
        return tankShapeJSON;
    }

}
