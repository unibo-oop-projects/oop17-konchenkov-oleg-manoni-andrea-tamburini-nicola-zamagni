package view.renderer;

import java.io.File;
import java.util.List;
import java.util.stream.IntStream;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.Stop;
import model.explosion.Explosion;
import model.projectile.Projectile;
import model.tank.Tank;
import model.terrain.Terrain;

/**
 *
 * @author Oleg
 *
 */
public final class RendererImpl implements Renderer {

    private Canvas canvas;
    private Image background;
    private GraphicsContext g;
    private double scaleFactor = 1;
    private double terrainWidth;
    private Color terrainColor;

    @Override
    public void clearScreen() {
        g.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        // g.setFill(Color.BLACK);
        g.drawImage(background, 0, 0, canvas.getWidth(), canvas.getHeight());
        // g.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
    }

    @Override
    public void renderProjectile(final Projectile projectile) {
        final double radius = 2.0;
        final double outlineRadius = 3.0;

        IntStream.range(0, projectile.getNumberOfFragment()).forEach(i -> {
            g.setFill(Color.BLACK);
            g.fillOval(scaleFactor * (projectile.getPosition().get(i).getX() - outlineRadius),
                    canvas.getHeight() - scaleFactor * projectile.getPosition().get(i).getY() - outlineRadius,
                    2.0 * outlineRadius, 2.0 * outlineRadius);
            g.setFill(Color.WHITE);
            g.fillOval(scaleFactor * (projectile.getPosition().get(i).getX() - radius),
                    canvas.getHeight() - scaleFactor * projectile.getPosition().get(i).getY() - radius, 2.0 * radius,
                    2.0 * radius);
        });
    }

    @Override
    public void renderTank(final Tank tank) {

        final Color outLineColor = Color.BLACK;
        final List<Vector2D> points = tank.getOutlinePoints();

        /* to draw outline */
        g.setStroke(outLineColor);
        g.setLineWidth(tank.getScaleFactor() * 2.0);
        g.strokeLine(scaleFactor * tank.getTurretPoints().get(0).getX(),
                canvas.getHeight() - scaleFactor * tank.getTurretPoints().get(0).getY(),
                scaleFactor * tank.getTurretPoints().get(1).getX(),
                canvas.getHeight() - scaleFactor * tank.getTurretPoints().get(1).getY());

        g.setStroke(outLineColor);
        g.setLineWidth(2.0);
        g.strokePolygon(points.stream().map(v -> scaleFactor * v.getX()).mapToDouble(Double::doubleValue).toArray(),
                points.stream().map(v -> (canvas.getHeight() - scaleFactor * v.getY())).mapToDouble(Double::doubleValue)
                        .toArray(),
                points.size());
        /* to draw outline */

        g.setFill(tank.getColor());
        g.fillPolygon(points.stream().map(v -> scaleFactor * v.getX()).mapToDouble(Double::doubleValue).toArray(),
                points.stream().map(v -> (canvas.getHeight() - scaleFactor * v.getY())).mapToDouble(Double::doubleValue)
                        .toArray(),
                points.size());

        g.setStroke(tank.getColor());
        g.setLineWidth(tank.getScaleFactor());
        g.strokeLine(scaleFactor * tank.getTurretPoints().get(0).getX(),
                canvas.getHeight() - scaleFactor * tank.getTurretPoints().get(0).getY(),
                scaleFactor * tank.getTurretPoints().get(1).getX(),
                canvas.getHeight() - scaleFactor * tank.getTurretPoints().get(1).getY());
    }

    @Override
    public void renderPolyline(final List<Vector2D> points) {
        g.setFill(Color.GREEN);
        points.forEach(po -> {
            g.fillOval(po.getX(), canvas.getHeight() - po.getY(), 2, 2);
        });
    }

    @Override
    public void renderExplosion(final Explosion explosion) {
        final int seed = (int) Math.round(Math.random());
        if (!explosion.isExploded()) {
            g.setFill(new RadialGradient(0, 0, 0.5, 0.5, 0.5, true, CycleMethod.NO_CYCLE,
                    new Stop[] { new Stop(0, seed == 0 ? Color.YELLOW : Color.BLUE),
                            new Stop(1, seed == 0 ? Color.DARKRED : Color.LIGHTCYAN) }));
            // g.setFill(Color.ORANGE);
            g.fillOval(scaleFactor * (explosion.getPosition().getX() - explosion.getCurrentBlastRadius()),
                    canvas.getHeight() - scaleFactor * explosion.getPosition().getY()
                            - explosion.getCurrentBlastRadius(),
                    scaleFactor * 2.0 * explosion.getCurrentBlastRadius(),
                    scaleFactor * 2.0 * explosion.getCurrentBlastRadius());
        }
    }

    @Override
    public void renderExplosionList(final List<Explosion> explosionList) {
        explosionList.forEach(e -> renderExplosion(e));
    }

    @Override
    public void renderTankList(final List<Tank> tankList) {
        tankList.forEach(t -> renderTank(t));
    }

    @Override
    public void renderTerrain(final Terrain terrain) {
        g.setFill(terrainColor);
        terrain.getOutlinesPoints().forEach(f -> {
            g.fillPolygon(f.stream().map(v -> scaleFactor * v.getX()).mapToDouble(Double::doubleValue).toArray(),
                    f.stream().map(v -> canvas.getHeight() - scaleFactor * v.getY()).mapToDouble(Double::doubleValue)
                            .toArray(),
                    f.size());
        });
    }

    @Override
    public void setTerrainWidth(final double terrainWidth) {
        this.terrainWidth = terrainWidth;
    }

    @Override
    public void setCanvas(final Canvas canvas) {
        this.canvas = canvas;
        g = canvas.getGraphicsContext2D();
        scaleFactor = canvas.getWidth() / terrainWidth;

    }

    @Override
    public void setBackgroundImage(final String backgroundImage) {
        background = new Image(File.separator + backgroundImage);
    }

    @Override
    public void setTerrainColor(final Color terrainColor) {
        this.terrainColor = terrainColor;

    }

}
