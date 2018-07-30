package model.tank.shape;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

/**
 * Represents a tank shape.
 * 
 * @author Nicola Tamburini
 *
 */
public final class TankShapeImpl implements TankShape {

    private final List<Vector2D> outlinePoints = Arrays.asList(new Vector2D(-3.0, 0.0), new Vector2D(-5.0, .0),
            new Vector2D(-5.0, 1.5), new Vector2D(-4.5, 2.0), new Vector2D(-2.0, 2.0), new Vector2D(-2.5, 2.5),
            new Vector2D(-2.0, 3.0), new Vector2D(2.0, 3.0), new Vector2D(2.5, 2.5), new Vector2D(2.0, 2.0),
            new Vector2D(4.5, 2.0), new Vector2D(5.0, 1.5), new Vector2D(5.0, 1.0), new Vector2D(3.0, 0.0), new Vector2D(-3.0, 0.0));
    private final List<Vector2D> turretPoints = Arrays.asList(new Vector2D(0.0, 3.0), new Vector2D(5.0, 3.0));
    private static final  double EXPLOSIONRADIUS = 9.0;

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
        return EXPLOSIONRADIUS;
    }
}
