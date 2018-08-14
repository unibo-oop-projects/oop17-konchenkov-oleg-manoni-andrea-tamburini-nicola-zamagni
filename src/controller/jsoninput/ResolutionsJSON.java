package controller.jsoninput;

import java.util.List;

import model.resolution.Resolution;

/**
 * Interface for the class ResolutionsJSONImpl.
 *
 * @author Andrea Manoni
 *
 */
public interface ResolutionsJSON {

    /**
     * Return an unmodifiable list of Resolution extracted from the JSON file.
     *
     * @return locationList
     */
    List<Resolution> getResolutionList();

    /**
     * Load all the data from the JSON file.
     * @throws Exception 
     */
    void load() throws Exception;
}
