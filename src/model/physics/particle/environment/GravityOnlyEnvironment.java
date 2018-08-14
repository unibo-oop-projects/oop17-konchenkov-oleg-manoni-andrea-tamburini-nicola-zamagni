package model.physics.particle.environment;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

/**
 *
 * Represents the environment where the physical phenomenon takes place. In this
 * environment there is an uniform gravitational field.
 *
 * @author Nicola Zamagni
 *
 */
public class GravityOnlyEnvironment implements Environment {

    private final Vector2D gravitationalAcceleration;

    /**
     *
     * Constructor.
     *
     * @param gravitationalAcceleration
     *            gravitational acceleration, in metres per second squared
     */
    protected GravityOnlyEnvironment(final Vector2D gravitationalAcceleration) {
        this.gravitationalAcceleration = gravitationalAcceleration;
    }

    /**
     *
     * Constructor.
     *
     * @param builder
     *            basic builder
     * @throws IllegalArgumentException
     *             fluid density must be positive
     */
    protected GravityOnlyEnvironment(final Builder builder) {
        this(builder.gA);
    }

    /**
     *
     * Copy Constructor.
     *
     * @param gravityOnlyEnvironment
     *            gravity only environment
     */
    public GravityOnlyEnvironment(final GravityOnlyEnvironment gravityOnlyEnvironment) {
        this(gravityOnlyEnvironment.getGravitationalAcceleration());
    }

    /**
     *
     * Returns the gravitational acceleration.
     *
     * @return gravitational acceleration, in metres per second squared
     */
    public Vector2D getGravitationalAcceleration() {
        return gravitationalAcceleration;
    }

    /**
     *
     * Environment builder.
     *
     * @author Nicola Zamagni
     *
     */
    public static class Builder {

        private Vector2D gA;

        /**
         *
         * Sets the environment gravitational acceleration.
         *
         * @param gravitationalAcceleration
         *            gravitational acceleration, in metres per second squared
         * @return basic builder
         */
        public Builder setGravitationalAcceleration(final Vector2D gravitationalAcceleration) {
            gA = gravitationalAcceleration;
            return this;
        }

        /**
         *
         * @return environment
         */
        public GravityOnlyEnvironment build() {
            if (gA == null) {
                throw new IllegalStateException();
            }
            return new GravityOnlyEnvironment(this);
        }

    }
}
