package view.scene;

import java.io.File;
import java.util.List;

import controller.Controller;
import controller.GameStatus;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.shape.Rectangle;
import model.player.Player;
import model.projectile.ProjectileType;

/**
 *
 * @author Andrea Manoni
 *
 */
public class GameController extends AbstractController {

    private SceneMainController mainController;
    @FXML
    private Slider angleSlider;
    @FXML
    private Slider powerSlider;
    @FXML
    private Rectangle rectButtons;
    @FXML
    private Button btnShoot;
    @FXML
    private ComboBox<ProjectileType> comboInventory;
    private ImageView shootButton;
    @FXML
    private Label lblWind;
    private boolean disable = false;
    private int angleValue = 0;
    private int powerValue = 0;
    private static final int STARTINPOWERVALUE = 0;
    private static final int STARTINGANGLEVALUE = 0;
    private static final int MAXPOWERVALUE = 100;
    private static final int MAXANGLEVALUE = 180;
    private static final int MINPOWERVALUE = 0;
    private static final int MINANGLEVALUE = 0;
    private static final int INCREMENT = 1;
    private static final int DECREMENT = -1;

    private Controller controller;

    @Override
    public final void setMainApp(final SceneMainController mainController) {
        this.mainController = mainController;
        angleSlider = (Slider) getNodeNested(mainController, "angleSlider", "paneTot");
        powerSlider = (Slider) getNodeNested(mainController, "powerSlider", "paneTot");
        btnShoot = (Button) getNodeNested(mainController, "btnShoot", "paneTot");
        angleValue = STARTINGANGLEVALUE;
        powerValue = STARTINPOWERVALUE;
        rectButtons = (Rectangle) getNode(mainController, "rectButtons");
        shootButton = (ImageView) getNodeNested(mainController, "shootButton", "paneTot");
        setListener();
        setKeyboardListener();
        setImages();
    }

    private void actionShoot() {
        controller.update(GameStatus.SHOOT_PROJECTILE);
    }

    private void balanceLabelPower() {
        powerSlider.setValue(powerValue);
        ((Label) getNodeNested(mainController, "lblPowerChange", "paneTot"))
                .setText(String.valueOf(getPowerValuePerc()) + "%");
    }

    private void balanceLabelAngle() {
        angleSlider.setValue(angleValue);
        ((Label) getNodeNested(mainController, "lblAngleChange", "paneTot"))
                .setText(String.valueOf(angleValue) + "\u00BA");
    }

    private void changedPowerMouse() {
        powerValue = (int) Math.round(powerSlider.getValue());
        balanceLabelPower();
    }

    private void changedAngleMouse() {
        angleValue = (int) Math.round(angleSlider.getValue());
        balanceLabelAngle();
    }

    /**
     * Controls if the value to the PowerSlider is correct.
     */
    private void changedPower() {
        if (powerValue > MAXPOWERVALUE) {
            powerValue = MAXPOWERVALUE;
        } else if (powerValue < MINPOWERVALUE) {
            powerValue = MINPOWERVALUE;
        }
    }

    /**
     * Controls if the value to the AngleSlider is correct.
     */
    private void changedAngle() {
        if (angleValue > MAXANGLEVALUE) {
            angleValue = MAXANGLEVALUE;
        } else if (angleValue < MINANGLEVALUE) {
            angleValue = MINANGLEVALUE;
        }
    }

    /**
     * Sets the changes to the PowerSlider.
     *
     * @param value
     *            value
     */
    public void changedPowerKey(final double value) {
        powerValue += value;
        changedPower();
        powerSlider.setValue(powerValue);
        ((Label) getNodeNested(mainController, "lblPowerChange", "paneTot"))
                .setText(String.valueOf(getPowerValuePerc() + "%"));
    }

    /**
     * Sets the changes to the AngleSlider.
     *
     * @param value
     *            value
     */
    public void changedAngleKey(final double value) {
        angleValue += value;
        changedAngle();
        angleSlider.setValue(angleValue);
        ((Label) getNodeNested(mainController, "lblAngleChange", "paneTot"))
                .setText(String.valueOf(angleValue) + "\u00BA");
    }

    /**
     *
     * @param controller
     *            controller
     */
    public void setController(final Controller controller) {
        this.controller = controller;
    }

    /**
     *
     * @return angle of turret.
     */
    public int getAngleValue() {
        return angleValue;
    }

    /**
     *
     * @return speed of projectile
     */
    public int getPowerValue() {
        return powerValue;
    }

    /**
     *
     * @return percentage of power
     */
    public int getPowerValuePerc() {
        return (int) Math.round((double) powerValue / MAXPOWERVALUE * 100);
    }

    /**
     *
     * @return inventory selected item
     *
     *
     */
    public ProjectileType getInventoryValue() {
        return comboInventory.getSelectionModel().getSelectedItem();
    }

