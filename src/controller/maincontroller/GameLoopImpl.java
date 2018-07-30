package controller.maincontroller;

import java.util.List;
import java.util.stream.Collectors;

import javafx.animation.AnimationTimer;
import model.battelfield.ModelBattelfield;
import model.player.Player;
import model.tank.Tank;
import view.maincontroller.View;

/**
 *
 * @author Author
 *
 */
public final class GameLoopImpl implements GameLoop {
    /**
     * time step.
     */
    private static final double TIME_STEP = 1.0 / 6.0;
    /**
     * cor tank vs terrain.
     */
    private static final double COR_TANK_VS_TERRAIN = 0.0;
    private int turn;
    private ModelBattelfield battlefield;
    private View view;
    private TurnLoop turnLoop;
    private Controller controller;

    @Override
    public void startNewTurn() {
        if (!turnLoop.isTurnStarted()
                && battlefield.getPlayers().stream().map(p -> p.getTank()).allMatch(tank -> tank.isStationary())) {
            turnManager();
            /* Creating a new projectile from user inputs parameters */
            // create new projectile
            turnLoop.start();
            turn++;
            checkTurn();
        }
    }

    /**
     * stops the turn loop.
     */
    @Override
    public void stopLoop() {
        turnLoop.stop();
    }

    /**
     * draw all players tanks.
     */
    @Override
    public void tankFall() {
        final AnimationTimer t = new AnimationTimer() {

            @Override
            public void handle(final long now) {
                getALLTank().forEach(t -> t.update(TIME_STEP));
                getALLTank().stream()
                        .filter(t -> battlefield.getTerrain().getPolycollider().isIntersected(t.getPreviousPosition(),
                                t.getPosition(), t.getVelocity()))
                        .forEach(t -> t.collide(battlefield.getTerrain().getPolycollider(), TIME_STEP,
                                COR_TANK_VS_TERRAIN));

                stop();

                view.getRenderer().clearScreen();
                view.getRenderer().renderTerrain(battlefield.getTerrain());
                view.getRenderer().renderTankList(getALLTank());

            }
        };
        t.start();
    }

    @Override
    public void setTurnLoop(final TurnLoop gameLoop) {
        turnLoop = gameLoop;
    }

    @Override
    public int getTurn() {
        turnManager();
        return turn;
    }

    @Override
    public void setModelBattlefild(final ModelBattelfield battlefield) {
        this.battlefield = battlefield;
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
        } else if (battlefield.getPlayers().stream().allMatch(p -> !p.isAlive())) {
            controller.update(GameStatus.GAMEOVER);
        }
    }

    /**
     * skips the dead players turn.
     */
    private void turnManager() {
        if (!battlefield.getPlayers().get(turn).isAlive() && battlefield.getPlayers().stream().filter(p -> p.isAlive())
                .collect(Collectors.toList()).size() != 0) {
            turn++;
            checkTurn();
            isGameEnded();
            turnManager();

        }
    }

    private void checkTurn() {
        if (battlefield.getPlayers().size() == turn) {
            turn = 0;
        }
    }

    private List<Tank> getALLTank() {
        return battlefield.getPlayers().stream().map(p -> p.getTank()).collect(Collectors.toList());
    }

    private List<Player> getAlivePlayers() {
        return battlefield.getPlayers().stream().filter(p -> p.isAlive()).collect(Collectors.toList());
    }
}
