package model.projectile;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

import model.physics.particle.BasicParticleCreator;
import model.physics.particle.environment.Environment;

/**
 *
 * A projectile creator.
 *
 * @author Nicola Zamagni
 *
 */
public final class ProjectileCreatorImpl implements ProjectileCreator {

    private BasicProjectile createBasicProjectile(final ProjectileType projectileType, final Vector2D position,
            final Vector2D velocity, final Environment environment) {
        return new BasicProjectile(
                new BasicParticleCreator().createParticle(position, velocity, environment, projectileType.getMass(),
                        projectileType.getShape()),
                projectileType.getBlastRadius(), projectileType.getFragmentationParameters());
    };

    @Override
    public Projectile createProjectile(final ProjectileType projectileType, final Vector2D position,
            final Vector2D velocity, final Environment environment) {

        if (projectileType == ProjectileType.BOUNCY) {
            /* bouncy parameters */
            final double bouncingTime = 20.0;

            return new Bouncy(createBasicProjectile(projectileType, position, velocity, environment), bouncingTime);

        } else if (projectileType == ProjectileType.FRAG) {
            /* frag parameters */
            final int numberOfFragment = 5;

            return new Frag(createBasicProjectile(projectileType, position, velocity, environment), numberOfFragment);

        } else if (projectileType == ProjectileType.CLUSTER_EXPLOSIVE) {
            /* cluster parameters */
            final int numberOfFragment = 5;
            final double fragmentationTime = 5.0;

            return new Explosive(new Cluster(createBasicProjectile(projectileType, position, velocity, environment),
                    fragmentationTime, numberOfFragment));

        } else if (projectileType == ProjectileType.CLUSTER_BOUNCY) {
            /* cluster parameters */
            final int numberOfFragment = 5;
            final double fragmentationTime = 5.0;
            /* bouncy parameters */
            final double bouncingTime = 20.0;

            return new Bouncy(new Cluster(createBasicProjectile(projectileType, position, velocity, environment),
                    fragmentationTime, numberOfFragment), bouncingTime);

        } else if (projectileType == ProjectileType.CLUSTER_CLUSTER_EXPLOSIVE) {
            /* first cluster parameters */
            final int numberOfFragment1 = 2;
            final double fragmentationTime1 = 5.0;
            /* second cluster parameters */
            final int numberOfFragment2 = 3;
            final double fragmentationTime2 = 10.0;

            return new Explosive(
                    new Cluster(new Cluster(createBasicProjectile(projectileType, position, velocity, environment),
                            fragmentationTime1, numberOfFragment1), fragmentationTime2, numberOfFragment2));

        } else if (projectileType == ProjectileType.CLUSTER_CLUSTER_BOUNCY) {
            /* first cluster parameters */
            final int numberOfFragment1 = 2;
            final double fragmentationTime1 = 5.0;
            /* second cluster parameters */
            final int numberOfFragment2 = 3;
            final double fragmentationTime2 = 10.0;
            /* bouncy parameters */
            final double bouncingTime = 20.0;

            return new Bouncy(
                    new Cluster(new Cluster(createBasicProjectile(projectileType, position, velocity, environment),
                            fragmentationTime1, numberOfFragment1), fragmentationTime2, numberOfFragment2),
                    bouncingTime);

        } else {
            return new Explosive(createBasicProjectile(projectileType, position, velocity, environment));
        }
    }

}
