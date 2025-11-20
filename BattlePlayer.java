package indy;

import indy.enums_and_constants.Constants;
import indy.enums_and_constants.Mons;
import indy.enums_and_constants.Moves;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/**
 * The player method for the battle portion of the game. It's in charge of all moves being used,
 * the health of both the pokemon, all damage calculations, switching, and the opposing trainer AI. Pretty much
 * everything that takes place in the battle portion of the game is controlled here.
 */
public class BattlePlayer {
    // instance variables
    private Queue<Pokemon> playerMons, enemyMons, deadCell;
    private Polygon selector;
    private Pane gamePane;
    private BattleUI UI;
    private Rectangle baseBarPlayer, baseBarEnemy;
    private Label playerHP, enemyHP;

    /**
     * Constructor for the BattlePlayer. It creates a new background, a queue for the player's pokemon, the enemy's
     * pokemon, and a dead cell to hold dead pokemon, a new battle UI for the player, and a selector to select moves.
     * @param pane
     */
    public BattlePlayer(Pane pane){

        this.setUpBackground(pane);
        this.playerMons = new LinkedList<>();
        this.setUpBaseBars(pane);
        this.playerMons.add(new Pokemon(pane, true, Mons.PIKACHU, true));
        this.playerMons.add(new Pokemon(pane, true, Mons.WOOPER, false));
        this.playerMons.add(new Pokemon(pane, true, Mons.TANGELA, false));
        this.UI = new BattleUI(pane, this.playerMons.peek());
        this.enemyMons = new LinkedList<>();
        this.deadCell = new LinkedList<>();

        this.setUpSelector(pane);
        this.gamePane = pane;

    }

    /**
     * Sets up the base bars for the player's pokemon and the enemy's pokemon. This is just comprised of a few
     * background rectangles and a couple labels that just say HP.
     *
     * @param pane the pane of the game
     */
    private void setUpBaseBars(Pane pane){
        this.baseBarPlayer = new Rectangle(Constants.BAR_WIDTH, Constants.BAR_HEIGHT);
        this.baseBarPlayer.setFill(Constants.BAR_COLOR);

        this.playerHP = new Label("HP:");
        this.playerHP.setFont(new Font(Constants.FONT, Constants.MOVE_SIZE));
        this.playerHP.setTextFill(Constants.MOVE_COLOR);

        this.baseBarEnemy = new Rectangle(Constants.BAR_WIDTH, Constants.BAR_HEIGHT);
        this.baseBarEnemy.setFill(Constants.BAR_COLOR);

        this.enemyHP = new Label("HP:");
        this.enemyHP.setFont(new Font(Constants.FONT, Constants.MOVE_SIZE));
        this.enemyHP.setTextFill(Constants.MOVE_COLOR);


        pane.getChildren().addAll(this.baseBarPlayer, this.baseBarEnemy, this.playerHP, this.enemyHP);

        // player's bar
        this.baseBarPlayer.setX(Constants.PLAYER_BAR_X);
        this.baseBarPlayer.setY(Constants.PLAYER_BAR_Y);

        this.playerHP.setLayoutX(Constants.PLAYER_BAR_X + Constants.HP_LABEL_X_OFFSET);
        this.playerHP.setLayoutY(Constants.PLAYER_BAR_Y + Constants.HP_LABEL_Y_OFFSET);

        // enemy's bar
        this.baseBarEnemy.setX(Constants.OPP_BAR_X);
        this.baseBarEnemy.setY(Constants.OPP_BAR_Y);

        this.enemyHP.setLayoutX(Constants.OPP_BAR_X + Constants.HP_LABEL_X_OFFSET);
        this.enemyHP.setLayoutY(Constants.OPP_BAR_Y + Constants.HP_LABEL_Y_OFFSET);

        this.baseBarPlayer.setStroke(Constants.LABEL_BORDER_COLOR);
        this.baseBarPlayer.setStrokeWidth(Constants.LABEL_BORDER_WIDTH);

        this.baseBarEnemy.setStroke(Constants.LABEL_BORDER_COLOR);
        this.baseBarEnemy.setStrokeWidth(Constants.LABEL_BORDER_WIDTH);
    }