    /**
     * Set the sliders with the values in input.
     *
     * @param lastShootPower
     *            lstShootPower
     * @param lastAngle
     *            lastAngle
     */
    public void setSliders(final double lastShootPower, final double lastAngle) {
        angleValue = (int) Math.round(lastAngle);
        powerValue = (int) Math.round(lastShootPower);
        balanceLabelAngle();
        balanceLabelPower();
    }

    /**
     * Enables certain nodes.
     */
    public void enableNodes() {
        angleSlider.setDisable(false);
        powerSlider.setDisable(false);
        comboInventory.setDisable(false);
        btnShoot.setDisable(false);
        disable = false;
    }

    /**
     * @param player
     *            player
     *
     * @param fluidVelocity
     *            fluidVelocity
     */
    public void setLabelsTurn(final Player player, final double fluidVelocity) {
        final double currentSpeed = fluidVelocity;
        final double maxspeed = mainController.getMaxFluidSpeed();
        final int speed = maxspeed > 0 ? (int) Math.round(currentSpeed / maxspeed * 100.0) : 0;
        ((Label) getNodeNested(mainController, "lblName", "paneUp")).setText(player.getName());
        ((Label) getNodeNested(mainController, "lblName", "paneUp")).setTextFill(player.getTank().getColor());

        ((Label) getNodeNested(mainController, "lblWind", "paneUp"))
                .setText(String.valueOf(Math.abs(speed) + "% " + (speed < 0 ? "\u25c0" : speed > 0 ? "\u25b6" : "")));
    }

    private void setListener() {

        angleSlider.addEventFilter(MouseEvent.MOUSE_DRAGGED, e -> {
            changedAngleMouse();
            rectButtons.requestFocus();
            controller.update(GameStatus.SET_PROJECTILE_ELEVATION_ANGLE);
        });
        angleSlider.addEventFilter(MouseEvent.MOUSE_CLICKED, e -> {
            changedAngleMouse();
            rectButtons.requestFocus();
            controller.update(GameStatus.SET_PROJECTILE_ELEVATION_ANGLE);
        });
        powerSlider.addEventFilter(MouseEvent.MOUSE_DRAGGED, e -> {
            changedPowerMouse();
            rectButtons.requestFocus();
        });
        powerSlider.addEventFilter(MouseEvent.MOUSE_CLICKED, e -> {
            changedPowerMouse();
            rectButtons.requestFocus();
        });
        btnShoot.addEventFilter(MouseEvent.MOUSE_CLICKED, e -> actionShoot());
        btnShoot.addEventFilter(MouseEvent.MOUSE_ENTERED,
                e -> shootButton.setImage(new Image(File.separator + "game_fire_on.png")));
        btnShoot.addEventFilter(MouseEvent.MOUSE_EXITED,
                e -> shootButton.setImage(new Image(File.separator + "game_fire_off.png")));
    }

    private void setKeyboardListener() {
        mainController.getPrimaryStage().addEventFilter(KeyEvent.KEY_PRESSED, e -> {
            if ((mainController.getSceneOn().equals("Game.fxml") || mainController.getSceneOn().equals("Demo.fxml"))
                    && !disable) {
                switch (e.getCode()) {
                case DOWN:
                    powerSlider.requestFocus();
                    changedPowerKey(DECREMENT);
                    changedPower();
                    break;
                case UP:
                    powerSlider.requestFocus();
                    changedPowerKey(INCREMENT);
                    changedPower();
                    break;
                case LEFT:
                    angleSlider.requestFocus();
                    changedAngleKey(INCREMENT);
                    controller.update(GameStatus.SET_PROJECTILE_ELEVATION_ANGLE);
                    break;
                case RIGHT:
                    angleSlider.requestFocus();
                    changedAngleKey(DECREMENT);
                    controller.update(GameStatus.SET_PROJECTILE_ELEVATION_ANGLE);
                    break;
                case SPACE:
                    btnShoot.requestFocus();
                    actionShoot();
                    break;
                default:
                    break;
                }
            }
        });
    }

    private void setImages() {
        shootButton.setImage(new Image(File.separator + "game_fire_off.png"));
    }

    /**
     * Sets the comboInventory every turn for the selected player.
     *
     * @param inventory
     *            inventory
     */
    public void setComboInventory(final List<ProjectileType> inventory) {
        comboInventory.setItems(FXCollections.observableArrayList(inventory));
        comboInventory.getSelectionModel().select(0);
        comboInventory.setOnAction(e -> {
            if (!comboInventory.isDisable()) {
                rectButtons.requestFocus();
            }
        });
    }

    /**
     * Sets comboInventory every turn.
     *
     * @param projectile
     *            projectile
     */
    public void setInventoryNewTurn(final ProjectileType projectile) {
        comboInventory.getSelectionModel().select(projectile);
    }

}
