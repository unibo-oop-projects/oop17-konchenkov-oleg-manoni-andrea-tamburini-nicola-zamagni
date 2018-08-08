package demo.projectile;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import model.physics.collider.Polycollider2D;
import model.physics.collider.Polycollider2DImpl;
import model.physics.particle.environment.Environment;
import model.physics.particle.environment.QuadraticDragEnvironment;
import model.projectile.Projectile;
import model.projectile.ProjectileCreatorImpl;
import model.projectile.ProjectileType;

/**
 *
 * A simple Graphical demo to see projectile in motion.
 *
 * @author Nicola Zamagni
 *
 */
public final class DemoProjectile extends Application {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;

    private static final double CIRCLE_RADIUS = 4;

    private Projectile projectile;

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
        final List<Vector2D> points = Arrays.asList(new Vector2D[] { new Vector2D(0.0, 0.0), new Vector2D(WIDTH, 0.0),
                new Vector2D(WIDTH, HEIGHT), new Vector2D(0.0, HEIGHT), new Vector2D(0.0, 0.0) });
        final Polycollider2D polycollider2D = new Polycollider2DImpl(points);

        /* environment build */
        final double gravitationalAcceleration = -9.8;
        final double fluidDensity = 1.225;
        final double fluidVelocity = -100.0;
        final Environment environment = new QuadraticDragEnvironment.Builder()
                .setGravitationalAcceleration(new Vector2D(0.0, gravitationalAcceleration))
                .setFluidDensity(fluidDensity).setFluidVelocity(new Vector2D(fluidVelocity, 0.0)).build();

        /* projectile build */
        final Vector2D position = new Vector2D(0.0, 0.0);
        final Vector2D velocity = new Vector2D(50.0, 50.0);
        final List<ProjectileType> projectileTypeList = new ArrayList<>(
                Arrays.asList(ProjectileType.EXPLOSIVE, ProjectileType.BOUNCY, ProjectileType.FRAG,
                        ProjectileType.CLUSTER_EXPLOSIVE, ProjectileType.CLUSTER_BOUNCY,
                        ProjectileType.CLUSTER_CLUSTER_EXPLOSIVE, ProjectileType.CLUSTER_CLUSTER_BOUNCY));
        final List<Color> colorList = new ArrayList<>(Arrays.asList(Color.RED, Color.GREEN, Color.BLUE, Color.CYAN,
                Color.MAGENTA, Color.YELLOW, Color.GREY));
        projectile = new ProjectileCreatorImpl().createProjectile(projectileTypeList.get(0), position, velocity,
                environment);

        /*
         * coefficient of restitution set 1.0 for purely elastic collision, set 0.0 for
         * purely inelastic collision
         */
        final double coefficientOfRestitution = 1.0;

        /* graphical representation of the projectile */
        final List<Circle> circleList = new ArrayList<>();

        stage.setScene(scene);
        stage.show();

        final AnimationTimer timer = new AnimationTimer() {

            private int counter;

            @Override
            public void handle(final long now) {

                final double timeStep = 1.0 / 6.0;
                /* UPDATE */
                projectile.update(timeStep);
                /* COLLISION */
                if (projectile.checkAnyFragmentCollision(polycollider2D)) {
                    projectile.collide(polycollider2D, timeStep, coefficientOfRestitution);
                }
                /* RENDER */
                if (projectile.getNumberOfFragments() > circleList.size()) {
                    root.getChildren().clear();
                    circleList.clear();
                    IntStream.range(0, projectile.getNumberOfFragments()).forEach(i -> {
                        final Circle circle = new Circle();
                        circle.setCenterX(projectile.getPosition().get(i).getX());
                        circle.setCenterY(HEIGHT - projectile.getPosition().get(i).getY());
                        circle.setRadius(CIRCLE_RADIUS);
                        circle.setFill(colorList.get(counter));
                        root.getChildren().add(circle);
                        circleList.add(circle);
                    });
                }
                IntStream.range(0, circleList.size()).forEach(i -> {
                    circleList.get(i).setCenterX(projectile.getPosition().get(i).getX());
                    circleList.get(i).setCenterY(HEIGHT - projectile.getPosition().get(i).getY());
                });
                /* Cycle ProjectileTypes */
                if (projectile.isStationary()) {
                    root.getChildren().clear();
                    circleList.clear();
                    counter = (counter + 1) % projectileTypeList.size();
                    projectile = new ProjectileCreatorImpl().createProjectile(projectileTypeList.get(counter), position,
                            velocity, environment);
                }
            }
        };

        timer.start();
    }
}
