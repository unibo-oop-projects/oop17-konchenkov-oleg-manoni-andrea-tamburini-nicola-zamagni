package controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

import controller.jsoninput.LocationJSON;
import controller.jsoninput.LocationJSONImpl;
import controller.jsoninput.ResolutionsJSON;
import controller.jsoninput.ResolutionsJSONImpl;
import controller.jsoninput.TankShapeJSON;
import controller.jsoninput.TankShapeJSONImpl;
import controller.matchmanager.GameManager;
import controller.matchmanager.GameManagerImpl;
import controller.matchmanager.TurnManager;
import controller.matchmanager.TurnManagerImpl;
import javafx.util.Pair;
import model.Model;
import model.ModelImpl;
import model.physics.particle.environment.Environment;
import model.physics.particle.environment.QuadraticDragEnvironment;
import model.player.Player;
import model.player.PlayerImpl;
import model.projectile.ProjectileType;
import model.tank.TankImpl;
import model.tank.shape.TankShapeImpl;
import model.terrain.Terrain;
import model.terrain.TerrainImpl;
import view.View;

/**
 *
 * @author Oleg, Nicola Tamburini
 *
 */
public final class ControllerImpl implements Controller {

    private static final int WIDTH = 1000;
    private static final int HEIGHT = 300;
    private static final int WAVE_LENGHT = 100;
    private static final double SLOT_AMPLITUDE_FACTOR = 3.0;

    private static final ControllerImpl C = null;
    private static final Vector2D G = new Vector2D(0, -9.8);
    private View view;
    private TurnManager turnManager;
    private GameManager gameManager;
    private LocationJSON locationJSON;
    private ResolutionsJSON resolutionsJSON;
    private TankShapeJSON tankShapeJSON;
    private Environment environment;
    private Terrain terrain;
    private List<Player> players;
    private List<Pair<ProjectileType, Integer>> inventory;
    private Model model;
    private List<Integer> slots;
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

            environment = new QuadraticDragEnvironment.Builder()
                    .setGravitationalAcceleration(view.getSceneMainController().getLocationGravity())
                    .setFluidDensity(view.getSceneMainController().getFluidDensity())
                    .setFluidVelocity(new Vector2D(getFluidSpeed(), 0)).build();
            terrain = new TerrainImpl(view.getSceneMainController().getSeed(), HEIGHT, WAVE_LENGHT);

            slots = IntStream.range(0, view.getSceneMainController().getPlayersList().size()).mapToObj(i -> i)
                    .collect(Collectors.toList());

            Collections.shuffle(slots);

            inventory = new ArrayList<>();

            inventory.add(new Pair<>(ProjectileType.EXPLOSIVE, Integer.MAX_VALUE));
            inventory.add(new Pair<>(ProjectileType.BOUNCY, 2));
            inventory.add(new Pair<>(ProjectileType.FRAG, 2));
            inventory.add(new Pair<>(ProjectileType.CLUSTER_EXPLOSIVE, 2));
            inventory.add(new Pair<>(ProjectileType.CLUSTER_CLUSTER_BOUNCY, 2));
            inventory.add(new Pair<>(ProjectileType.CLUSTER_CLUSTER_EXPLOSIVE, 2));
            inventory.add(new Pair<>(ProjectileType.CLUSTER_BOUNCY, 2));

            players = new ArrayList<>();

            players = IntStream.range(0, slots.size())
                    .mapToObj(i -> new PlayerImpl(view.getSceneMainController().getPlayersList().get(i).getKey(),
                            new TankImpl(view.getSceneMainController().getPlayersList().get(i).getValue(),
                                    new TankShapeImpl(), 2, tankSpawnPosition(slots.get(i), slots.size()), environment),
                            inventory, view.getSceneMainController().getPlayersList().get(i).getValue()))
                    .collect(Collectors.toList());

            players.forEach(p -> p.getTank().setElevationAngle(Math.PI / 2.0));

            model = new ModelImpl(environment, terrain, players);

            gameManager = new GameManagerImpl(model, view, this);

            turnManager = new TurnManagerImpl(view, model);

            turnManager.setGameManger(gameManager);

            gameManager.setTurnManager(turnManager);

            view.getRenderer().setTerrainWidth(WIDTH);

            gameManager.tankFall();

            break;

        case START_DEMO:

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
            if (turnManager.isTurnStarted()) {
                gameManager.stopLoop();
            }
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

    private Vector2D tankSpawnPosition(final int slotIndex, final int numOfSlots) {
        final double slotWidth = WIDTH / numOfSlots;
        final double x = (slotIndex + 0.5) * slotWidth + Math.random() * slotWidth / SLOT_AMPLITUDE_FACTOR
                - slotWidth / (SLOT_AMPLITUDE_FACTOR * 2.0);
        return new Vector2D(x, HEIGHT);
    }

    private double getFluidSpeed() {
        fluidSpeed = view.getSceneMainController().getMaxFluidSpeed() > 0
                ? new Random().nextInt(view.getSceneMainController().getMaxFluidSpeed() + 1)
                : 0;
        return new Random().nextInt(2) > 0 ? fluidSpeed : -fluidSpeed;
    }

}
