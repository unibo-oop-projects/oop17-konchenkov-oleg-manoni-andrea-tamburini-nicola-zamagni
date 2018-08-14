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

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import model.resolution.Resolution;
import model.resolution.ResolutionImpl;

/**
 * Allows to read and extract JSON informations about Resolutions for the game,
 * it reads the "resolution_preset.json".
 *
 * @author Andrea Manoni
 *
 */
public class ResolutionsJSONImpl implements ResolutionsJSON {
//    private final String fileName = "res" + File.separator + "JSON" + File.separator + "resolution_preset.json";
    private final InputStream inputStream = getClass().getResourceAsStream("/resolution_preset.json");
    
    private final List<Resolution> resolutionList = new ArrayList<>();
    private boolean loadDone;

    @Override
    public final List<Resolution> getResolutionList() {
        if (loadDone) {
            return Collections.unmodifiableList(resolutionList);
        } else {
            throw new IllegalStateException();
        }
    }

    @Override
    public final void load() {
        final StringBuilder contentBuilder = new StringBuilder();
//        try (Stream<String> stream = Files.lines(Paths.get(fileName), StandardCharsets.UTF_8)) {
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

            final JSONArray resolutionArray = myjson.getJSONArray("resolutions");

            final int size = resolutionArray.length();
            for (int i = 0; i < size; i++) {
                final JSONObject item = resolutionArray.getJSONObject(i);
                resolutionList
                        .add(new ResolutionImpl(item.getString("name"), item.getDouble("x"), item.getDouble("y")));

            }

        } catch (final JSONException e) {
            e.printStackTrace();
        }
        loadDone = true;
    }

}
