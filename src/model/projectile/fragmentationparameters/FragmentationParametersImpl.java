package model.projectile.fragmentationparameters;

/**
 * Contains the parameters of a fragmentation device.
 *
 * Instances of this class are guaranteed to be immutable.
 *
 * @author Nicola Zamagni
 *
 */
public final class FragmentationParametersImpl implements FragmentationParameters {

    private final double heatOfExplosion;
    private final double fragmentationDeviceGeometricalConstant;
    private final double chargeToMetalMassRatio;
    private final double metalDensity;
    private final double explosionCone;

    /**
     *
     * Constructor.
     *
     * @param heatOfExplosion
     *            heat of explosion, in Joule per kilogram
     * @param fragmentationDeviceGeometricalConstant
     *            fragmentation device geometrical constant
     * @param chargeToMetalMassRatio
     *            charge to metal mass ratio
     * @param metalDensity
     *            metal density, in kilogram per cubic metre
     * @param explosionCone
     *            explosion cone, in radians
     * @throws IllegalArgumentException
     *             heat of explosion, fragmentation device geometrical constant,
     *             charge to metal mass ratio, metal density must all be
     *             nonnegative. Explosion cone must be in the range [0.0, 2 *
     *             Math.Pi] radians.
     */
    protected FragmentationParametersImpl(final double heatOfExplosion,
            final double fragmentationDeviceGeometricalConstant, final double chargeToMetalMassRatio,
            final double metalDensity, final double explosionCone) throws IllegalArgumentException {
        super();
        this.heatOfExplosion = heatOfExplosion;
        this.fragmentationDeviceGeometricalConstant = fragmentationDeviceGeometricalConstant;
        this.chargeToMetalMassRatio = chargeToMetalMassRatio;
        this.metalDensity = metalDensity;
        this.explosionCone = explosionCone;
        if (this.heatOfExplosion < 0 || this.fragmentationDeviceGeometricalConstant < 0
                || this.chargeToMetalMassRatio < 0 || this.metalDensity < 0 || this.explosionCone < 0.0
                || this.explosionCone > 2 * Math.PI) {
            throw new IllegalArgumentException();
        }
    }

    /**
     *
     * Constructor.
     *
     * @param builder
     *            builder
     * @throws IllegalArgumentException
     *             heat of explosion, fragmentation device geometrical constant,
     *             charge to metal mass ratio, metal density must all be
     *             nonnegative. Explosion cone must be in the range [0.0, 2 *
     *             Math.Pi] radians.
     */
    protected FragmentationParametersImpl(final Builder builder) throws IllegalArgumentException {
        this(builder.hoe, builder.fdgc, builder.ctmmr, builder.md, builder.ec);
    }

    @Override
    public double getHeatOfExplosion() {
        return heatOfExplosion;
    }

    @Override
    public double getFragmentationDeviceGeometricalConstant() {
        return fragmentationDeviceGeometricalConstant;
    }

    @Override
    public double getChargeToMetalMassRatio() {
        return chargeToMetalMassRatio;
    }

    @Override
    public double getMetalDensity() {
        return metalDensity;
    }

    @Override
    public double getExplosionCone() {
        return explosionCone;
    }

    @Override
    public double getgetInitialFragmentSpeed() {
        return Math.sqrt(2.0 * heatOfExplosion * chargeToMetalMassRatio
                / (1 + fragmentationDeviceGeometricalConstant * chargeToMetalMassRatio));
    }

    /**
     *
     * Builder.
     *
     * @author Nicola Zamagni
     *
     */
    public static class Builder {

        private double hoe;
        private double fdgc;
        private double ctmmr;
        private double md;
        private double ec;

        /**
         *
         * Sets the heat of explosion.
         *
         * @param heatOfExplosion
         *            heat of explosion, in Joule per kilogram
         * @return builder
         */
        public Builder setHeatOfExplosion(final double heatOfExplosion) {
            hoe = heatOfExplosion;
            return this;
        }

        /**
         *
         * Sets the fragmentation device geometrical constant.
         *
         * @param fragmentationDeviceGeometricalConstant
         *            fragmentation device geometrical constant
         * @return builder
         */
        public Builder setFragmentationDeviceGeometricalConstant(final double fragmentationDeviceGeometricalConstant) {
            fdgc = fragmentationDeviceGeometricalConstant;
            return this;
        }

        /**
         *
         * Sets the charge to metal mass ratio.
         *
         * @param chargeToMetalMassRatio
         *            charge to metal mass ratio
         * @return builder
         */
        public Builder setChargeToMetalMassRatio(final double chargeToMetalMassRatio) {
            ctmmr = chargeToMetalMassRatio;
            return this;
        }

        /**
         *
         * Sets the metal density.
         *
         * @param metalDensity
         *            metal density, in kilogram per cubic metre
         * @return builder
         */
        public Builder setMetalDensity(final double metalDensity) {
            md = metalDensity;
            return this;
        }

        /**
         *
         * Sets the explosion cone.
         *
         * @param explosionCone
         *            explosion cone, in radians
         * @return builder
         */
        public Builder setExplosionCone(final double explosionCone) {
            ec = explosionCone;
            return this;
        }

        /**
         *
         * @return FragmentationParameters
         */
        public FragmentationParametersImpl build() {
            return new FragmentationParametersImpl(this);
        }

    }

}
