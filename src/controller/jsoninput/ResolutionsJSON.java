package controller.jsoninput;

import java.util.List;

import model.resolution.ResolutionImpl;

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
    List<ResolutionImpl> getResolutionList();
}
