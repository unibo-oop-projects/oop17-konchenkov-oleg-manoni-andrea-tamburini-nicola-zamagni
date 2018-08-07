package controller;

import java.util.stream.Collectors;

import controller.jsoninput.LocationJSON;
import controller.jsoninput.LocationJSONImpl;
import controller.jsoninput.ResolutionsJSON;
import controller.jsoninput.ResolutionsJSONImpl;
import controller.jsoninput.TankShapeJSON;
import controller.jsoninput.TankShapeJSONImpl;
import controller.matchmanager.BasicGameManagerCreator;
import controller.matchmanager.GameManager;
import controller.matchmanager.GameManagerCreator;
import controller.matchmanager.GameModeType;
import model.Model;
import view.View;

/**
 *
 * @author Oleg, Nicola Tamburini
 *
 */
public final class ControllerImpl implements Controller {

    private static final int WIDTH = 1000;
    private static final int HEIGHT = 300;
    private static final double SLOT_AMPLITUDE_FACTOR = 3.0;

    private static final ControllerImpl C = null;
    private View view;
    private GameManagerCreator gameMode;
    private GameManager gameManager;
    private LocationJSON locationJSON;
    private ResolutionsJSON resolutionsJSON;
    private TankShapeJSON tankShapeJSON;
    private Model model;
    private double fluidSpeed;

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
        this.view = view;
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

            gameMode = new BasicGameManagerCreator();
            gameManager = gameMode.createGameMode(GameModeType.MATCH, this, view);
            gameManager.tankFall();

            break;

        case START_DEMO:

            gameMode = new BasicGameManagerCreator();
            gameManager = gameMode.createGameMode(GameModeType.DEMO, this, view);
            gameManager.tankFall();

            break;
        case SET_PROJECTILE_ELEVATION_ANGLE:
            gameManager.turretAngle();
            break;

        case SET_COMBO_INVENTORY:
            view.getSceneMainController().setComboInventory(model.getPlayers().get(gameManager.getTurn()).getInventory()
                    .stream().map(i -> i.getKey()).collect(Collectors.toList()));
            break;

        case SET_POWER_AND_ANGLE_OF_SLIDER:
            view.getSceneMainController().setSliders(
                    model.getPlayers().get(gameManager.getTurn()).getTank().getInitialSpeed(),
                    Math.toDegrees(model.getPlayers().get(gameManager.getTurn()).getTank().getElevationAngle()));

            break;

        case SET_SELECTED_PROJECTYLE:

            break;

        case SHOOT_PROJECTILE:
            gameManager.startNewTurn();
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
