package model.projectile;

/**
 *
 * Projectile concrete decorator to add a cluster behavior.
 *
 * @author Nicola Zamagni
 *
 */
public class Cluster extends ProjectileDecorator {

    private final double fragmentTime;
    private final int numberOfFragment;
    private double elapsedTime;
    private boolean fragmented;

    /**
     *
     * Constructor.
     *
     * @param projectile
     *            projectile
     * @param fragmentTime
     *            time interval before fragmentation
     * @param numberOfFragment
     *            number of fragment
     */
    public Cluster(final AbstractProjectile projectile, final double fragmentTime, final int numberOfFragment) {
        super(projectile);
        this.fragmentTime = fragmentTime;
        this.numberOfFragment = numberOfFragment;
    }

    /**
     *
     * Updates position, velocity and acceleration of the projectile, after a
     * specified time step.
     *
     * @param timeStep
     *            time step, in second (nonnegative)
     * @throws IllegalArgumentException
     *             time step must be nonnegative
     */
    @Override
    public void update(final double timeStep) throws IllegalArgumentException {
        elapsedTime += timeStep;
        if (elapsedTime >= fragmentTime && !fragmented) {
            super.fragment(numberOfFragment);
            fragmented = true;
        }
        super.getProjectile().update(timeStep);
    }

}
