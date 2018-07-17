package demo.particle;

import java.util.Arrays;
import java.util.List;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polyline;
import javafx.stage.Stage;
import model.physics.collider.Polycollider2D;
import model.physics.collider.Polycollider2DImpl;
import model.physics.particle.BasicParticleCreator;
import model.physics.particle.Particle;
import model.physics.particle.environment.Environment;
import model.physics.particle.environment.QuadraticDragEnvironment;
import model.physics.particle.shape.Sphere;

/**
 *
 * A simple Graphical demo to see particle in motion.
 *
 * @author Nicola Zamagni
 *
 */
public final class DemoQuadraticDragFlipper extends Application {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;

    private static final double CIRCLE_RADIUS = 4;

    /**
     *
     * main.
     *
     * @param args
     *            arguments
     */
    public static void main(final String[] args) {
        launch(args);
    }

    @Override
    public void start(final Stage stage) throws Exception {

        stage.setTitle(this.getClass().getSimpleName().toString());

        final Group root = new Group();
        final Scene scene = new Scene(root, WIDTH, HEIGHT, Color.BLACK);

        /* polyCollider2D build */
        final List<Vector2D> points = Arrays
                .asList(new Vector2D[] { new Vector2D(WIDTH / 2, 0.0), new Vector2D(WIDTH, HEIGHT / 2),
                        new Vector2D(WIDTH / 2, HEIGHT), new Vector2D(0.0, HEIGHT / 2), new Vector2D(WIDTH / 2, 0.0) });
        final Polycollider2D polycollyder2D = new Polycollider2DImpl(points);

        /* environment build */
        final double g = -9.8;
        final double fD = 1.225;
        final double fV = -100.0;
        final Environment e = new QuadraticDragEnvironment.BasicBuilder()
                .setGravitationalAcceleration(new Vector2D(0.0, g)).setFluidDensity(fD)
                .setFluidVelocity(new Vector2D(fV, 0.0)).build();
        /* particle build */
        final Particle p = new BasicParticleCreator().createParticle(new Vector2D(WIDTH / 2, 0.0),
                new Vector2D(-50.0, -50.0), e, 20.0, new Sphere(0.06));

        /*
         * coefficient of restitution set 1.0 for purely elastic collision, set 0.0 for
         * purely inelastic collision
         */
        final double cor = 1.0;

        /* graphical representation of the particle */
        final Circle circle = new Circle();
        circle.setCenterX(p.getPosition().getX());
        circle.setCenterY(p.getPosition().getY());
        circle.setRadius(CIRCLE_RADIUS);
        circle.setFill(Color.RED);
        root.getChildren().add(circle);

        /* graphical representation of the polycollider */
        final Polyline polyline = new Polyline();
        final Double[] coord = new Double[2 * points.size()];
        for (int i = 0; i < coord.length; i++) {
            coord[i] = i % 2 == 0 ? points.get(i / 2).getX() : HEIGHT - points.get(i / 2).getY();
        }
        polyline.getPoints().addAll(coord);
        polyline.setStroke(Color.GREEN);
        root.getChildren().add(polyline);

        stage.setScene(scene);
        stage.show();

        final AnimationTimer timer = new AnimationTimer() {

            @Override
            public void handle(final long now) {
                // UPDATE
                final double timeStep = 1.0 / 6.0;

                // COLLISION
                p.update(timeStep);
                if (polycollyder2D.isIntersected(p.getPreviousPosition(), p.getPosition(), p.getVelocity())) {
                    p.collide(polycollyder2D, timeStep, cor);
                }

                // RENDER
                circle.setCenterX(p.getPosition().getX());
                circle.setCenterY(HEIGHT - p.getPosition().getY());
            }
        };

        timer.start();
    }
}
