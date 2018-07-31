package controller.jsoninput;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 * Allows to read and extract JSON informations about Locations and Fluids for
 * the game, it reads the "tank_shape_preset.json".
 *
 * @author Andrea Manoni
 *
 */
public class TankShapeJSONImpl implements TankShapeJSON {

    private static final String FILE_NAME = "res" + File.separator + "JSON" + File.separator + "tank_shape_preset.json";

    private final List<Vector2D> outlinePoints = new ArrayList<>();
    private final List<Vector2D> turretPoints = new ArrayList<>();
    private double explosionRadius;

    /**
     * When initializing the Object via Constructor it automatically extract all the
     * informations from the JSON file.
     */
    public TankShapeJSONImpl() {
        final StringBuilder contentBuilder = new StringBuilder();
        try (Stream<String> stream = Files.lines(Paths.get(FILE_NAME), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s).append("\n"));
        } catch (final IOException e) {
            e.printStackTrace();
        }

        final String str = contentBuilder.toString();
        try {
            final JSONObject myjson = new JSONObject(str);

            final JSONArray outlinePointsJSON = myjson.getJSONArray("outline_points");
            final JSONArray turretPointsJSON = myjson.getJSONArray("turret_points");
            explosionRadius = myjson.getDouble("explosion_radius");

            int size = outlinePointsJSON.length();

            for (int i = 0; i < size; i++) {

                outlinePoints.add(new Vector2D(outlinePointsJSON.getJSONObject(i).getDouble("x"),
                        outlinePointsJSON.getJSONObject(i).getDouble("y")));

            }
            size = turretPointsJSON.length();

            for (int i = 0; i < size; i++) {

                turretPoints.add(new Vector2D(turretPointsJSON.getJSONObject(i).getDouble("x"),
                        turretPointsJSON.getJSONObject(i).getDouble("y")));

            }
        } catch (final JSONException e) {
            e.printStackTrace();
        }
    }

    @Override
    public final List<Vector2D> getOutlinePoints() {
        return Collections.unmodifiableList(outlinePoints);
    }

    @Override
    public final List<Vector2D> getTurretPoints() {
        return Collections.unmodifiableList(turretPoints);
    }

    @Override
    public final double getExplosionRadius() {
        return explosionRadius;
    }

}
