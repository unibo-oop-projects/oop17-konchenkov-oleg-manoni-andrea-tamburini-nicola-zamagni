package view.renderer;

import model.explosion.Explosion;
import model.projectile.Projectile;
import model.terrain.Terrain;

/**
 * Represents renderer.
 *
 * @author Oleg
 *
 */
public interface Renderer {
    /**
     *
     */
    void clearScreen();

    /**
     *
     * @param projectile
     *            projectile
     */
    void renderProjectile(Projectile projectile);

    /**
     *
     * @param terrain
     *            terrain
     */
    void renderTerrain(Terrain terrain);

    /**
     *
     * @param explosion
     *            explosion
     */
    void renderExplosion(Explosion explosion);

}

