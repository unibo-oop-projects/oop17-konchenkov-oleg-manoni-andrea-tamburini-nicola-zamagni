package model.battlefield;

import java.util.List;

/**
 * Represent a component of the Environment.
 *
 * @author Andrea Manoni
 *
 */
public interface BattlefieldComponent {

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
    List<BattlefieldComponent> getChild();

}
