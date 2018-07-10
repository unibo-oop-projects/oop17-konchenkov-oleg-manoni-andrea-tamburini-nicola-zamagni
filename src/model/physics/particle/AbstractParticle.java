package model.physics.particle;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

import model.physics.particle.environment.Environment;
import model.physics.particle.shape.ParticleShape;

/**
 *
 * Represents a particle.
 *
 * @author Nicola Zamagni
 *
 */
public abstract class AbstractParticle implements Particle {

    private Vector2D position;
    private Vector2D velocity;
    private Vector2D acceleration;
    private Vector2D previousPosition;
    private Vector2D previousVelocity;
    private Vector2D previousAcceleration;

    private boolean stationary;

    private final double mass;

    private final Environment environment;

    private final ParticleShape shape;

    /**
     *
     * Constructor.
     *
     * @param position
     *            position, in metre
     * @param velocity
     *            velocity, in metres per second
     * @param environment
     *            environment
     * @param mass
     *            mass, in kilogram
     * @param shape
     *            shape
     * @throws IllegalArgumentException
     *             mass must be positive
     */
    protected AbstractParticle(final Vector2D position, final Vector2D velocity, final double mass,
            final Environment environment, final ParticleShape shape) throws IllegalArgumentException {
        super();
        this.position = position;
        this.velocity = velocity;
        acceleration = Vector2D.ZERO;
        setPrevious();
        this.mass = mass;
        this.environment = environment;
        this.shape = shape;
        if (this.mass <= 0) {
            throw new IllegalArgumentException();
        }
    }

    /**
     *
     * Copy constructor.
     *
     * @param particle
     *            particle
     */
    protected AbstractParticle(final Particle particle) {
        this(particle.getPosition(), particle.getPreviousVelocity(), particle.getMass(), particle.getEnvironment(),
                particle.getShape());
    }

    @Override
    public final Vector2D getPosition() {
        return position;
    }

    @Override
    public final Vector2D getVelocity() {
        return velocity;
    }

    @Override
    public final Vector2D getAcceleration() {
        return acceleration;
    }

    @Override
    public final Vector2D getPreviousPosition() {
        return previousPosition;
    }

    @Override
    public final Vector2D getPreviousVelocity() {
        return previousVelocity;
    }

    @Override
    public final Vector2D getPreviousAcceleration() {
        return previousAcceleration;
    }

    /**
     *
     * Sets the current position of the particle.
     *
     * @param position
     *            position, in metre
     */
    protected final void setPosition(final Vector2D position) {
        this.position = position;
    }

    /**
     *
     * Sets the current velocity of the particle.
     *
     * @param velocity
     *            velocity, in metres per second
     */
    protected final void setVelocity(final Vector2D velocity) {
        this.velocity = velocity;
    }

    /**
     *
     * Sets the current acceleration of the particle.
     *
     * @param acceleration
     *            acceleration, in metres per second squared
     */
    protected final void setAcceleration(final Vector2D acceleration) {
        this.acceleration = acceleration;
    }

    /**
     *
     * Sets the previous values of position, velocity and acceleration of the
     * particle.
     *
     */
    protected final void setPrevious() {
        previousPosition = position;
        previousVelocity = velocity;
        previousAcceleration = acceleration;
    }

    @Override
    public final boolean isStationary() {
        return stationary;
    }

    /**
     *
     * Set the status of the particle.
     *
     * @param stationary
     *            true if the particle is stationary, false otherwise
     */
    protected final void setStationary(final boolean stationary) {
        this.stationary = stationary;
        if (stationary) {
            setVelocity(Vector2D.ZERO);
        }
    }

    @Override
    public final double getMass() {
        return mass;
    }

    @Override
    public final Environment getEnvironment() {
        return environment;
    }

    @Override
    public final ParticleShape getShape() {
        return shape;
    }

}
