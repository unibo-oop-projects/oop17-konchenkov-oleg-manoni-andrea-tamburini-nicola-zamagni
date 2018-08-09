package model.player;

import java.util.List;

import javafx.util.Pair;
import model.match.ScoreManager;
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
     * @return player's ranking
     */
    int getRanking();
    /**
     * 
     * @return player's score manager
     */
    ScoreManager getScoreManager();
    /**
     *
     * @param ranking
     *            ranking of the player
     */
    void setRanking(int ranking);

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
    void addProjectile(ProjectileType projectileType, Integer numberOfProjectiles);

    /**
     *
     * @param projectileType
     *            type of projectileType
     */
    void removeProjectile(ProjectileType projectileType);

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

}
