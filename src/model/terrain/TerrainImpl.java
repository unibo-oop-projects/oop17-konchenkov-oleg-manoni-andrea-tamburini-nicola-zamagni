package model.terrain;

import java.util.List;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

import model.physics.collider.Polycollider2D;

/**
*
* @author Nicola Tamburini
*
*         Terrain.
*/
public final class TerrainImpl implements Terrain {

    @Override
    public boolean isStationary() {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public Polycollider2D getPolycollider() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public List<Vector2D> getTerrainPoints() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public List<Vector2D> getSurfacePoints() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void update(double timestep) {
        // TODO Auto-generated method stub

    }

    @Override
    public void explode(Vector2D collisionPoint, double blastRadius) {
        // TODO Auto-generated method stub

    }

}
