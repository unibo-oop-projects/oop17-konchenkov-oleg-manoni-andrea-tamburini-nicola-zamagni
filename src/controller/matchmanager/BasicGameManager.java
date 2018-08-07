package controller.matchmanager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

import controller.Controller;
import controller.GameStatus;
import javafx.animation.AnimationTimer;
import model.Model;
import model.player.Player;
import model.projectile.Projectile;
import model.projectile.ProjectileCreatorImpl;
import model.tank.Tank;
import view.View;

/**
 *
 * @author Oleg
 *
 */
public final class BasicGameManager implements GameManager {
    /**
     * time step.
     */
    private static final double TIME_STEP = 1.0 / 6.0;
    /**
     * cor tank vs terrain.
     */
    private static final double COR_TANK_VS_TERRAIN = 0.0;
    private int turn;
    private final Model model;
    private final View view;
    private final TurnManager turnManager;
    private final Controller controller;
    private final Map<Integer, List<Integer>> tanksAllowedAngles = new HashMap<>();

    /**
     *
     * @param model
     *            model
     * @param view
     *            view
     * @param controller
     *            controller
     */
    protected BasicGameManager(final Model model, final View view, final Controller controller) {
        super();
        turn = 0;
        this.model = model;
        this.view = view;
        this.controller = controller;
        turnManager = new TurnManagerImpl(view, model);
        turnManager.setGameManger(this);
    }

    @Override
    public void startNewTurn() {
        if (!turnManager.isTurnStarted()
                && model.getPlayers().stream().map(p -> p.getTank()).allMatch(tank -> tank.isStationary())) {
            turnManager();
            model.getPlayers().get(turn).getTank()
                    .setInitialSpeed(view.getSceneMainController().getGameController().getPowerValue());
            /* Creating a new projectile from user inputs parameters */
            if (!model.getPlayers().get(turn).getInventory()
                    .get(model.getPlayers().get(turn).getInventory()
                            .indexOf(model.getPlayers().get(turn).getInventory().stream()
                                    .filter(i -> i.getKey().equals(view.getSceneMainController().getInventoryValue()))
                                    .collect(Collectors.toList()).get(0)))
                    .getValue().equals(0)) {

                model.addProjectile(createNewProjectile());

                model.getPlayers().get(turn).removeProjectile(view.getSceneMainController().getInventoryValue());
                System.out.println("REMANING SHOTS WHIT THAT TYPE-->" + model.getPlayers().get(turn).getInventory()
                        .get(model.getPlayers().get(turn).getInventory()
                                .indexOf(model.getPlayers().get(turn).getInventory().stream().filter(
                                        i -> i.getKey().equals(view.getSceneMainController().getInventoryValue()))
                                        .collect(Collectors.toList()).get(0)))
                        .getValue());
                turnManager.start();
                turn++;
                checkTurn();
                controller.update(GameStatus.SET_COMBO_INVENTORY);
                controller.update(GameStatus.SET_POWER_AND_ANGLE_OF_SLIDER);

            } else {
                view.getSceneMainController().enableGameNodes();
            }
        } else {
            controller.update(GameStatus.SET_POWER_AND_ANGLE_OF_SLIDER);
        }
    }

    @Override
    public void tankFall() {
        final AnimationTimer t = new AnimationTimer() {

            @Override
            public void handle(final long now) {
                getAllTank().forEach(t -> t.update(TIME_STEP));
                getAllTank().stream()
                        .filter(t -> model.getTerrain().getPolycollider().isIntersected(t.getPreviousPosition(),
                                t.getPosition(), t.getVelocity()))
                        .forEach(t -> t.collide(model.getTerrain().getPolycollider(), TIME_STEP, COR_TANK_VS_TERRAIN));

                if (model.getPlayers().stream().map(p -> p.getTank()).allMatch(tank -> tank.isStationary())) {
                    getAllTank().forEach(t -> {
                        final Random random = new Random();
                        findTanksAllowedAngles();
                        t.setElevationAngle(Math.toRadians(
                                tanksAllowedAngles.get(turn).get(random.nextInt(tanksAllowedAngles.size()))));
                        turn++;
                        checkTurn();
                    });
                    controller.update(GameStatus.SET_COMBO_INVENTORY);
                    controller.update(GameStatus.SET_POWER_AND_ANGLE_OF_SLIDER);
                    view.getSceneMainController().enableGameNodes();
                    stop();
                }
                view.getRenderer().clearScreen();
                view.getRenderer().renderTerrain(model.getTerrain());
                view.getRenderer().renderTankList(getAllTank());

            }
        };
        t.start();
    }