    /**
     * Gets the first pokemon in the player pokemon queue.
     *
     * @return the first pokemon int the player pokemon queue.
     */
    public Pokemon getPlayerMon(){
        return this.playerMons.peek();
    }

    /**
     * Resets all health and stats and revives all the pokemon from the dead cell.
     */
    public void resetAllHealth(){
        while(!this.deadCell.isEmpty()){ // adds the dead cell pokemon back to the main queue
            this.playerMons.add(this.deadCell.remove());
        }
        for(int i = 0; i < this.playerMons.size(); i++){ // resets the pokemon's stats and health
            Pokemon mon = this.playerMons.remove();
            mon.resetStatsAndHealth();
            this.playerMons.add(mon);
            if(!mon.isInGame(this.gamePane)){ // re-adds the dead pokemon to the pane
                mon.addToGame(this.gamePane);
            }
            if(i != 0){
                mon.hide();
            }
        }
        this.UI = new BattleUI(this.gamePane, this.playerMons.peek()); // makes the UI the correct one
        this.selector.toFront();
    }

    /**
     * Resets only the stats for all the player's pokemon (not including the health).
     */
    public void resetStats(){
        for(int i = 0; i < this.playerMons.size(); i++){
            Pokemon mon = this.playerMons.remove();
            mon.copyStats(false);
            this.playerMons.add(mon);
        }
    }

    /**
     * Levels the player's pokemon up. This entails giving them stronger ones that bring them to the next stage.
     * There are a total of 3 levels.
     *
     * @param level the level that we're raising the game to.
     */
    public void levelUpPlayer(int level){
        while(!this.playerMons.isEmpty()){ // deletes all the pokemon that the player has
            this.playerMons.peek().delete(this.gamePane);
            this.playerMons.remove();
        }
        while(!this.deadCell.isEmpty()){ // removes the pokemon from the dead cell too
            this.deadCell.remove();
        }
        switch(level) { // adds the pokemon corresponding to the level
            case 1:
                for (int i = 0; i < Constants.PLAYER_LEVEL_ONE.length; i++) {
                    Pokemon temp;
                    if(i == 0){
                        temp = new Pokemon(this.gamePane, true,
                                Constants.PLAYER_LEVEL_ONE[i],true);
                    }
                    else {
                        temp = new Pokemon(this.gamePane, true,
                                Constants.PLAYER_LEVEL_ONE[i], false);
                    }
                    this.playerMons.add(temp);
                }
                break;
            case 2:
                for (int i = 0; i < Constants.PLAYER_LEVEL_TWO.length; i++) {
                    Pokemon temp;
                    if(i == 0){
                        temp = new Pokemon(this.gamePane, true,
                                Constants.PLAYER_LEVEL_TWO[i],true);
                    }
                    else {
                        temp = new Pokemon(this.gamePane, true,
                                Constants.PLAYER_LEVEL_TWO[i], false);
                    }
                    this.playerMons.add(temp);
                }
                break;
            case 3:
                for (int i = 0; i < Constants.PLAYER_LEVEL_THREE.length; i++) {
                    Pokemon temp;
                    if(i == 0){
                        temp = new Pokemon(this.gamePane, true,
                                Constants.PLAYER_LEVEL_THREE[i],true);
                    }
                    else {
                        temp = new Pokemon(this.gamePane, true,
                                Constants.PLAYER_LEVEL_THREE[i], false);
                    }
                    this.playerMons.add(temp);
                }
                break;
            default:
                break;
        }
    }

    /**
     * Returns the first pokemon in the enemy queue
     *
     * @return the first pokemon in the enemy queue
     */
    public Pokemon getEnemyMon(){
        return this.enemyMons.peek();
    }

    /**
     * Adds a pokemon to the enemy pokemon queue
     *
     * @param oppMon the pokemon to be added to the enemy pokemon queue
     */
    public void addEnemyMon(Pokemon oppMon){
        this.enemyMons.add(oppMon);
    }

    /**
     * Sets up the battle UI so that they can switch. If there's only one pokemon left, make
     * it impossible to swith.
     *
     * @return true if the player has pokemon to swtich into; otherwise, false
     */
    public boolean setUpSwitchMons(){
        if(this.playerMons.size() <= 1){
            this.UI.setText("You have no other Pokemon to switch into");
            return false;
        }
        else {
            this.UI.setText("Select the Pokemon you want to switch into");
            this.UI.setSwitch(this.playerMons);
            return true;
        }
    }

