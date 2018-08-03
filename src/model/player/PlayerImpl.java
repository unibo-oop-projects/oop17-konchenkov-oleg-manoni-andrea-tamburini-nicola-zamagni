package model.player;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import javafx.scene.paint.Color;
import javafx.util.Pair;
import model.projectile.ProjectileType;
import model.tank.Tank;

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
    private final Color color;
    private double lastShootPower;
    private final Tank tank;

    /**
     *
     * @param name
     *            name
     * @param tank
     *            tank
     * @param inventory
     *            inventory
     * @param color
     *            color
     *
     */
    public PlayerImpl(final String name, final Tank tank, final List<Pair<ProjectileType, Integer>> inventory, final Color color) {
        super();
        this.name = name;
        this.tank = tank; //TODO use copyconstructor
        kill = 0;
        score = 0;
        ranking = 0;
        this.inventory = inventory.stream().collect(Collectors.toList());
        this.color = new Color(color.getRed(), color.getGreen(), color.getBlue(), color.getOpacity());
        alive = true;

        lastShootPower = new Random().nextInt(100);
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
        return inventory;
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
