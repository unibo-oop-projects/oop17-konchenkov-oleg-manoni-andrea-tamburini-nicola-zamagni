package model.location;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

import model.fluid.FluidImpl;

/**
 *
 * @author Andrea Manoni
 *
 */
public class LocationImpl implements EnvironmentComponent {
    private final String name;
    private final Vector2D gravity;
    private final int width;
    private final int heigth;
    private final int wavelength;
    private final List<EnvironmentComponent> fluids = new ArrayList<>();

    /**
     * Constructor.
     *
     * @param name
     *            name
     * @param gravity
     *            gravity
     * @param fluids
     *            fluids
     * @param width
     *            width
     * @param heigth
     *            heigth
     * @param wavelength
     *            wavelength
     */
    public LocationImpl(final String name, final Vector2D gravity, final int width, final int heigth,
            final int wavelength, final List<FluidImpl> fluids) {
        this.name = name;
        this.gravity = gravity;
        this.width = width;
        this.heigth = heigth;
        this.wavelength = wavelength;
        this.fluids.addAll(fluids);

    }

    @Override
    public final String getName() {
        return name;
    }

    /**
     * Gets gravity of the location.
     *
     * @return gravity
     */
    public final Vector2D getGravity() {
        return gravity;
    }

    /**
     *
     * @return width
     */
    public int getWidth() {
        return width;
    }

    /**
     *
     * @return heigth
     */
    public int getHeigth() {
        return heigth;
    }

    /**
     *
     * @return wavelength
     */
    public int getWavelength() {
        return wavelength;
    }

    @Override
    public final List<EnvironmentComponent> getChild() {
        return Collections.unmodifiableList(fluids);
    }

}
