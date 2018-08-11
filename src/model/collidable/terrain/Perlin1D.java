package model.collidable.terrain;

/**
 * Perlin noise 1D.
 * 
 * @author Nicola Tamburini
 *
 */
public interface Perlin1D {

    /**
     *
     * @param x
     *            abscissa
     * @return ordinate
     */
    double noise(double x);
}
