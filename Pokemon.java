package indy;

import indy.enums_and_constants.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

/**
 * The Pokemon class handles all pokemon that are present in the game. This involves managing health, stats,
 * getting names, and the images themselves.
 */
public class Pokemon {

    // instance variables
    private ImageView monImage;
    private HealthBar health;
    private StatusEffect status;
    private Moves[] moves;
    private double[] stats;
    private final int[] maxPP;
    private Mons monName;
    private Types type1, type2;

    /**
     * The constructor for the Pokemon class. It sets the pokemon's stats, its name, and puts it into the game.
     *
     * @param pane the battle pane
     * @param isPlayers true if it's the player's pokemon; otherwise false
     * @param mon the pokemon that this pokemon will be (taken from the Enum)
     * @param isLead true if it's the lead pokemon; otherwise, false
     */
    public Pokemon(Pane pane, boolean isPlayers, Mons mon, boolean isLead){
        this.monName = mon;
        this.moves = mon.getMoves();
        this.stats = new double[9];
        this.maxPP = new int[]{(int) mon.getStats()[5], (int) mon.getStats()[6],
                (int) mon.getStats()[7], (int) mon.getStats()[8]};
        this.copyStats(true);

        this.type1 = this.monName.getType1();
        this.type2 = this.monName.getType2();

        if(isPlayers)
            this.createImage(pane, mon.getImage(isPlayers), Constants.PLAYER_MON_X, Constants.PLAYER_MON_Y);
        else
            this.createImage(pane, mon.getImage(isPlayers), Constants.OPP_MON_X, Constants.OPP_MON_Y);
        this.health = new HealthBar(isPlayers, pane, mon);
        if(!isLead){ // if it's not the lead, it hides the pokemon
            this.hide();
        }
    }

    /**
     * Gets the maximum PP for the moves
     *
     * @return an array contianing the maximum PP for the moves
     */
    public int[] getMaxPP(){
        return this.maxPP;
    }

    /**
     * Hides the pokemon from view (including its health)
     */
    public void hide(){
        this.monImage.setVisible(false);
        this.health.hide();
    }

    /**
     * Makes the pokemon visible (including its health)
     */
    public void makeVisible(){
        this.monImage.setVisible(true);
        this.health.makeVisibile();
    }

    /**
     * Deletes the pokemon from the game graphically
     *
     * @param pane the pane that it's being deleted from
     */
    public void delete(Pane pane){
        pane.getChildren().remove(this.monImage);
        this.health.delete(pane);
    }

    /**
     * Gets the name of the pokemon
     *
     * @return an name enum that represents the pokemon
     */
    public Mons getMonName(){
        return this.monName;
    }

    /**
     * Mutator method that sets the name color of the pokemon (red for burn, yellow for para)
     *
     * @param color the new color of the name
     */
    public void setNameColor(Color color){
        this.health.setStatusColor(color);
    }

    /**
     * Gets the primary type of the pokemon
     *
     * @return the primary type of the pokemon
     */
    public Types getType1(){
        return this.type1;
    }

    /**
     * Gets the secondary type of the pokemon
     *
     * @return the secondary type of the pokemon
     */
    public Types getType2() {
        return this.type2;
    }

    /**
     * Sets the attack of the pokemon to a new attack (with a hard limit of 50% of original)
     *
     * @param atk the new attack being set
     */
    public void setAttack(double atk){
        if(this.stats[1] > this.monName.getStats()[1] * 0.5)
            this.stats[1] = atk;
    }

    /**
     * Sets the defense of the pokemon to a new defense (with a hard limit of 50% of original)
     *
     * @param def the new defense being set
     */
    public void setDefense(double def){
        if(this.stats[2] > this.monName.getStats()[2] * 0.5)
            this.stats[2] = def;
    }

    /**
     * Sets the speed of the pokemon to a new speed (with a hard limit of 50% of original)
     *
     * @param spd the new speed being set
     */
    public void setSpeed(double spd){
        if(this.stats[3] > this.monName.getStats()[2] * 0.5)
            this.stats[3] = spd;
    }

    /**
     * Sets the accuracy of the pokemon to a new accuracy (with a hard limit of 50% of original)
     *
     * @param acc the new speed being set
     */
    public void setAccuracy(double acc){
        if(this.stats[4] > this.monName.getStats()[4] * 0.5)
            this.stats[4] = acc;
    }

    /**
     * Copies the original base stats into this pokemon's stats.
     *
     * @param includeHealthAndPP true if we want to copy the health stat and PP too; otherwise, false
     */
    public void copyStats(boolean includeHealthAndPP){
        int i = 0;
        if(!includeHealthAndPP)
            i = 1;
        while(i < 5){
            double stat = this.monName.getStats()[i];
            this.stats[i] = stat;
            i++;
        }
        if(includeHealthAndPP){
            while(i < 9){
                double stat = this.monName.getStats()[i];
                this.stats[i] = stat;
                i++;
            }
        }
    }


    /**
     * Resets all the stats, status conditions, and the health logically and visually
     */
    public void resetStatsAndHealth(){
        this.copyStats(true);
        this.health.setFullHealth(this.monName);
        this.status = null;
    }

    /**
     * Gets the moves that this pokemon has
     *
     * @return the moves that this pokemon has
     */
    public Moves[] getMoves(){
        return this.moves;
    }

    /**
     * Checks if a pokemon is in the game graphically (looks at pane)
     *
     * @param pane the pane that the method checks
     * @return true if the pokemon is in the game; otherwise, false
     */
    public boolean isInGame(Pane pane){
        return pane.getChildren().contains(this.monImage) && this.health.isInGame(pane);
    }

    /**
     * Adds the pokemon to the game graphically (the image and the health)
     *
     * @param pane the pane that the pokemon is being added to
     */
    public void addToGame(Pane pane){
        pane.getChildren().add(this.monImage);
        this.health.addToGame(pane);
    }

    /**
     * Creates the image of the pokemon and puts it in the game graphically
     *
     * @param pane the pane that we're putting the image in
     * @param image the image that we're putting into the game
     * @param x the x coordinate of the image
     * @param y the y coordinate of the image
     */
    private void createImage(Pane pane, Image image, int x, int y){
        this.monImage = new ImageView(image);

        this.monImage.setX(x);
        this.monImage.setY(y);

        this.monImage.setPreserveRatio(true);
        pane.getChildren().add(this.monImage);
    }

    /**
     * Updates the HP of the pokemon logically and graphically.
     *
     * @param changeInHP the change in HP that's taking place
     */
    public void updateHP(double changeInHP){
        this.health.setHP(changeInHP);
        this.stats[0] += changeInHP;
    }

    /**
     * Sets the status of the pokemon to something new
     *
     * @param newStatus the new status of the pokemon
     */
    public void setStatus(StatusEffect newStatus){
        this.status = newStatus;
    }

    /**
     * Gets the stats of the pokemon
     *
     * @return the stats of the pokemon
     */
    public double[] getStats(){
        return this.stats;
    }

    /**
     * Gets the max HP of the pokemon
     *
     * @return the maxHP of the pokemon
     */
    public double getMaxHP(){
        return this.health.getHPMax();
    }

    /**
     * Gets the current HP of the pokemon
     *
     * @return the current HP of the pokemon
     */
    public double getHP(){
        return this.stats[0];
    }

    /**
     * Gets the current status effect of the pokemon
     *
     * @return the curretn status effect of the pokemon
     */
    public StatusEffect getStatus(){
        return this.status;
    }
}
