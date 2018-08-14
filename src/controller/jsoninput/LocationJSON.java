package controller.jsoninput;

import java.util.List;

import model.battlefield.BattlefieldComponent;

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
    List<BattlefieldComponent> getLocationList();

    /**
     * Load all the data from the JSON file.
     * @throws Exception 
     */
    void load() throws Exception;
}
