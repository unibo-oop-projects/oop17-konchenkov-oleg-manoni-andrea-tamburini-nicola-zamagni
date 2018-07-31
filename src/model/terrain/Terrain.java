package model.terrain;

import java.util.List;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

import model.explosion.Explosion;
import model.physics.collider.Polycollider2D;

/**
 *
 * @author Nicola Tamburini
 *
 *         Terrain.
 */
public interface Terrain {

    /**
     *
     * @return true if terrain is stationary.
     */
    boolean isStationary();

    /**
     * @return polycollider represents terrain.
     * 
     */
    Polycollider2D getPolycollider();

    /**
     *
     * @return List of terrain points as Vector2D
     */
    @Deprecated
    List<Vector2D> getTerrainPoints();

    /**
     * replace with getOutlinesPoints.
     * 
     * @return surface points
     */
    @Deprecated
    List<Vector2D> getSurfacePoints();


    /**
     * update terrain.
     *
     * @param timestep
     *            timestep to update terrain particle
     */
    void update(double timestep);

    /**
     * 
     * @param explosions
     *            explosions
     */
    void explode(List<Explosion> explosions);

    /**
     * 
     * @return all terrain's chunks
     */
    List<List<Vector2D>> getOutlinesPoints();
}
