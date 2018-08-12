package model.collidable.tank;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

import model.collidable.tank.color.TankColor;
import model.collidable.tank.color.TankColorImpl;
import model.collidable.tank.shape.TankShape;
import model.physics.collider.Polycollider2D;
import model.physics.collider.Polycollider2DImpl;
import model.physics.particle.BasicParticleCreator;
import model.physics.particle.Particle;
import model.physics.particle.environment.Environment;
import model.physics.particle.environment.GravityOnlyEnvironment;
import model.physics.particle.shape.Sphere;

/**
 * Represents a tank.
 * 
 * @author Nicola Tamburini
 *
 */
public final class TankImpl implements Tank {

    private static final double MASS = 55000.0;
    private final TankColor tankColor;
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
    protected TankImpl(final TankColor tankColor, final TankShape tankShape, final double scaleFactor, final Vector2D position,
            final Environment environment) throws IllegalArgumentException {
        super();
        this.tankColor = new TankColorImpl(tankColor.getRed(), tankColor.getGreen(), tankColor.getBlue(),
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

    /**
     *
     * Copy Constructor.
     *
     * @param tank
     *            tank
     */
    public TankImpl(final Tank tank) {
        this(tank.getColor(), tank.getTankShape(), tank.getScaleFactor(), tank.getPosition(), tank.getEnvironment());
    }

    @Override
    public TankColor getColor() {
        return new TankColorImpl(tankColor.getRed(), tankColor.getGreen(), tankColor.getBlue(), tankColor.getOpacity());
    }

    @Override
    public TankShape getTankShape() {
        return this.tankShape;
    }

    @Override
    public double getScaleFactor() {
        return scaleFactor;
    }

    @Override
    public Polycollider2D getPolycollider() {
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
    public Vector2D getTurretMuzzle() {
        return getTurretPoints().get(1);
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
    public double getProjectileInitialSpeed() {
        return initialSpeed;
    }

    @Override
    public void setProjectileInitialSpeed(final double initialSpeed) {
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

    @Override
    public Environment getEnvironment() {
        return this.particle.getEnvironment();
    }

    @Override
    public void update(final double timeStep) throws IllegalArgumentException {
        particle.update(timeStep);
    }

    @Override
    public void collide(final Polycollider2D polycollider2D, final double timeStep,
            final double coefficientOfRestitution) throws IllegalArgumentException {
        particle.collide(polycollider2D, timeStep, coefficientOfRestitution);
    }

    @Override
    public double getKineticEnergy() {
        return particle.getKineticEnergy();
    }
    
    public static class Builder{
        private TankColor tankcolor;
        private TankShape tankshape;
        private double scalefactor;
        private Vector2D position;
        private Environment environment;
        
        public Builder setTankColor(final TankColor tankcolor) {
            this.tankcolor = tankcolor;
            return this;
        }
        
        public Builder setTankShape(final TankShape tankshape) {
            this.tankshape = tankshape;
            return this;
        }
        public Builder setScaleFactor(final double scalefactory) {
            this.scalefactor = scalefactory;
            return this;
        }
        public Builder setPosition(final Vector2D position) {
            this.position = position;
            return this;
        }
        public Builder setEnvironment(final Environment environment) {
            this.environment = environment;
            return this;
        }
        
        public TankImpl build() throws IllegalStateException {
            if(tankcolor == null || tankshape == null || position == null || environment ==  null) {
                throw new IllegalStateException();
            }
            return new TankImpl(tankcolor, tankshape, scalefactor, position, environment);
        }
        
    }

}
