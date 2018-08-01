package model.battlefield;

import java.util.List;

import model.explosion.Explosion;
import model.physics.particle.environment.Environment;
import model.player.Player;
import model.projectile.Projectile;
import model.terrain.Terrain;

/**
 *
 * @author Oleg
 *
 */
public interface ModelBattlefield {
    /**
     *
     * @return landing explosion.
     */
    List<Explosion> getTankExplosion();

    /**
     *
     * @return landing explosion.
     */
    List<Explosion> getLandingExplosion();

    /**
     *
     * @return enviroment
     */
    Environment getEnviroment();

    /**
     *
     * @return terrain
     */
    Terrain getTerrain();

    /**
     *
     * @return a list of players
     */
    List<Player> getPlayers();

    /**
     *
     * @return a list of flying projectiles
     */
    List<Projectile> getFlyingProjectiles();

    /**
     *
     * @param projectile
     *            projectile
     */
    void addProjectile(Projectile projectile);

    /**
     *
     * @param explosion
     *            explosion
     */
    void addLandingExplosion(Explosion explosion);

    /**
     *
     * @param explosion
     *            explosion
     */
    void addTankExplosion(Explosion explosion);

    /**
     * removes all the projectiles from the battelfield.
     */
    void removeProjectilesFromBattelfield();

    /**
     * removes all the explosions from the battelfield.
     */
    void removeTankExplosions();

    /**
     * removes all the explosions from the battelfield.
     */
    void removeLandingExplosions();
}
