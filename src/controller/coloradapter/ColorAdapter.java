package controller.coloradapter;

import javafx.scene.paint.Color;
import model.collidable.tank.color.TankColor;
import model.collidable.tank.color.TankColorImpl;

public class ColorAdapter extends TankColorImpl {

    private static final int MAXRGB = 255;

    private final Color fxColor;
    private final TankColor tankColor;

    public ColorAdapter(final int red, final int green, final int blue, final double opacity) {
        super(red, green, blue, opacity);
        fxColor = Color.rgb(red, green, blue, opacity);
        tankColor = new TankColorImpl(red, green, blue, opacity);
    }

    public ColorAdapter(final Color color) {
        this(getRGB(color.getRed()), getRGB(color.getGreen()), getRGB(color.getBlue()), color.getOpacity());
    }

    public ColorAdapter(final TankColor color) {
        this(color.getRed(), color.getGreen(), color.getBlue(), color.getOpacity());
    }

    public Color getFxColor() {
        return fxColor;
    }

    public TankColor getTankColor() {
        return tankColor;
    }

    private static int getRGB(final double d) {
        return (int) Math.round(d * MAXRGB);
    }
}
