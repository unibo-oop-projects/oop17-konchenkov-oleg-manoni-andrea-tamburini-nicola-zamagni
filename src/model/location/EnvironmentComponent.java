package model.location;

import java.util.List;

/**
 * Represent a component of the Environment.
 *
 * @author Andrea Manoni
 *
 */
public interface EnvironmentComponent {

    /**
     * This component name.
     *
     * @return name
     */
    String getName();

    /**
     * This component childs.
     *
     * @return childs
     */
    List<EnvironmentComponent> getChild();

}