    /**
     * Sets the battle UI to a new battle UI
     *
     * @param newUI a new battle UI
     */
    public void setUI(BattleUI newUI){
        this.UI = newUI;
    }

    /**
     * Removes the first pokemon in the enemy pokemon queue from the game. This includes removing it logically
     * and graphically.
     *
     * @param pane the game that we're removing the pokemon from
     */
    public void removeEnemyMon(Pane pane){
        Pokemon removed = this.enemyMons.remove();
        removed.delete(pane);
        this.setEnemyBarVisibility(false);
    }

    /**
     * Removes the first player pokemon from the game both graphically and logically.
     *
     * @param pane the pane that we're removing the pokemon from
     */
    public void removePlayerMon(Pane pane){
        Pokemon removed = this.playerMons.remove();
        removed.delete(pane);
        this.deadCell.add(removed);
        this.setPlayerBarVisibility(false);
    }

    /**
     * Gets the battle UI for the game
     *
     * @return the battle UI for the game
     */
    public BattleUI getUI(){
        return this.UI;
    }

    /**
     * Sets the visibility of the player bars
     *
     * @param visible true if we want it to be visible; otherwise, false
     */
    public void setPlayerBarVisibility(boolean visible){
        this.baseBarPlayer.setVisible(visible);
        this.playerHP.setVisible(visible);
    }

    /**
     * Sets the visibility of the enemy bars
     *
     * @param visible true if we want it to be visible; otherwise, false
     */
    public void setEnemyBarVisibility(boolean visible){
        this.baseBarEnemy.setVisible(visible);
        this.enemyHP.setVisible(visible);
    }

    /**
     * Sets up an image for background of the battle.
     *
     * @param pane the pane of the battle
     */
    private void setUpBackground(Pane pane){
        Image backgroundImage= Constants.BATTLE_BACKGROUND;

        ImageView background = new ImageView(backgroundImage);

        background.setPreserveRatio(true);
        pane.getChildren().add(background);
    }

    /**
     * Sets up a selector for the game. This is used to pick moves.
     *
     * @param pane the pane that we're adding the selector to
     */
    private void setUpSelector(Pane pane){
        this.selector = new Polygon();
        this.selector.getPoints().addAll(Constants.SELECTOR_POINTS);
        pane.getChildren().add(this.selector);
    }

    /**
     * Adds a pokemon the player pokemon queue
     *
     * @param mon the pokemon being added to the player's queue
     */
    public void addPlayerMon(Pokemon mon){
        this.playerMons.add(mon);
    }

    /**
     * Adds the rest of the pokemon in the holding cell (used for switching) back into the player's queue.
     *
     * @param pane the pane that the pokemon are being added to
     */
    public void addHoldingCellMons(Pane pane){
        ArrayList<Pokemon> holding = this.getUI().getHoldingCell();
        while(!holding.isEmpty()){
            this.playerMons.add(holding.remove(0));
        }
        this.UI = new BattleUI(pane, this.playerMons.peek());
    }

    /**
     * Gets the selector from the battle pane
     *
     * @return the selector from the battle pane
     */
    public Polygon getSelector(){
        return this.selector;
    }

    /**
     * Gets the pokemon that the player is switching into based on the position of the selector.
     *
     * @return the pokemon that we're switching into
     */
    public Pokemon getSwitchMon(){
        if(this.selector.getLayoutX() == 0 && this.selector.getLayoutY() == 0) {
            return this.UI.getMonOne();
        }
        else if(this.selector.getLayoutX() == Constants.SELECTOR_MOVE_X && this.selector.getLayoutY() == 0) {
            return this.UI.getMonTwo();
        }
        else if(this.selector.getLayoutX() == 0 && this.selector.getLayoutY() == Constants.SELECTOR_MOVE_Y) {
            return this.UI.getMonThree();
        }
        else if(this.selector.getLayoutX() == Constants.SELECTOR_MOVE_X &&
                this.selector.getLayoutY() == Constants.SELECTOR_MOVE_Y) {
            return this.UI.getMonFour();
        }
        else // should never get to here, just for testing purposes
            throw new NullPointerException("No Pokemon selected");
    }

