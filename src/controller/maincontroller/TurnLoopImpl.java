package controller.maincontroller;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;



import javafx.animation.AnimationTimer;
import model.battlefield.ModelBattlefield;
import model.explosion.Explosion;
import model.explosion.ExplosionImpl;
import model.tank.Tank;
import view.maincontroller.View;

/**
 *
 * @author Oleg
 *
 */
public final class TurnLoopImpl implements TurnLoop {
    private static final double TIME_STEP = 1.0 / 6.0;
    private static final double COR_PROJECTILE_VS_TANK = 0.0;
    private static final double COR_PROJECTILE_VS_TERRAIN = 1.0;
    private static final double COR_TANK_VS_TERRAIN = 0.0;
    private static final double EXPLOSION_TIME = 2.0;
    private static final int PROJECTILE_INDEX = 0;
    private View view;
    private ModelBattlefield battlefield;
    private GameLoop gameLoop;
    private Status status = Status.PHASE0;
    private boolean turnStarted;
    private AnimationTimer loopTimer;

    @Override
    public void start() {
        turnStarted = true;
        // TURNS LOGICS

        loopTimer = new AnimationTimer() {

            @Override
            public void handle(final long now) {
                switch (status) {

                case PHASE0: /* projectile motion until landing, creation of an explosion list. */
                    // UPDATE

                    battlefield.getFlyingProjectiles().get(PROJECTILE_INDEX).update(TIME_STEP);
                    // COLLISION
                    /* check collision projectile vs tank */
                    battlefield.getPlayers().stream().map(player -> player.getTank()).forEach(tank -> {
                        if (battlefield.getFlyingProjectiles().get(PROJECTILE_INDEX)
                                .checkAnyFragmentCollision(tank.getPolycollider2D())) {
                            battlefield.getFlyingProjectiles().get(PROJECTILE_INDEX).collide(tank.getPolycollider2D(),
                                    TIME_STEP, COR_PROJECTILE_VS_TANK);
                            tank.setDestroyed(true);
                            /* populates list of tank explosions */
                            battlefield.addTankExplosion(
                                    new ExplosionImpl(tank.getPosition(), tank.getExplosionRadius(), EXPLOSION_TIME));
                        }
                    });
                    /* check collision projectile vs terrain  */
                    if (battlefield.getFlyingProjectiles().get(PROJECTILE_INDEX)
                            .checkAnyFragmentCollision(battlefield.getTerrain().getPolycollider())) {
                        battlefield.getFlyingProjectiles().get(PROJECTILE_INDEX).collide(battlefield.getTerrain().getPolycollider(),
                                TIME_STEP, COR_PROJECTILE_VS_TERRAIN);

                    }

                    // RENDER
                    /* CHECK PROJECTILE REMOTION!! */

                    view.getRenderer().clearScreen();
                    view.getRenderer().renderTerrain(battlefield.getTerrain());
                    view.getRenderer().renderTankList(getAlivePlayersTank());
                    view.getRenderer().renderProjectile(battlefield.getFlyingProjectiles().get(PROJECTILE_INDEX));
                    /* builds list of landing explosions */
                    if (battlefield.getFlyingProjectiles().get(PROJECTILE_INDEX).getNumberOfFragment() == battlefield
                            .getFlyingProjectiles().get(PROJECTILE_INDEX).getFragmentLandingPoint().size()) {
                        battlefield.getFlyingProjectiles().get(PROJECTILE_INDEX).getFragmentLandingPoint().stream()
                                .map(p -> new ExplosionImpl(p,
                                        battlefield.getFlyingProjectiles().get(PROJECTILE_INDEX).getBlastRadius(),
                                        EXPLOSION_TIME))
                                .forEach(e -> battlefield.addLandingExplosion(e));
                        /* removing projectile from the battlefield after landing explosion creation */
                        battlefield.removeProjectilesFromBattelfield();
                        status = Status.PHASE1;
                    }
                    break;

                case PHASE1: /* landing explosions */
                    battlefield.getLandingExplosion().forEach(e -> {
                        e.update(TIME_STEP);
                    });

                    view.getRenderer().clearScreen();
                    /*
                     * when explosion apex is reached, chunks of terrain must be removed from
                     * terrain models
                     */
                    if (battlefield.getLandingExplosion().stream().allMatch(e -> e.isApexTime(TIME_STEP))) {
                        //TODO Terrain Explosion
                    }
                    view.getRenderer().renderTerrain(battlefield.getTerrain());
                    view.getRenderer().renderTankList(getAlivePlayersTank());
                    view.getRenderer().renderExplosionList(battlefield.getLandingExplosion());
                    if (battlefield.getLandingExplosion().stream().allMatch(e -> e.isExploded())) {
                        status = Status.PHASE2;
                    }
                    break;

                case PHASE2: /* tank explosions */
                    view.getRenderer().clearScreen();
                    /*
                     * when explosion apex is reached, chunks of terrain must be removed from
                     * terrain models
                     */
                    battlefield.getTankExplosion().forEach(e -> {
                        e.update(TIME_STEP);
                        if (battlefield.getTankExplosion().stream().allMatch(ex -> ex.isApexTime(TIME_STEP))){
                          //TODO Terrain Explosion
                        }
                    });
                    view.getRenderer().renderTerrain(battlefield.getTerrain());
                    /* render the right tanks */
                    getMissedTank().forEach(t -> view.getRenderer().renderTank(t));
                    getHittedTank().stream()
                            .map(t -> IntStream.range(0, getExplosionApexNotReached().size())
                                    .mapToObj(i -> getExplosionApexNotReached().get(i))
                                    .filter(e -> e.getPosition().equals(t.getPosition())));
                    getExplosionApexNotReached().stream()
                            .map(e -> IntStream.range(0, getHittedTank().size()).mapToObj(i -> getHittedTank().get(i))
                                    .filter(t -> t.getPosition().equals(e.getPosition())))
                            .flatMap(Function.identity()).forEach(t -> view.getRenderer().renderTank(t));
                    view.getRenderer().renderExplosionList(battlefield.getTankExplosion());
                    if (battlefield.getTankExplosion().stream().allMatch(e -> e.isExploded())) {
                        status = Status.PHASE3;
                    }

                    break;

                case PHASE3: /*
                              * sets destroyed tanks players to dead and removing explosions from the
                              * battlefield
                              */
                    battlefield.getPlayers().stream().filter(p -> p.getTank().isDestroyed()).forEach(p -> p.setAlive(false));
                    battlefield.removeLandingExplosions();
                    battlefield.removeTankExplosions();
                    status = Status.PHASE4;
                    break;

                case PHASE4: /* terrain settlement */
                    battlefield.getTerrain().update(TIME_STEP);
                    view.getRenderer().clearScreen();
                    view.getRenderer().renderTerrain(battlefield.getTerrain());
                    view.getRenderer().renderTankList(getAlivePlayersTank());
                    if (battlefield.getTerrain().isStationary()) {
                        status = Status.PHASE5;
                    }
                    break;

                case PHASE5: /* tank settlement and so a player's turn ending */
                    getAlivePlayersTank().forEach(t -> t.setFalling());
                    getAlivePlayersTank().forEach(t -> t.update(TIME_STEP));
                    getAlivePlayersTank().stream()
                            .filter(t -> battlefield.getTerrain().getPolycollider().isIntersected(t.getPreviousPosition(),
                                    t.getPosition(), t.getVelocity()))
                            .forEach(t -> t.collide(battlefield.getTerrain().getPolycollider(), TIME_STEP,
                                    COR_TANK_VS_TERRAIN));

                    if (battlefield.getPlayers().stream().map(p -> p.getTank()).allMatch(tank -> tank.isStationary())) {
                        status = Status.PHASE6;
                    }
                    view.getRenderer().clearScreen();
                    view.getRenderer().renderTerrain(battlefield.getTerrain());
                    view.getRenderer().renderTankList(getAlivePlayersTank());
                    break;
                case PHASE6:
                    turnStarted = false;
                    stop();
                    gameLoop.isGameEnded();
                    status = Status.PHASE0;
                    break;
                case PHASE7:
                    break;
                default:
                    break;
                }
            }
        };
        loopTimer.start();

    }

