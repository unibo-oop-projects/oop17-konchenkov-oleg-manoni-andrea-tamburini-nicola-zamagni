package model.player;

import java.util.List;
import java.util.stream.Collectors;

import javafx.util.Pair;
import model.match.ScoreManager;
import model.match.ScoreManagerImpl;
import model.projectile.ProjectileType;
import model.tank.Tank;
import model.tank.TankImpl;

/**
 *
 * @author Oleg
 *
 */
public final class PlayerImpl implements Player {

    private final String name;
    private int kill;
    private int score;
    private int ranking;
    private final List<Pair<ProjectileType, Integer>> inventory;
    private boolean alive;
    private final Tank tank;
    private final ScoreManager scoreManager;

    /**
     *
     * @param name
     *            name
     * @param tank
     *            tank
     * @param inventory
     *            inventory
     *
     */
    public PlayerImpl(final String name, final Tank tank, final List<Pair<ProjectileType, Integer>> inventory) {
        super();
        this.name = name;
        this.tank = new TankImpl(tank);
        kill = 0;
        score = 0;
        ranking = 0;
        this.inventory = inventory.stream().collect(Collectors.toList());
        alive = true;
        scoreManager = new ScoreManagerImpl();
    }

    @Override
    public Tank getTank() {
        return tank;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getKill() {
        return kill;
    }

    @Override
    public void setKill(final int kill) {
        this.kill = kill;
    }

    @Override
    public int getScore() {
        return score;
    }

    @Override
    public void setScore(final int score) {
        this.score = score;
    }

    @Override
    public int getRanking() {
        return ranking;
    }

    @Override
    public ScoreManager getScoreManager() {
        return scoreManager;
    }

    @Override
    public void setRanking(final int ranking) {
        this.ranking = ranking;
    }

    @Override
    public void setAlive(final boolean alive) {
        this.alive = alive;
    }

    @Override
    public boolean isAlive() {
        return alive;
    }

    @Override
    public List<Pair<ProjectileType, Integer>> getInventory() {
        return inventory.stream().filter(i -> i.getValue() != 0).collect(Collectors.toUnmodifiableList());
    }

    @Override
    public void addProjectile(final ProjectileType projectile, final Integer numberOfProjectiles) {
        inventory.add(new Pair<>(projectile, numberOfProjectiles));
    }

    @Override
    public void removeProjectile(final ProjectileType type) {
        final Pair<ProjectileType, Integer> p = inventory.get(inventory
                .indexOf(inventory.stream().filter(i -> i.getKey().equals(type)).collect(Collectors.toList()).get(0)));
        inventory.set(inventory.indexOf(p), new Pair<>(p.getKey(), p.getValue() - 1));
    }

}
