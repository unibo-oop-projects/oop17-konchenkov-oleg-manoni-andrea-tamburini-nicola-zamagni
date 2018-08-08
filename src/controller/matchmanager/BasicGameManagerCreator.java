package controller.matchmanager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

import controller.Controller;
import javafx.scene.paint.Color;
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
 * @author Oleg
 *
 */
public final class BasicGameManagerCreator implements GameManagerCreator {

    private static final int WIDTH = 1000;
    private static final int HEIGHT = 300;
    private static final int WAVE_LENGHT = 100;
    private static final double FLUID_SPEED = 0;
    private static final double SLOT_AMPLITUDE_FACTOR = 3.0;
    private static final Vector2D G = new Vector2D(0, -9.8);
    private static final long SEED = 124133421;
    private static final int DEMO_SLOTS = 5;
    private static final int NUM_OF_PROJECTILES = 3;

    private Environment environment;
    private Terrain terrain;
    private List<Player> players;
    private List<Pair<ProjectileType, Integer>> inventory;
    private Model model;
    private List<Integer> slots;
    private double fluidSpeed;

    @Override
    public GameManager createGameMode(final GameModeType gameModeType, final Controller controller, final View view) {

        if (gameModeType == GameModeType.DEMO) {

            environment = new QuadraticDragEnvironment.Builder().setGravitationalAcceleration(G)
                    .setFluidDensity(FLUID_SPEED).setFluidVelocity(new Vector2D(FLUID_SPEED, 0)).build();

            terrain = new TerrainImpl(SEED, HEIGHT, WAVE_LENGHT);

            players = new ArrayList<>();

            players.add(new PlayerImpl("DEMO", new TankImpl(Color.RED, new TankShapeImpl(), 2,
                    tankSpawnPosition(new Random().nextInt(DEMO_SLOTS), new Random().nextInt(DEMO_SLOTS)), environment),
                    createInventory(), Color.RED));

            players.get(0).getTank().setElevationAngle(Math.PI / 2.0);

            model = new ModelImpl(environment, terrain, players);

            view.getRenderer().setTerrainWidth(WIDTH);

            return new DemoGameManager(model, view, controller);

        } else if (gameModeType == GameModeType.MATCH) {

            environment = new QuadraticDragEnvironment.Builder()
                    .setGravitationalAcceleration(view.getSceneMainController().getLocationGravity())
                    .setFluidDensity(view.getSceneMainController().getFluidDensity())
                    .setFluidVelocity(new Vector2D(getFluidSpeed(view), 0)).build();

            terrain = new TerrainImpl(view.getSceneMainController().getSeed(), HEIGHT, WAVE_LENGHT);

            slots = IntStream.range(0, view.getSceneMainController().getPlayersList().size()).mapToObj(i -> i)
                    .collect(Collectors.toList());

            Collections.shuffle(slots);

            players = new ArrayList<>();

            players = IntStream.range(0, slots.size())
                    .mapToObj(i -> new PlayerImpl(view.getSceneMainController().getPlayersList().get(i).getKey(),
                            new TankImpl(view.getSceneMainController().getPlayersList().get(i).getValue(),
                                    new TankShapeImpl(), 2, tankSpawnPosition(slots.get(i), slots.size()), environment),
                            createInventory(), view.getSceneMainController().getPlayersList().get(i).getValue()))
                    .collect(Collectors.toList());

            players.forEach(p -> p.getTank().setElevationAngle(Math.PI / 2.0));

            model = new ModelImpl(environment, terrain, players);

            view.getRenderer().setTerrainWidth(WIDTH);

            return new ClassicGameManager(model, view, controller);
        } else {
            throw new IllegalArgumentException("Invalid Game type");
        }

    }

    private Vector2D tankSpawnPosition(final int slotIndex, final int numOfSlots) {
        final double slotWidth = WIDTH / numOfSlots;
        final double x = (slotIndex + 0.5) * slotWidth + Math.random() * slotWidth / SLOT_AMPLITUDE_FACTOR
                - slotWidth / (SLOT_AMPLITUDE_FACTOR * 2.0);
        return new Vector2D(x, HEIGHT);
    }

    private double getFluidSpeed(final View view) {
        fluidSpeed = view.getSceneMainController().getMaxFluidSpeed() > 0
                ? new Random().nextInt(view.getSceneMainController().getMaxFluidSpeed() + 1)
                : 0;
        return new Random().nextInt(2) > 0 ? fluidSpeed : -fluidSpeed;
    }

    private List<Pair<ProjectileType, Integer>> createInventory() {

        inventory = new ArrayList<>();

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
