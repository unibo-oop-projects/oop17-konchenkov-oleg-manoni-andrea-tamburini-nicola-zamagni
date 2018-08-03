package model.terrain;

import java.util.List;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

import model.physics.collider.Polycollider2D;

public final class FallingTerrainChunkImpl implements FallingTerrainChunk {

    @Override
    public List<Vector2D> getOutlinePoints() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void update(double timeStep) {
        // TODO Auto-generated method stub

    }

    @Override
    public void collide(Polycollider2D poly, double timeStep, double coefficentRestitution) {
        // TODO Auto-generated method stub

    }

    @Override
    public boolean isStationary() {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public List<Vector2D> getAllPoints() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Vector2D getInitialPoint() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Vector2D getFinalPoint() {
        // TODO Auto-generated method stub
        return null;
    }

}