    /**
     * Uses the move that was selected and returns a string that describes what happened (effectivness or if the
     * move missed). If there's no more PP for that move, then nothing happens and the player burns their turn.
     *
     * @return a String that describes what the move did.
     */
    public String useMove(){
        int moveNum = this.getSelectedMove();
        Moves selectedMove = this.UI.getMove(moveNum);
        if(this.playerMons.peek().getStats()[4 + moveNum] <= 0){
            return selectedMove.removeUnderscore() + " but was out of PP";
        }
        this.playerMons.peek().getStats()[4 + moveNum] -= 1;
        double[] damagemult = selectedMove.getDamage(this.playerMons.peek(), this.enemyMons.peek());
        String effectivness = selectedMove.doMove(damagemult, this.playerMons.peek(), this.enemyMons.peek());
        this.UI.updatePP(moveNum, this.playerMons.peek());
        return selectedMove.removeUnderscore() + effectivness;
    }


    /**
     * Gets the move that the player is using into based on the position of the selector.
     *
     * @return the move number that the player is using into
     */
    private int getSelectedMove(){
        if(this.selector.getLayoutX() == 0 && this.selector.getLayoutY() == 0)
            return 1;
        else if(this.selector.getLayoutX() == Constants.SELECTOR_MOVE_X && this.selector.getLayoutY() == 0)
            return 2;
        else if(this.selector.getLayoutX() == 0 && this.selector.getLayoutY() == Constants.SELECTOR_MOVE_Y)
            return 3;
        else if(this.selector.getLayoutX() == Constants.SELECTOR_MOVE_X &&
                this.selector.getLayoutY() == Constants.SELECTOR_MOVE_Y)
            return 4;
        else
            throw new NullPointerException("No move selected");
    }

    /**
     * This method is called so that the opponent can use a move. The simple AI used here is implemented for
     * all opponents, whether wild or not. A for loop finds the move that does the most damage. There's a 75%
     * chance that that move will be the one that's used and a 25% chance that the move will be randomly selected.
     * A String is then printed that describes what just happened (effectiveness or special effects).
     *
     * @return A String detailing the move that was used and the effectiveness,
     */
    public String oppMove(boolean wildEncounter){
        Moves[] moves = this.enemyMons.peek().getMoves();
        int moveNum = 1;
        Moves topMove = moves[0];
        int currTopMove = 0;
        while(this.enemyMons.peek().getStats()[5 + currTopMove] <= 0){ // finds the first move with PP
            currTopMove++;
            topMove = moves[currTopMove];
        }
        if(!wildEncounter) { // this only needs to run if it's a trainer encounter
            for (int i = currTopMove + 1; i < 4; i++) { // iterates through the 4 available moves to
                                                        // see the one that does the best
                                                        // starts at
                // >, not < because the damage is negative, so we're trying to find the most negative
                if (topMove.getDamage(this.enemyMons.peek(), this.playerMons.peek())[0] >
                        moves[i].getDamage(this.enemyMons.peek(), this.playerMons.peek())[0] &&
                        this.enemyMons.peek().getStats()[5 + i] >= 0) {
                    topMove = moves[i];
                    moveNum = 1 + i;
                }
            }
        }

        int rand = (int)(Math.random() * 4); // makes the 75% chance and 25% chance
        if(rand == 0 || wildEncounter){
            rand = (int) (Math.random() * 4);
            topMove = this.enemyMons.peek().getMoves()[rand];
            moveNum = rand + 1;
        }

        if(this.enemyMons.peek().getStats()[4 + moveNum] <= 0){ // this should only ever happen if there are no more
                                                                // usable moves, but it's an edge case I suppose
            return topMove.removeUnderscore() + ", but was out of PP";
        }
        else{
            this.enemyMons.peek().getStats()[4 + moveNum] -= 1;
        }
        String effectivness = topMove.doMove(topMove.getDamage(this.enemyMons.peek(), this.playerMons.peek()),
                                            this.enemyMons.peek(), this.playerMons.peek());


        return topMove.removeUnderscore() + effectivness;
    }

}
