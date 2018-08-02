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

import javafx.scene.paint.Color;
import model.fluid.FluidImpl;
import model.location.EnvironmentComponent;
import model.location.LocationImpl;

/**
 * Allows to read and extract JSON informations about Locations and Fluids for
 * the game, it reads the "environment_preset.json".
 *
 * @author Andrea Manoni
 *
 */
public class LocationJSONImpl implements LocationJSON {

    private final String fileName = "res" + File.separator + "JSON" + File.separator + "location_preset.json";
    private final List<EnvironmentComponent> locationList = new ArrayList<>();

    /**
     * When initializing the Object via Constructor it automatically extract all the
     * informations from the JSON file.
     */
    public LocationJSONImpl() {

        final StringBuilder contentBuilder = new StringBuilder();
        try (Stream<String> stream = Files.lines(Paths.get(fileName), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s).append("\n"));
        } catch (final IOException e) {
            e.printStackTrace();
        }

        final String str = contentBuilder.toString();

        try {
            final JSONObject myjson = new JSONObject(str);

            final JSONArray locations = myjson.getJSONArray("locations");
            final JSONArray fluids = new JSONArray();

            final int size = locations.length();

            for (int i = 0; i < size; i++) {
                fluids.put(locations.getJSONObject(i).getJSONArray("fluids"));
                final JSONArray fluidSearch = fluids.getJSONArray(i);
                final List<FluidImpl> fluidList = new ArrayList<>();
                Color terrainColor = null;

                for (int j = 0; j < fluidSearch.length(); j++) {
                    switch (fluidSearch.getJSONObject(j).getString("name")) {
                    case "Air":
                        terrainColor = Color.FORESTGREEN;
                        break;
                    case "Water":
                        terrainColor = Color.SANDYBROWN;
                        break;
                    case "None":
                        terrainColor = Color.GRAY;
                        break;
                    case "CO2":
                        terrainColor = Color.DARKRED;
                        break;

                    default:
                        break;
                    }
                    fluidList.add(new FluidImpl(fluidSearch.getJSONObject(j).getString("name"),
                            fluidSearch.getJSONObject(j).getDouble("density"), terrainColor,
                            fluidSearch.getJSONObject(j).getDouble("maxfluidspeed"),
                            fluidSearch.getJSONObject(j).getInt("maxprojectileinitialspeed"),
                            fluidSearch.getJSONObject(j).getString("backgroundImage")));
                }
                locationList.add(new LocationImpl(locations.getJSONObject(i).getString("name"),
                        new Vector2D(0, -locations.getJSONObject(i).getDouble("surfaceGravity")),
                        locations.getJSONObject(i).getInt("battlefieldwidth"),
                        locations.getJSONObject(i).getInt("battlefieldheight"),
                        locations.getJSONObject(i).getInt("battlefieldwavelength"), Collections.unmodifiableList(fluidList)));

            }
        } catch (final JSONException e) {
            e.printStackTrace();
        }
    }

    @Override
    public final List<EnvironmentComponent> getLocationList() {
        return Collections.unmodifiableList(locationList);
    }

}
