package model.collidable.tank.color;


public class TankColorImpl implements TankColor {

    private static final int MAXRGB = 255;
    private final int red;
    private final int green;
    private final int blue;
    private final double opacity;

    public TankColorImpl(final int red, final int green, final int blue, final double opacity) {
        if (red < 0 || red > MAXRGB) {
            throw new IllegalArgumentException();
        }
        if (green < 0 || green > MAXRGB) {
            throw new IllegalArgumentException();
        }
        if (blue < 0 || blue > MAXRGB) {
            throw new IllegalArgumentException();
        }
        if (opacity < 0.0 || opacity > 1.0) {
            System.out.println(opacity);
            throw new IllegalArgumentException();
        }

        this.red = red;
        this.green =  green;
        this.blue =  blue;
        this.opacity =  opacity;
    }

    @Override
    public int getRed() {
        return this.red;
    }

    @Override
    public int getGreen() {
       return this.green;
    }

    @Override
    public int getBlue() {
        return this.blue;
    }

    @Override
    public double getOpacity() {
        return this.opacity;
    }

}
