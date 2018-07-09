package model.physics.particle.environment;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

/**
 *
 * Represents the environment where the physical phenomenon takes place. In this
 * environment there is an uniform gravitational field.
 *
 * Instances of this class are guaranteed to be immutable.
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
    protected GravityOnlyEnvironment(final BasicBuilder builder) {
        this(builder.gA);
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
     * A basic builder to build environment form numeric data.
     *
     * @author Author
     *
     */
    public static class BasicBuilder {

        private Vector2D gA;

        /**
         *
         * Sets the environment gravitational acceleration.
         *
         * @param gravitationalAcceleration
         *            gravitational acceleration, in metres per second squared
         * @return basic builder
         */
        public BasicBuilder setGravitationalAcceleration(final Vector2D gravitationalAcceleration) {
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
