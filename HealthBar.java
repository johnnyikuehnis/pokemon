package indy;

import indy.enums_and_constants.Constants;
import indy.enums_and_constants.Mons;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;

/**
 * The HealthBar class handles the health bars of a pokemon. This involves updating the color and width of the
 * rectangle to represent the health decreasing or increasing, and creating a name label for the pokemon's name.
 */
public class HealthBar {
    // instance variables
    private Rectangle healthBar, nameBar;
    private double numHP;
    private final double HPMax;
    private Label name;

    /**
     * Constructor for the HeatlhBar class. It sets up all the instance variables and bars.
     *
     * @param isPlayers true if the bar belongs to a player's pokemon; otherwise, false
     * @param pane the pane that we're adding the healthbar to
     * @param mon the pokemon that this bar corresponds to
     */
    public HealthBar(boolean isPlayers, Pane pane, Mons mon){
        this.setUpHealthBar(isPlayers, pane);
        this.setUpNameBars(isPlayers, pane, mon.toString());
        this.numHP = mon.getStats()[0];
        this.HPMax = mon.getStats()[0];
    }

    /**
     * Sets up the name bars. This involves making a new rectangle that goes right above the health bars and
     * putting the pokemon's name into it.
     *
     * @param isPlayers true if its the player's pokemon; otherwise, false
     * @param pane the pane that we're adding the pokemon to
     * @param monName the name of the pokemon
     */
    private void setUpNameBars(Boolean isPlayers, Pane pane, String monName){
        this.nameBar = new Rectangle(); // the background of the label
        this.nameBar.setFill(Constants.BAR_COLOR);
        this.name = new Label(monName); // the name label
        this.name.setFont(new Font(Constants.FONT, Constants.MOVE_SIZE));
        this.name.setTextFill(Constants.MOVE_COLOR);
        this.nameBar.setWidth(Constants.NAME_LABEL_WIDTH_CONSTANT * monName.length());
        this.nameBar.setHeight(Constants.NAME_BAR_HEIGHT);
        pane.getChildren().addAll(this.nameBar, this.name);
        if(isPlayers){
            this.nameBar.setX(Constants.NAME_BAR_PLAYER_X);
            this.nameBar.setY(Constants.NAME_BAR_PLAYER_Y);
            this.name.setLayoutX(Constants.NAME_BAR_PLAYER_X + Constants.NAME_LABEL_X_OFFSET);
            this.name.setLayoutY(Constants.NAME_BAR_PLAYER_Y + Constants.NAME_LABEL_Y_OFFSET);
        }
        else{
            this.nameBar.setX(Constants.NAME_BAR_OPP_X);
            this.nameBar.setY(Constants.NAME_BAR_OPP_Y);
            this.name.setLayoutX(Constants.NAME_BAR_OPP_X + Constants.NAME_LABEL_X_OFFSET);
            this.name.setLayoutY(Constants.NAME_BAR_OPP_Y + Constants.NAME_LABEL_Y_OFFSET);
        }
        this.nameBar.setStroke(Constants.LABEL_BORDER_COLOR);
        this.nameBar.setStrokeWidth(Constants.LABEL_BORDER_WIDTH);
    }

    /**
     * Sets the name of the pokemon to a different color to show status:
     * Yellow for paralysis
     * Red for burn
     *
     * @param statusColor the new color of the name label
     */
    public void setStatusColor(Color statusColor){
        this.name.setTextFill(statusColor);
    }


    /**
     * Deletes the health bars from the pane and game entirely.
     *
     * @param pane the pane that we're removing the bars from.
     */
    public void delete(Pane pane){
        pane.getChildren().removeAll(this.healthBar, this.nameBar, this.name);
    }

    /**
     * Hides the health bar and name bar by setting their visibility to false
     */
    public void hide(){
        this.healthBar.setVisible(false);
        this.name.setVisible(false);
        this.nameBar.setVisible(false);
    }

    /**
     * Makes the bars visible by making their visibility true
     */
    public void makeVisibile(){
        this.healthBar.setVisible(true);
        this.name.setVisible(true);
        this.nameBar.setVisible(true);
    }

    /**
     * Sets the health bar's health to full. This also involves making the stat for the health full again.
     * @param mon
     */
    public void setFullHealth(Mons mon){
        this.healthBar.setWidth(Constants.BAR_WIDTH - 50);
        this.healthBar.setFill(Constants.HEALTH_COLOR_FULL);
        this.numHP = mon.getStats()[0];
        this.name.setTextFill(Constants.MOVE_COLOR);
    }

    /**
     * Sets up the main health bar. Adds it to the game graphically and sets the position to the right spot.
     *
     * @param isPlayers true if the corresponding pokemon is the player's; othrwise, false
     * @param pane the pane that we're adding the health bar to
     */
    private void setUpHealthBar(boolean isPlayers, Pane pane){
        this.healthBar = new Rectangle(Constants.HEALTH_BAR_WIDTH, Constants.HEALTH_BAR_HEIGHT);
        this.healthBar.setFill(Constants.HEALTH_COLOR_FULL);
        pane.getChildren().addAll(this.healthBar);
        if(isPlayers){
            this.healthBar.setX(Constants.PLAYER_BAR_X + Constants.HEALTH_X_OFFSET);
            this.healthBar.setY(Constants.PLAYER_BAR_Y + 0.5);
        }
        else{
            this.healthBar.setX(Constants.OPP_BAR_X + Constants.HEALTH_X_OFFSET);
            this.healthBar.setY(Constants.OPP_BAR_Y + 0.5);
        }
        this.healthBar.setStroke(Constants.LABEL_BORDER_COLOR);
        this.healthBar.setStrokeWidth(Constants.LABEL_BORDER_WIDTH);
    }

    /**
     * Sets the HP to a new value. This involves making the width of the bar different (so that it corresponds to
     * the change) and changing the color if it's below 50% or 20% of the health.
     *
     * @param changeInHP the change in the HP of the pokemon
     */
    public void setHP(double changeInHP){
        this.numHP += changeInHP;
        this.healthBar.setWidth(this.healthBar.getWidth() +
                Constants.HEALTH_BAR_WIDTH * (changeInHP / this.HPMax));
        if(this.numHP <= this.HPMax * 0.2){
            this.healthBar.setFill(Constants.HEALTH_COLOR_LOW);
        }
        else if(this.numHP <= this.HPMax * 0.5){
            this.healthBar.setFill(Constants.HEALTH_COLOR_HALF);
        }
    }

    /**
     * Gets the maximum HP of the pokemon.
     *
     * @return the maximum HP of the pokemon
     */
    public double getHPMax(){
        return this.HPMax;
    }

    /**
     * Determines if the health bar is still in the game graphically
     *
     * @param pane the pane that may or may not contain the health bar
     *
     * @return true if the game contains this health bar; otherwise, false
     */
    public boolean isInGame(Pane pane){
        return pane.getChildren().contains(this.healthBar) && pane.getChildren().contains(this.nameBar) &&
        pane.getChildren().contains(this.name);
    }

    /**
     * Adds the elements of the health bar to the game graphically.
     *
     * @param pane the pane that the health bar is adding itself to.
     */
    public void addToGame(Pane pane){
        pane.getChildren().addAll(this.healthBar, this.nameBar, this.name);
    }
}
