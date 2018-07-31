package controller.jsoninput;

import java.util.List;

import model.location.EnvironmentComponent;

/**
 * Interface for the class LocationJSONImpl.
 *
 * @author Andrea Manoni
 *
 */
public interface LocationJSON {

    /**
     * Return an unmodifiable list of Location extracted from the JSON file.
     *
     * @return locationList
     */
    List<EnvironmentComponent> getLocationList();
}
