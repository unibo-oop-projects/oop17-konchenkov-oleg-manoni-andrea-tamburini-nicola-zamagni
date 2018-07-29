package model.tank;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

import javafx.scene.paint.Color;
import model.physics.collider.Polycollider2D;
import model.physics.collider.Polycollider2DImpl;
import model.physics.particle.BasicParticleCreator;
import model.physics.particle.Particle;
import model.physics.particle.environment.Environment;
import model.physics.particle.environment.GravityOnlyEnvironment;
import model.physics.particle.shape.Sphere;
import model.tank.shape.TankShape;

/**
 * Represents a tank.
 * 
 * @author Nicola Tamburini
 *
 */
public final class TankImpl implements Tank {

    private static final double MASS = 55000.0;
    private final Color tankColor;
    private final TankShape tankShape;
    private final double scaleFactor;
    private Particle particle;
    private double elevationAngle;
    private double initialSpeed;
    private boolean destroyed;

    /**
     * /** * Constructor.
     *
     * @param tankColor
     *            tank color
     *
     * @param tankShape
     *            tank shape
     * @param scaleFactor
     *            scale factor
     * @param position
     *            position of the tank, in metre
     * @param environment
     *            environment
     * @throws IllegalArgumentException
     *             scale factor must be positive
     */
    public TankImpl(final Color tankColor, final TankShape tankShape, final double scaleFactor, final Vector2D position,
            final Environment environment) throws IllegalArgumentException {
        super();
        this.tankColor = new Color(tankColor.getRed(), tankColor.getGreen(), tankColor.getBlue(),
                tankColor.getOpacity());
        this.tankShape = tankShape;
        this.scaleFactor = scaleFactor;
        particle = new BasicParticleCreator().createParticle(position, new Vector2D(0.0, 0.0),
                new GravityOnlyEnvironment.Builder().setGravitationalAcceleration(
                        ((GravityOnlyEnvironment) environment).getGravitationalAcceleration()).build(),
                MASS, new Sphere(1.0));
        if (this.scaleFactor <= 0.0) {
            throw new IllegalArgumentException();
        }
    }

    @Override
    public Color getColor() {
        return new Color(tankColor.getRed(), tankColor.getGreen(), tankColor.getBlue(), tankColor.getOpacity());
    }

    @Override
    public double getScaleFactor() {
        return scaleFactor;
    }

    @Override
    public Polycollider2D getPolycollider2D() {
        return new Polycollider2DImpl(tankShape.getOutlinePoints().stream()
                .map(p -> p.scalarMultiply(scaleFactor).add(particle.getPosition())).collect(Collectors.toList()));
    }

    @Override
    public List<Vector2D> getOutlinePoints() {
        return tankShape.getOutlinePoints().stream().map(p -> p.scalarMultiply(scaleFactor).add(particle.getPosition()))
                .collect(Collectors.toList());
    }

    @Override
    public List<Vector2D> getTurretPoints() {
        final List<Vector2D> list = new ArrayList<>(Arrays.asList(tankShape.getTurretPoints().get(0),
                new Vector2D(Math.cos(elevationAngle), Math.sin(elevationAngle))
                        .scalarMultiply(tankShape.getTurretPoints().get(0).distance(tankShape.getTurretPoints().get(1)))
                        .add(tankShape.getTurretPoints().get(0))));

        return list.stream().map(p -> p.scalarMultiply(scaleFactor).add(particle.getPosition()))
                .collect(Collectors.toList());
    }

    @Override
    public double getElevationAngle() {
        return elevationAngle;
    }

    @Override
    public void setElevationAngle(final double elevationAngle) {
        this.elevationAngle = elevationAngle;
    }

    @Override
    public double getInitialSpeed() {
        return initialSpeed;
    }

    @Override
    public void setInitialSpeed(final double initialSpeed) {
        this.initialSpeed = initialSpeed;
    }

    @Override
    public boolean isDestroyed() {
        return destroyed;
    }

    @Override
    public void setDestroyed(final boolean destroyed) {
        this.destroyed = destroyed;
    }

    @Override
    public void setFalling() {
        particle = new BasicParticleCreator().createParticle(getPosition(), new Vector2D(0.0, 0.0),
                particle.getEnvironment(), MASS, particle.getShape());
    }

    @Override
    public double getExplosionRadius() {
        return scaleFactor * tankShape.getExplosionRadius();
    }

    @Override
    public Vector2D getPreviousPosition() {
        return particle.getPreviousPosition();
    }

    @Override
    public Vector2D getPreviousVelocity() {
        return particle.getPreviousVelocity();
    }

    @Override
    public Vector2D getPreviousAcceleration() {
        return particle.getPreviousAcceleration();
    }

    @Override
    public Vector2D getPosition() {
        return particle.getPosition();
    }

    @Override
    public Vector2D getVelocity() {
        return particle.getVelocity();
    }

    @Override
    public Vector2D getAcceleration() {
        return particle.getAcceleration();
    }

    @Override
    public boolean isStationary() {
        return particle.isStationary();
    };

    @Override
    public double getMass() {
        return MASS;
    };

    /**
     *
     * Updates position, velocity and acceleration of the tank, after a specified
     * time step.
     *
     * @param timeStep
     *            time step, in second (nonnegative)
     * @throws IllegalArgumentException
     *             time step must be nonnegative
     */
    @Override
    public void update(final double timeStep) throws IllegalArgumentException {
        particle.update(timeStep);
    }

    /**
     *
     * Updates the position (and in some cases also the velocity and acceleration)
     * of the tank, after a collision with an immovable objects.
     *
     * @param polycollider2D
     *            polycollider2D
     * @param timeStep
     *            the time step when the collision occur, in second (nonnegative)
     * @param coefficientOfRestitution
     *            coefficient of restitution [0.0, 1.0]
     * @throws IllegalArgumentException
     *             time step must be nonnegative and the coefficient of restitution
     *             in the range [0.0, 1.0]
     */
    @Override
    public void collide(final Polycollider2D polycollider2D, final double timeStep,
            final double coefficientOfRestitution) throws IllegalArgumentException {
        particle.collide(polycollider2D, timeStep, coefficientOfRestitution);
    }

}
