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
        final Polycollider2D polycollider2D = new Polycollider2DImpl(points);

        /* environment build */
        final double gravitationalAcceleration = -9.8;
        final double fluidDensity = 1.225;
        final double fluidVelocity = -100.0;
        final Environment environment = new QuadraticDragEnvironment.Builder()
                .setGravitationalAcceleration(new Vector2D(0.0, gravitationalAcceleration))
                .setFluidDensity(fluidDensity).setFluidVelocity(new Vector2D(fluidVelocity, 0.0)).build();

        /* particle build */
        final Vector2D position = new Vector2D(WIDTH / 2, 0.0);
        final Vector2D velocity = new Vector2D(0.0, -50.0);
        final Particle particle = new BasicParticleCreator().createParticle(position, velocity, environment, 20.0,
                new Sphere(0.06));

        /*
         * coefficient of restitution set 1.0 for purely elastic collision, set 0.0 for
         * purely inelastic collision
         */
        final double coefficientOfRestitution = 1.0;

        /* graphical representation of the particle */
        final Circle circle = new Circle();
        circle.setCenterX(particle.getPosition().getX());
        circle.setCenterY(particle.getPosition().getY());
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

                final double timeStep = 1.0 / 6.0;
                /* UPDATE */
                particle.update(timeStep);
                /* COLLISION */
                if (polycollider2D.isIntersected(particle.getPreviousPosition(), particle.getPosition(),
                        particle.getVelocity())) {
                    particle.collide(polycollider2D, timeStep, coefficientOfRestitution);
                }
                /* RENDER */
                circle.setCenterX(particle.getPosition().getX());
                circle.setCenterY(HEIGHT - particle.getPosition().getY());
            }
        };

        timer.start();
    }
}
