package controller.jsoninput;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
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

//    private static final String FILE_NAME = "res" + File.separator + "JSON" + File.separator + "tank_shape_preset.json";
    private final InputStream inputStream = getClass().getResourceAsStream("/tank_shape_preset.json");
    
    private final List<Vector2D> outlinePoints = new ArrayList<>();
    private final List<Vector2D> turretPoints = new ArrayList<>();
    private double explosionRadius;
    private boolean loadDone;

    @Override
    public final List<Vector2D> getOutlinePoints() throws IllegalStateException {
        if (loadDone) {
            return Collections.unmodifiableList(outlinePoints);
        } else {
            throw new IllegalStateException();
        }
    }

    @Override
    public final List<Vector2D> getTurretPoints() throws IllegalStateException {
        return Collections.unmodifiableList(turretPoints);
    }

    @Override
    public final double getExplosionRadius() throws IllegalStateException {
        return explosionRadius;
    }

    @Override
    public final void load() {
        final StringBuilder contentBuilder = new StringBuilder();
//        try (Stream<String> stream = Files.lines(Paths.get(FILE_NAME), StandardCharsets.UTF_8)) {
//            stream.forEach(s -> contentBuilder.append(s).append("\n"));
//        } catch (final IOException e) {
//            e.printStackTrace();
//        }
        final BufferedReader br = new BufferedReader(new InputStreamReader(inputStream));

        String line;
        try {
            while ((line = br.readLine()) != null) { // while loop begins here
                contentBuilder.append(line);
            }
        } catch (IOException e1) {

            e1.printStackTrace();
        }

        final String str = contentBuilder.toString();
        try {
            final JSONObject myjson = new JSONObject(str);

            final JSONArray outlinePointsJSON = myjson.getJSONArray("outlinePoints");
            final JSONArray turretPointsJSON = myjson.getJSONArray("turretPoints");
            explosionRadius = myjson.getDouble("explosionRadius");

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
        loadDone = true;
    }

}
