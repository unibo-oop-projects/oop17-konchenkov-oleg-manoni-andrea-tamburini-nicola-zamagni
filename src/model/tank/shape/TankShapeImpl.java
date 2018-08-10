package model.tank.shape;

import java.util.Collections;
import java.util.List;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

import controller.jsoninput.TankShapeJSON;

/**
 * Represents a tank shape.
 * 
 * @author Nicola Tamburini
 *
 */
public final class TankShapeImpl implements TankShape {

    private final List<Vector2D> outlinePoints;
    private final List<Vector2D> turretPoints;
    private final double explosionRadius;

    /**
     * * Constructor.
     *
     * @param tankJSON
     *            an object containing the information gathered from a JSON file
     */
    public TankShapeImpl(final TankShapeJSON tankJSON) {
        super();
        outlinePoints = tankJSON.getOutlinePoints();
        turretPoints = tankJSON.getTurretPoints();
        explosionRadius = tankJSON.getExplosionRadius();
    }

    @Override
    public List<Vector2D> getOutlinePoints() {
        return Collections.unmodifiableList(outlinePoints);
    }

    @Override
    public List<Vector2D> getTurretPoints() {
        return Collections.unmodifiableList(turretPoints);
    }

    @Override
    public double getExplosionRadius() {
        return this.explosionRadius;
    }
}
