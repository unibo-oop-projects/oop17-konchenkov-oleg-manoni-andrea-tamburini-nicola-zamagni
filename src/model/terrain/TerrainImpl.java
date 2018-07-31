package model.terrain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

import model.explosion.Explosion;
import model.physics.collider.Polycollider2D;
import model.physics.collider.Polycollider2DImpl;

/**
 * Terrain.
 * 
 * @author Nicola Tamburini
 *
 * 
 */
public final class TerrainImpl implements Terrain {

    private static final int SAMPLING = 5;
    private final Predicate<Integer> predicate = i -> i % SAMPLING == 0;

    private List<Vector2D> surface;
    private List<Vector2D> terrain;

    private final Polycollider2D poly = new Polycollider2DImpl(new ArrayList<Vector2D>());

    private final long seed;
    private final double height;
    private final double waveLength;

    /**
     * 
     * @param seed
     *            terrain generator seed
     * @param height
     *            terrain's height
     * @param waveLength
     *            terrain's wave length
     */
    public TerrainImpl(final long seed, final double height, final double waveLength) {
        this.seed = seed;
        this.height = height;
        this.waveLength = waveLength;
        generateTerrain();
    }

    private void generateTerrain() {
        final Perlin1D perlin = new Perlin1DImpl(seed, height, waveLength);
        surface = IntStream.rangeClosed(0, (int) waveLength).filter(i -> predicate.test(i) || i == waveLength)
                .mapToObj(i -> new Vector2D(i, (int) perlin.noise(i))).collect(Collectors.toList());

        terrain = new ArrayList<>();
        surface.forEach(v -> {
            terrain.addAll(getTerrainPointsFromPointToZero(v));
        });
    }

    private List<Vector2D> getTerrainPointsFromPointToZero(final Vector2D p) {
        return IntStream.rangeClosed(0, (int) p.getY()).boxed().map(i -> new Vector2D(p.getX(), i))
                .collect(Collectors.toList());
    }

    @Override
    public boolean isStationary() {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public Polycollider2D getPolycollider() {
        return this.poly;
    }

    @Override
    public List<Vector2D> getTerrainPoints() {
        return Collections.unmodifiableList(this.terrain);
    }

    @Override
    public List<Vector2D> getSurfacePoints() {
        return Collections.unmodifiableList(this.surface);
    }

    @Override
    public void update(final double timestep) {
    }

    @Override
    public void explode(final List<Explosion> explosions) {
        explosions.forEach(ex -> {
            terrain = terrain.stream().filter(v -> !checkExplosionRadius(v, ex.getPosition(), ex.getBlastRadius())
                    || Double.compare(v.getY(), 0) == 0).collect(Collectors.toList());
            updateSurface(ex.getPosition().getX() - ex.getBlastRadius(), ex.getPosition().getX() + ex.getBlastRadius());
        });

    }

    private boolean checkExplosionRadius(final Vector2D p, final Vector2D collisionPoint,
            final double explosionRadius) {
        return Math.pow(p.getX() - collisionPoint.getX(), 2) + Math.pow(p.getY() - collisionPoint.getY(), 2) <= Math
                .pow(explosionRadius, 2);

    }

    private void updateSurface(final double xIn, final double xFin) {

        surface.removeIf(v -> v.getX() >= xIn && v.getX() <= xFin);
        surface.addAll(terrain.stream().map(v -> v.getX()).filter(d -> d >= xIn && d <= xFin).distinct()
                .map(d -> getVector2DWhitMaxY(terrain, d)).collect(Collectors.toList()));
        surface = surface.stream().sorted((v1, v2) -> Double.compare(v1.getX(), v2.getX())).distinct()
                .collect(Collectors.toList());

    }

    private Vector2D getVector2DWhitMaxY(final List<Vector2D> l, final double x) {
        return l.stream().filter(v -> Double.compare(v.getX(), x) == 0)
                .max((o1, o2) -> Double.compare(o1.getY(), o2.getY())).orElse(new Vector2D(x, 0.0));
    }

    @Override
    public List<List<Vector2D>> getOutlinesPoints() {
        final List<List<Vector2D>> outlines = new ArrayList<>();
        outlines.add(getSurfacePoints());
        return outlines;
    }

}
