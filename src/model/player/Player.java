package model.player;

import java.util.List;

import javafx.scene.paint.Color;
import javafx.util.Pair;
import model.projectile.ProjectileType;
import model.tank.Tank;

/**
 *
 * @author Oleg
 *
 */
public interface Player {
    /**
    *
    * @return tank
    */
    Tank getTank();
    /**
     *
     * @return name
     */
    String getName();

    /**
     *
     * @return kill
     */
    int getKill();

    /**
     *
     * @param kill
     *            number of kill of the player
     */
    void setKill(int kill);

    /**
     *
     * @return score
     */
    int getScore();

    /**
     *
     * @param score
     *            score of the player
     */
    void setScore(int score);

    /**
     *
     * @return position
     */
    int getPosition();

    /**
     *
     * @param position
     *            position in ranking of the player
     */
    void setPosition(int position);

    /**
     *
     * @return color
     */
    Color getColor();

    /**
     *
     * @return inventory of projectiles
     */
    List<Pair<ProjectileType, Integer>> getInventory();

    /**
     *
     * @param projectileType
     *            projectileType
     * @param numberOfProjectiles
     *            number of projectiles of a specified type
     */
    void addToInventory(ProjectileType projectileType, Integer numberOfProjectiles);

    /**
     *
     * @param projectileType
     *            type of projectileType
     */
    void decreseNumberOfaProjectile(ProjectileType projectileType);

    /**
     *
     * @param alive
     *            alive
     */
    void setAlive(boolean alive);

    /**
     *
     * @return true if a player is alive, false if not
     */
    boolean isAlive();

    /**
     *
     * @param shootPower
     *            shoot power
     */
    void setShootPower(double shootPower);

    /**
     *
     * @return last shoot power
     */
    double getShootPower();
}
