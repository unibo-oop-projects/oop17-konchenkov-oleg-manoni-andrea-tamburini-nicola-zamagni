package controller.matchmanager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

import controller.Controller;
import javafx.geometry.Rectangle2D;
import javafx.scene.paint.Color;
import javafx.util.Pair;
import model.Model;
import model.ModelImpl;
import model.battlefield.Fluid;
import model.battlefield.Location;
import model.physics.particle.environment.Environment;
import model.physics.particle.environment.GravityOnlyEnvironment;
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
 * @author Oleg
 *
 */
public final class BasicGameManagerCreator implements GameManagerCreator {

    private static final double SLOT_AMPLITUDE_FACTOR = 3.0;
    private static final long SEED = (long) (1241334210 * Math.random());
    private static final int DEMO_SLOTS = 10;
    private static final int NUM_OF_PROJECTILES = 3;
    private static final double WAVE_LENGHT = 100;
    private static final int SAMPLING = 5;
    private static final int TANK_SCALE_FACTOR = 3;

    private Environment environment;
    private Terrain terrain;
    private List<Player> players;

    private Model model;
    private List<Integer> slots;

    @Override
    public GameManager createGameMode(final GameModeType gameModeType, final Controller controller, final View view) {

        if (gameModeType == GameModeType.DEMO) {

            final Location location = (Location) controller.getLocationsJSON().getLocationList().get(0);
            final Fluid fluid = (Fluid) location.getChild().get(0);

            if (Double.compare(fluid.getDensity(), 0.0) == 0) {
                environment = new GravityOnlyEnvironment.Builder().setGravitationalAcceleration(location.getGravity())
                        .build();
            } else {
                environment = new QuadraticDragEnvironment.Builder().setGravitationalAcceleration(location.getGravity())
                        .setFluidDensity(fluid.getDensity())
                        .setFluidVelocity(new Vector2D(getFluidSpeed((int) fluid.getMaxFluidSpeed()), 0)).build();
            }

            terrain = new TerrainImpl.Builder().setHeight(view.getSceneMainController().getBounds().getHeight())
                    .setWidth(view.getSceneMainController().getBounds().getWidth())
                    .setWaveLenght(location.getWavelength()).setGravitationalAcceleration(location.getGravity())
                    .setSeed(SEED).setSampling(SAMPLING).build();

            players = new ArrayList<>();

            players.add(
                    new PlayerImpl("DEMO",
                            new TankImpl(Color.RED, new TankShapeImpl(), TANK_SCALE_FACTOR,
                                    tankSpawnPosition(new Random().nextInt(DEMO_SLOTS), DEMO_SLOTS,
                                            view.getSceneMainController().getBounds()),
                                    environment),
                            createInventory()));

            players.get(0).getTank().setElevationAngle(Math.PI / 2.0);

            model = new ModelImpl(environment, terrain, players);

            view.getRenderer().setTerrainWidth(view.getSceneMainController().getBounds().getWidth());

            return new DemoGameManager(model, view, controller);

        } else if (gameModeType == GameModeType.MATCH) {
            if (Double.compare(view.getSceneMainController().getFluidDensity(), 0.0) == 0) {
                environment = new GravityOnlyEnvironment.Builder()
                        .setGravitationalAcceleration(view.getSceneMainController().getLocationGravity()).build();
            } else {
                environment = new QuadraticDragEnvironment.Builder()
                        .setGravitationalAcceleration(view.getSceneMainController().getLocationGravity())
                        .setFluidDensity(view.getSceneMainController().getFluidDensity())
                        .setFluidVelocity(
                                new Vector2D(getFluidSpeed(view.getSceneMainController().getMaxFluidSpeed()), 0))
                        .build();
            }

            terrain = new TerrainImpl.Builder().setHeight(view.getSceneMainController().getBounds().getHeight())
                    .setWidth(view.getSceneMainController().getBounds().getWidth()).setWaveLenght(WAVE_LENGHT)
                    .setGravitationalAcceleration(view.getSceneMainController().getLocationGravity())
                    .setSeed(view.getSceneMainController().getSeed()).setSampling(SAMPLING).build();

            slots = IntStream.range(0, view.getSceneMainController().getPlayersList().size()).mapToObj(i -> i)
                    .collect(Collectors.toList());

            Collections.shuffle(slots);

            players = new ArrayList<>();

            players = IntStream.range(0, slots.size())
                    .mapToObj(i -> new PlayerImpl(view.getSceneMainController().getPlayersList().get(i).getKey(),
                            new TankImpl(view.getSceneMainController().getPlayersList().get(i).getValue(),
                                    new TankShapeImpl(), TANK_SCALE_FACTOR,
                                    tankSpawnPosition(slots.get(i), slots.size(),
                                            view.getSceneMainController().getBounds()),
                                    environment),
                            createInventory()))
                    .collect(Collectors.toList());

            players.forEach(p -> p.getTank().setElevationAngle(Math.PI / 2.0));

            model = new ModelImpl(environment, terrain, players);

            view.getRenderer().setTerrainWidth(view.getSceneMainController().getBounds().getWidth());

            return new ClassicGameManager(model, view, controller);
        } else {
            throw new IllegalArgumentException("Invalid Game type");
        }

    }

    private Vector2D tankSpawnPosition(final int slotIndex, final int numOfSlots, final Rectangle2D rectangle) {
        final double slotWidth = rectangle.getWidth() / numOfSlots;
        final double x = (slotIndex + 0.5) * slotWidth + Math.random() * slotWidth / SLOT_AMPLITUDE_FACTOR
                - slotWidth / (SLOT_AMPLITUDE_FACTOR * 2.0);
        return new Vector2D(x, rectangle.getHeight());
    }

    private double getFluidSpeed(final int maxFluidSpeed) {
        final double fluidSpeed = maxFluidSpeed > 0 ? new Random().nextInt(maxFluidSpeed + 1) : 0;
        return new Random().nextInt(2) > 0 ? fluidSpeed : -fluidSpeed;
    }

    private List<Pair<ProjectileType, Integer>> createInventory() {

        final List<Pair<ProjectileType, Integer>> inventory = new ArrayList<>();

        inventory.add(new Pair<>(ProjectileType.EXPLOSIVE, NUM_OF_PROJECTILES));
        inventory.add(new Pair<>(ProjectileType.BOUNCY, NUM_OF_PROJECTILES));
        inventory.add(new Pair<>(ProjectileType.FRAG, NUM_OF_PROJECTILES));
        inventory.add(new Pair<>(ProjectileType.CLUSTER_EXPLOSIVE, NUM_OF_PROJECTILES));
        inventory.add(new Pair<>(ProjectileType.CLUSTER_CLUSTER_BOUNCY, NUM_OF_PROJECTILES));
        inventory.add(new Pair<>(ProjectileType.CLUSTER_CLUSTER_EXPLOSIVE, NUM_OF_PROJECTILES));
        inventory.add(new Pair<>(ProjectileType.CLUSTER_BOUNCY, NUM_OF_PROJECTILES));

        return inventory;
    }
}