    @Override
    public void randomizeAngleIfProhibited() {
        findTanksAllowedAngles();
        if (!tanksAllowedAngles.get(turn).stream()
                .anyMatch(i -> i == Math.toDegrees(model.getPlayers().get(turn).getTank().getElevationAngle()))) {
            final Random random = new Random();
            model.getPlayers().get(turn).getTank().setElevationAngle(
                    Math.toRadians(tanksAllowedAngles.get(turn).get(random.nextInt(tanksAllowedAngles.size()))));
            System.out.println("RANDOM" + model.getPlayers().get(turn).getTank().getElevationAngle());
        }
        turn++;
        checkTurn();
    }

    @Override
    public void turretAngle() {
        turnManager();
        findTanksAllowedAngles();
        if (tanksAllowedAngles.get(turn).stream().anyMatch(
                i -> Double.compare(i, view.getSceneMainController().getGameController().getAngleValue()) == 0)) {
            model.getPlayers().get(turn).getTank().setElevationAngle(
                    Math.toRadians(view.getSceneMainController().getGameController().getAngleValue()));
            view.getRenderer().clearScreen();
            view.getRenderer().renderTerrain(model.getTerrain());
            view.getRenderer()
                    .renderTankList(getAllTank().stream().filter(t -> !t.isDestroyed()).collect(Collectors.toList()));
        } else {
            controller.update(GameStatus.SET_POWER_AND_ANGLE_OF_SLIDER);
        }

    }

    @Override
    public int getTurn() {
        turnManager();
        return turn;
    }

    @Override
    public void isGameEnded() {
        if (getAlivePlayers().size() == 1) {
            // TODO winner scene
        } else if (model.getPlayers().stream().allMatch(p -> !p.isAlive())) {
            controller.update(GameStatus.GAMEOVER);
        }
    }

    @Override
    public void stopTurnManager() {
        turnManager.stop();
    }

    @Override
    public Model getModel() {
        return model;
    }

    @Override
    public TurnManager getTurnManager() {
        return turnManager;
    }

    /**
     * skips the dead players turn.
     */
    private void turnManager() {
        if (!model.getPlayers().get(turn).isAlive()
                && model.getPlayers().stream().filter(p -> p.isAlive()).collect(Collectors.toList()).size() != 0) {
            turn++;
            checkTurn();
            isGameEnded();
            turnManager();

        }
    }

    /**
     * checks if it's last player's turn and sets turn to the first player.
     */
    private void checkTurn() {
        if (model.getPlayers().size() == turn) {
            turn = 0;
        }
    }

    /**
     * Creates a new projectile.
     *
     * @return projectile
     */
    private Projectile createNewProjectile() {
        return new ProjectileCreatorImpl()
                .createProjectile(
                        model.getPlayers().get(turn).getInventory().get(model.getPlayers().get(turn).getInventory()
                                .indexOf(model.getPlayers().get(turn).getInventory().stream().filter(
                                        i -> i.getKey().equals(view.getSceneMainController().getInventoryValue()))
                                        .collect(Collectors.toList()).get(0)))
                                .getKey(),
                        model.getPlayers().get(turn).getTank().getTurretMuzzle(),
                        new Vector2D(Math.cos(model.getPlayers().get(turn).getTank().getElevationAngle()),
                                Math.sin(model.getPlayers().get(turn).getTank().getElevationAngle())).scalarMultiply(
                                        view.getSceneMainController().getGameController().getPowerValue()),
                        model.getEnviroment());
    }

    /**
     * finds the angles allowed in order to set tanks' muzzles.
     */
    private void findTanksAllowedAngles() {
        final double tankAngle = model.getPlayers().get(turn).getTank().getElevationAngle();
        final List<Integer> allowedAngles = new ArrayList<>();
        IntStream.rangeClosed(0, 180).forEach(i -> {
            model.getPlayers().get(turn).getTank().setElevationAngle(Math.toRadians(i));
            if (!model.getTerrain().getPolycollider().isIntersected(
                    model.getPlayers().get(turn).getTank().getTurretPoints().get(0),
                    model.getPlayers().get(turn).getTank().getTurretMuzzle(), new Vector2D(0, 0))) {
                allowedAngles.add(i);
            }
        });
        model.getPlayers().get(turn).getTank().setElevationAngle(tankAngle);
        tanksAllowedAngles.put(turn, allowedAngles);
        Collections.shuffle(tanksAllowedAngles.get(turn));
    }

    /**
     *
     * @return list of all players' tanks
     */
    private List<Tank> getAllTank() {
        return model.getPlayers().stream().map(p -> p.getTank()).collect(Collectors.toList());
    }

    /**
     *
     * @return list of alive players
     */
    private List<Player> getAlivePlayers() {
        return model.getPlayers().stream().filter(p -> p.isAlive()).collect(Collectors.toList());
    }

}
