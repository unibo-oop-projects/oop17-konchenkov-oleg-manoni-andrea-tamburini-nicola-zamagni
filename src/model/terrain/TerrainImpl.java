package model.terrain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

import model.physics.collider.Polycollider2D;
import model.physics.collider.Polycollider2DImpl;

/**
 *
 * @author Nicola Tamburini
 *
 *         Terrain.
 */
public final class TerrainImpl implements Terrain {

    private List<Vector2D> surface = new ArrayList<>();
    private List<Vector2D> terrain = new ArrayList<>();

    private Polycollider2D poly = new Polycollider2DImpl(new ArrayList<Vector2D>());
 
    private final long seed;
    private final double height;
    private final double terrainWidth;

    public TerrainImpl(final long seed, final double height, final double terrainWidth) {
        this.seed = seed;
        this.height = height;
        this.terrainWidth = terrainWidth;
        generateTerrain();
    }
    
    private void generateTerrain() {
        surface = IntStream.rangeClosed(0, (int) terrainWidth)
                .mapToObj(i -> new Vector2D(i, 100.0)).collect(Collectors.toList());

        terrain = new ArrayList<>();
        surface.forEach(v -> {
            terrain.addAll(getTerrainPointsFromPointToZero(v));
        });
    }
    private List<Vector2D> getTerrainPointsFromPointToZero(final Vector2D p) {
        return IntStream.rangeClosed(0, (int) p.getY()).boxed()
                .map(i -> new Vector2D(p.getX(), i)).collect(Collectors.toList());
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
    public void update(double timestep) {
        // TODO Auto-generated method stub

    }

    @Override
    public void explode(Vector2D collisionPoint, double blastRadius) {
        terrain = terrain.stream()
                .filter(v -> !checkExplosionRadius(v, collisionPoint, blastRadius) || Double.compare(v.getY(), 0) == 0)
                .collect(Collectors.toList());
        updateSurface(collisionPoint.getX() - blastRadius, collisionPoint.getX() + blastRadius);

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

}
