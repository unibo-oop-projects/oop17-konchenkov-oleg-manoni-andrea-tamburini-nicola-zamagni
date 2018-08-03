package controller.matchmanager;

import java.util.List;
import java.util.stream.Collectors;

import controller.Controller;
import controller.GameStatus;
import javafx.animation.AnimationTimer;
import model.Model;
import model.player.Player;
import model.tank.Tank;
import view.View;

/**
 *
 * @author Oleg
 *
 */
public final class GameManagerImpl implements GameManager {
    /**
     * time step.
     */
    private static final double TIME_STEP = 1.0 / 6.0;
    /**
     * cor tank vs terrain.
     */
    private static final double COR_TANK_VS_TERRAIN = 0.0;
    private int turn;
    private Model model;
    private View view;
    private TurnManager turnManager;
    private Controller controller;

    @Override
    public void startNewTurn() {
        if (!turnManager.isTurnStarted()
                && model.getPlayers().stream().map(p -> p.getTank()).allMatch(tank -> tank.isStationary())) {
            turnManager();
            /* Creating a new projectile from user inputs parameters */
            // create new projectile
            turnManager.start();
            turn++;
            checkTurn();
        }
    }

    /**
     * stops the turn loop.
     */
    @Override
    public void stopLoop() {
        turnManager.stop();
    }

    /**
     * draw all players tanks.
     */
    @Override
    public void tankFall() {
        final AnimationTimer t = new AnimationTimer() {

            @Override
            public void handle(final long now) {
                getAllTank().forEach(t -> t.update(TIME_STEP));
                getAllTank().stream()
                        .filter(t -> model.getTerrain().getPolycollider().isIntersected(t.getPreviousPosition(),
                                t.getPosition(), t.getVelocity()))
                        .forEach(t -> t.collide(model.getTerrain().getPolycollider(), TIME_STEP,
                                COR_TANK_VS_TERRAIN));

                stop();

                view.getRenderer().clearScreen();
                view.getRenderer().renderTerrain(model.getTerrain());
                view.getRenderer().renderTankList(getAllTank());

            }
        };
        t.start();
    }

    @Override
    public void setTurnLoop(final TurnManager turnManager) {
        this.turnManager = turnManager;
    }

    @Override
    public int getTurn() {
        turnManager();
        return turn;
    }

    @Override
    public void setModel(final Model model) {
        this.model = model;
    }

    @Override
    public void setController(final Controller controller) {
        this.controller = controller;
    }

    @Override
    public void setView(final View view) {
        this.view = view;
    }

    /**
     * If the are no alive players game end whit no winner, if the is one player
     * alive he's the winner.
     */
    @Override
    public void isGameEnded() {
        if (getAlivePlayers().size() == 1) {
            // Player WON
        } else if (model.getPlayers().stream().allMatch(p -> !p.isAlive())) {
            controller.update(GameStatus.GAMEOVER);
        }
    }

    /**
     * skips the dead players turn.
     */
    private void turnManager() {
        if (!model.getPlayers().get(turn).isAlive() && model.getPlayers().stream().filter(p -> p.isAlive())
                .collect(Collectors.toList()).size() != 0) {
            turn++;
            checkTurn();
            isGameEnded();
            turnManager();

        }
    }

    private void checkTurn() {
        if (model.getPlayers().size() == turn) {
            turn = 0;
        }
    }

    private List<Tank> getAllTank() {
        return model.getPlayers().stream().map(p -> p.getTank()).collect(Collectors.toList());
    }

    private List<Player> getAlivePlayers() {
        return model.getPlayers().stream().filter(p -> p.isAlive()).collect(Collectors.toList());
    }
}