    @Override
    public void setBattlefield(final ModelBattlefield battelfield) {
        this.battlefield = battelfield;

    }

    @Override
    public void setView(final View view) {
        this.view = view;
    }

    @Override
    public void setGameLoop(final GameLoop gameLoop) {
        this.gameLoop = gameLoop;

    }

    private List<Tank> getMissedTank() {
        return battlefield.getPlayers().stream().filter(p -> p.isAlive()).map(p -> p.getTank()).filter(t -> !t.isDestroyed())
                .collect(Collectors.toList());

    }

    private List<Tank> getHittedTank() {
        return battlefield.getPlayers().stream().filter(p -> p.isAlive()).map(p -> p.getTank()).filter(t -> t.isDestroyed())
                .collect(Collectors.toList());
    }

    private List<Explosion> getExplosionApexNotReached() {
        return battlefield.getTankExplosion().stream().filter(e -> !e.isApexReached()).collect(Collectors.toList());
    }

    private List<Tank> getAlivePlayersTank() {
        return battlefield.getPlayers().stream().filter(p -> p.isAlive()).map(p -> p.getTank()).collect(Collectors.toList());
    }

    enum Status {
        PHASE0, PHASE1, PHASE2, PHASE3, PHASE4, PHASE5, PHASE6, PHASE7, PHASE8, PHASE9;

    }

    @Override
    public boolean isTurnStarted() {
        return turnStarted;
    }

    @Override
    public void stop() {
        loopTimer.stop();
    }

}
