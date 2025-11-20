package indy;

import indy.enums_and_constants.Constants;
import indy.enums_and_constants.StatusEffect;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.util.Duration;

/**
 * The main game class that controls the entire game of Pokemon. It controls pretty much everything in the overworld
 * and the behind the scenes stuff in the battle (like keyinputs). It contains the world, timelines for movement
 * and checking battles, etc. Pretty much all parts of the game are in some way referenced or controlled here.
 */
public class OverworldPlayer {

    // instance variables
    private Pane battlePane, gamePane;
    private BattlePlayer bPlayer;
    private Player player;
    private World world;
    private boolean inBattle, onSwitch;
    private Timeline timeline, timelineBattleCheck;
    private int battleStep, level, kills;
    private Label levelLabel, killLabel;
    private Trainer currentTrainer;

    /**
     * Constructor for the OverworldPlayer class. It creates a new overworld, player, battleplayer, timelines to
     * control movement and battle checking, labels for the levels and number of kills that are present, etc.
     *
     * @param pane the pane that the game is played in
     */
    public OverworldPlayer(Pane pane){
        // all parts of the overworld
        this.gamePane = pane;
        this.world = new World(pane);
        this.player = new Player(pane);

        // to control movement and keypresses
        this.gamePane.setFocusTraversable(true);
        this.gamePane.setOnKeyPressed((KeyEvent e) -> this.handleKeyPress(e));
        this.gamePane.setOnKeyReleased((KeyEvent e) -> this.handleKeyRelease(e));

        // creating battles and timelines
        this.createBattle();
        this.battlePane.toBack();
        this.setUpTimeline();
        this.setUpBattleTimeline();

        // labels for the levels and kills
        this.levelLabel = new Label("Level: " + this.level);
        this.levelLabel.setFont(Constants.UI_FONT_SMALL);
        this.levelLabel.setLayoutX(Constants.OVERWORLD_WIDTH/2 - 40);
        this.levelLabel.setTextFill(Color.DARKRED);
        this.killLabel = new Label("Pokemon Defeated: " + this.kills);
        this.killLabel.setFont(Constants.UI_FONT_SMALL);
        this.killLabel.setLayoutX(Constants.OVERWORLD_WIDTH / 2 - 80);
        this.killLabel.setLayoutY(20);
        this.killLabel.setTextFill(Color.DARKRED);

        this.gamePane.getChildren().addAll(this.levelLabel, this.killLabel);
    }

    /**
     * Gets the battle pane (the pane that the battle takes place in)
     *
     * @return the battle pane of the game
     */
    public Pane getBattlePane(){
        return this.battlePane;
    }

    /**
     * Gets the current level of the game.
     *
     * @return the current level of the game
     */
    public int getLevel(){
        return this.level;
    }

    /**
     * increases the kill label by increasing kill count and then resetting the text
     */
    private void increaseKillLabel(){
        this.kills++;
        this.killLabel.setText("Pokemon Defeated: " + this.kills);
    }

    /**
     * Checks the level of the game. If it's reached checkpoint (5, 14, or 26 kills), then the level of
     * the game increases. The level label then updates.
     */
    private void checkLevel(){
        int oldLevel = this.level;
        if(this.kills >= Constants.LEVEL_THREE_THRESHOLD) {
            this.level = 3;
        }
        else if(this.kills >= Constants.LEVEL_TWO_THRESHOLD){
            this.level = 2;

        }
        else if(this.kills >= Constants.LEVEL_ONE_THRESHOLD) {
            this.level = 1;
        }
        if(oldLevel != this.level){
            this.levelLabel.setText("Level :" + this.level);
            this.world.levelUpTrainers(this.level);
            this.bPlayer.levelUpPlayer(this.level);
        }

    }

    /**
     * Sets up the timeline for overworld play.
     */
    private void setUpTimeline(){

        KeyFrame game = new KeyFrame(Duration.seconds(Constants.DURATION),
                (ActionEvent e) -> this.oWorldPlay());
        this.timeline = new Timeline(game);
        this.timeline.setCycleCount(Animation.INDEFINITE);
        this.timeline.play();
    }

    /**
     * Sets up the tiemline for battle play (checking if a battle should be initiated)
     */
    private void setUpBattleTimeline(){
        KeyFrame check = new KeyFrame(Duration.seconds(Constants.BATTLE_DURATION),
                (ActionEvent e) -> this.checkBattle());
        this.timelineBattleCheck = new Timeline(check);
        this.timelineBattleCheck.setCycleCount(Animation.INDEFINITE);
        this.timelineBattleCheck.play();
    }

    /**
     * Sets the current trainer instance variable to a trainer. Used to determine if the player just fought a trainer.
     *
     * @param trainer the trainer that we're setting the instance variable to
     */
    public void setCurrentTrainer(Trainer trainer){
        this.currentTrainer = trainer;
    }

    /**
     * The method that's called for movement, healing, and resetting trainers.
     * It's used for the main timleine (this.timeline)
     */
    private void oWorldPlay(){


        // So the player can only move in vertical or horizontal direction
        if(this.player.vertMovement()) {
            if (this.player.isMovingDown() && this.canMove(0, Constants.PLAYER_MOVEMENT + 39)){
                this.player.move(0, Constants.PLAYER_MOVEMENT);
            }
            if (this.player.isMovingUp() && this.canMove(0, -Constants.PLAYER_MOVEMENT)) {
                this.player.moveSmooth(0, -Constants.PLAYER_MOVEMENT);
            }
        }
        else{
            if (this.player.isMovingLeft() && this.canMove(-Constants.PLAYER_MOVEMENT, 0)) {
                this.player.move(-Constants.PLAYER_MOVEMENT, 0);
            }
            if (this.player.isMovingRight() && this.canMove(Constants.PLAYER_MOVEMENT + 39, 0)) {
                this.player.move(Constants.PLAYER_MOVEMENT, 0);
            }
        }

        // checking if it just moved onto the new grid for healing (not necessary to check new grid, but it saves
        // the program from having to call it every time
        if (this.player.getNewGrid() && this.player.getGridSpotOver(0, 0)[0] == 0 &&
                this.player.getGridSpotOver(0, 0)[1] == 0){
            this.bPlayer.resetAllHealth();
        }

        // resets the trainer you just fought so that it has the ability to be challenged again
        // note: this does not make the trainer battle-able if the player wins. Just because
        // the trainer is changeable, it doesn't mean it's not defeated
        if(this.currentTrainer != null && !this.currentTrainer.getChallengeable() && this.player.getNewGrid()){
            this.currentTrainer.setChallengeable();
            this.currentTrainer = null;
        }
    }

    /**
     * Method to determine if the player can move. Checks the boundaries of the game (edges). This method
     * is in the overworld class and not the player class because it needs access to the world instance variable.
     *
     * @param x the x distance the player is moving
     * @param y the y distance the player is moving
     * @return true if the player can move; otherwise, false
     */
    private boolean canMove(double x, double y){
        int[] coords = this.player.getGridSpotOver(x, y);
        int[] coords2 = new int[0];

        if(x != 0)
            coords2 = this.player.getGridSpotOver(x,y + 39);
        else if(y != 0)
            coords2 = this.player.getGridSpotOver(x + 39, y);


        if(this.world.canMove(coords[0], coords[1]) && coords2.length != 0 &&
                this.world.canMove(coords2[0], coords2[1]))
            return true;
        return false;
    }

    /**
     * Brings the battlePane to the front of the game and sets the elements in the battle pane to be visible
     */
    public void battleFront(){
        this.battlePane.toFront();
        this.bPlayer.setPlayerBarVisibility(true);
        this.bPlayer.setEnemyBarVisibility(true);
        this.bPlayer.setUI(new BattleUI(this.battlePane, this.bPlayer.getPlayerMon()));
        this.bPlayer.getSelector().toFront();
    }

    /**
     * Sets the state of battle (true or false if the player in battle or am not)
     *
     * @param battleState the battlestate we're setting the battlestate instance variable to
     */
    public void setInBattle(boolean battleState){
        this.inBattle = battleState;
    }

    /**
     * Creates a new battlePlayer to run the battle side of the game
     */
    private void createBattle(){
        this.battlePane = new Pane();
        this.battlePane.setStyle(Constants.BACKGROUND_COLOR);
        this.gamePane.getChildren().add(this.battlePane);
        this.battlePane.setPrefSize(Constants.OVERWORLD_WIDTH, Constants.OVERWORLD_HEIGHT);
        this.bPlayer = new BattlePlayer(this.battlePane);
    }

    /**
     * Checks for battles (encounters) of grass and trainers. If the player has no usable pokemon, no
     * battle is possible
     */
    private void checkBattle(){
        if(!this.inBattle && this.bPlayer.getPlayerMon() != null) {
            int[] coords = this.player.getGridSpotOver(0, 39); // 39 because we're checking at the player's feet
            this.world.triggerBattle(coords, this);

        }
    }

    /**
     * Stops all player movement
     */
    public void stopPlayerMovement(){
        this.player.stopMovement();
    }

    /**
     * Gets the battle player
     *
     * @return the battleplayer of the game
     */
    public BattlePlayer getBattlePlayer(){
        return this.bPlayer;
    }

    /**
     * Gets the player location.
     *
     * @return the grid spot of the player
     */
    public int[] getPlayerLocs(){
        return this.player.getGridSpotOver(0,0);
    }

    /**
     * Handles the key releases of the game. This is used for smooth movement. When the key is released,
     * the player's movement instance variables are set to false.
     *
     * @param e the key that's being released
     */
    private void handleKeyRelease(KeyEvent e){
        if(!this.inBattle){
            switch(e.getCode()){
                case RIGHT:
                    this.player.setMoveRight(false);
                    break;
                case LEFT:
                    this.player.setMoveLeft(false);
                    break;
                case UP:
                    this.player.setMoveUp(false);
                    break;
                case DOWN:
                    this.player.setMoveDown(false);
                    break;
                default:
                    break;
            }
        }
    }

    /**
     * Handles the key's being pressed. Different branches for if you're in game or not. One is for player
     * movement, and the other is for battle selection
     *
     * @param e the key being pressed
     */
    private void handleKeyPress(KeyEvent e){
        if(!this.inBattle) { // if the player is not in battle, it just controls movement
            switch (e.getCode()) {
                case RIGHT:
                    this.player.setMoveRight(true);
                    break;
                case LEFT:
                    this.player.setMoveLeft(true);
                    break;
                case DOWN:
                    this.player.setMoveDown(true);
                    break;
                case UP:
                    this.player.setMoveUp(true);
                    break;
                default:
                    break;
            }
        }
        else{ // if the player is in game
            switch(e.getCode()){
                // the right left up and down just move the selector
                case RIGHT:
                    if(this.bPlayer.getSelector().getLayoutX() == 0){
                        this.bPlayer.getSelector().setLayoutX(this.bPlayer.getSelector().getLayoutX() +
                                                            Constants.SELECTOR_MOVE_X);
                    }
                    break;
                case LEFT:
                    if(this.bPlayer.getSelector().getLayoutX() == Constants.SELECTOR_MOVE_X){
                        this.bPlayer.getSelector().setLayoutX(this.bPlayer.getSelector().getLayoutX() -
                                                            Constants.SELECTOR_MOVE_X);
                    }
                    break;
                case DOWN:
                    if(this.bPlayer.getSelector().getLayoutY() == 0){
                        this.bPlayer.getSelector().setLayoutY(this.bPlayer.getSelector().getLayoutY() +
                                                                Constants.SELECTOR_MOVE_Y);
                    }
                    break;
                case UP:
                    if(this.bPlayer.getSelector().getLayoutY() == Constants.SELECTOR_MOVE_Y){
                        this.bPlayer.getSelector().setLayoutY(this.bPlayer.getSelector().getLayoutY() -
                                                                Constants.SELECTOR_MOVE_Y);
                    }
                    break;
                case ENTER: // enter depends on if we're switching or not
                    if(this.onSwitch){ // if so, then we simply switch the pokemon
                        this.switchMon();
                    }
                    else{ // otherwise, we set keypresses to complex battle stuff
                        this.gamePane.setOnKeyPressed((KeyEvent f) -> this.handleBattleKeys(f));
                        this.handleBattleKeys((e));
                    }
                    break;
                case S:
                    if(this.bPlayer.getPlayerMon() != null) { // sets up the switching if the player has mons left
                        this.onSwitch = this.bPlayer.setUpSwitchMons();
                    }
                    break;
                default:
                    break;
            }
        }
    }

    /**
     * This method handles the process of battles. It's pretty much just the enter key that matters, but there
     * are a lot of steps to go through for that. That's controlled by the battlestep instance variable
     *
     * @param f the key that's being pressed
     */
    private void handleBattleKeys(KeyEvent f){
        if(f.getCode() == KeyCode.ENTER){
            switch(this.battleStep){
                // case 0 and 1 are for speed checks. They just use the player and opponents moves
                // depending which one is faster
                case 0:
                    if(this.playerFaster())
                        this.playerAttack();
                    else
                        this.oppAttack();
                    break;
                case 1:
                    if(this.playerFaster())
                        this.oppAttack();
                    else
                        this.playerAttack();

                    String enemyBurn = this.checkBurn(this.bPlayer.getEnemyMon());
                    String playerBurn = this.checkBurn(this.bPlayer.getPlayerMon());

                    // checks for burns and kills, if there is none, it skips step 3
                    if(enemyBurn.isEmpty() && playerBurn.isEmpty() && this.battleStep != -2 && this.battleStep != -3){
                        this.battleStep = 3;
                    }
                    break;
                case -3: // this step is reached if the player's pokemon faints
                    this.bPlayer.getUI().setText(this.bPlayer.getPlayerMon().getMonName().toString() + " fainted");
                    this.bPlayer.removePlayerMon(this.battlePane);
                    if(this.bPlayer.getPlayerMon() == null) { // if there's no more pokemon, the battle ends
                        this.battleStep = -1;
                    }
                    else{ // if not, we reset by going to step 4 and putting out a new pokemon
                        this.battleStep = 4;
                    }
                    break;
                case -2: // similar to -3, this is if the enemy pokemon faints
                    this.bPlayer.getUI().setText(this.bPlayer.getEnemyMon().getMonName().toString() + " fainted");
                    this.bPlayer.removeEnemyMon(this.battlePane); // removes the pokemon
                    this.increaseKillLabel(); // increases kill counter
                    if(this.bPlayer.getEnemyMon() == null) { // if there are no more enemies left, we end the battle
                        this.battleStep++;
                    }
                    else { // otherwise, reset by going to step 5
                        this.battleStep = 5;
                    }
                    break;
                case -1: // this pretty much just ends the battle, but by making it a different case, there's a buffer
                    this.endBattle();
                    break;
                case 2: // this step is to check for burn damage on both the player and the enemy
                    this.battleStep++;
                    String enemyBurnString = this.checkBurn(this.bPlayer.getEnemyMon());
                    this.checkKill();
                    String playerBurnString = this.checkBurn(this.bPlayer.getPlayerMon());
                    this.checkKill();
                    if(!enemyBurnString.equals("")) {
                        this.bPlayer.getUI().setText(enemyBurnString + ". " + playerBurnString);
                    }
                    else if(!playerBurnString.equals("")){
                        this.bPlayer.getUI().setText(playerBurnString);
                    }
                    break;
                case 3: // this step just resets us back to step 0 (reached if no pokemon died this turn)
                    this.gamePane.setOnKeyPressed((KeyEvent e) -> this.handleKeyPress(e));
                    this.battleStep = 0;
                    this.bPlayer.getUI().setText("Select a move or press \"S\" to switch");
                    break;
                case 4: // if the player's pokemon dies, used to reset by sending a new pokemon out
                    if(this.bPlayer.getPlayerMon() != null){
                        this.bPlayer.setUI(new BattleUI(this.battlePane, this.bPlayer.getPlayerMon()));
                        this.bPlayer.getPlayerMon().makeVisible();
                        this.bPlayer.getSelector().toFront();
                        this.bPlayer.setPlayerBarVisibility(true);
                        this.bPlayer.getUI().setText("Player sent out " +
                                this.bPlayer.getPlayerMon().getMonName().toString());
                        this.gamePane.setOnKeyPressed((KeyEvent e) -> this.handleKeyPress(e));
                        this.battleStep = 0;
                    }
                    break;
                case 5: // if the enemy's pokemon dies, used to reset by sending a new pokemon out
                    if(this.bPlayer.getEnemyMon() != null){
                        this.bPlayer.getEnemyMon().makeVisible();
                        this.bPlayer.setEnemyBarVisibility(true);
                        this.bPlayer.getUI().setText("Opponent sent out " +
                                this.bPlayer.getEnemyMon().getMonName().toString());
                        this.gamePane.setOnKeyPressed((KeyEvent e) -> this.handleKeyPress(e));
                        this.battleStep = 0;
                    }
                    break;
                default:
                    break;
            }
        }
    }

    /**
     * Checks if the player's pokemon is faster than the enemies.
     *
     * @return true if the player is faster; otherwise, false
     */
    private boolean playerFaster(){
        return this.bPlayer.getPlayerMon().getStats()[3] >= this.bPlayer.getEnemyMon().getStats()[3];
    }

    /**
     * Switches the current player's pokemon for a new one
     */
    private void switchMon(){
        Pokemon switchedMon;
        switchedMon = this.bPlayer.getSwitchMon();
        boolean selectedFirst = false;
        if(this.bPlayer.getSelector().getLayoutX() == 0 && this.bPlayer.getSelector().getLayoutY() == 0){
            selectedFirst = true; // this is just to change the text if you choose to switch the same pokemon
        }
        this.bPlayer.getUI().hide(); // hides the pokemon that's in right now
        if(switchedMon == null){
            this.bPlayer.getUI().getHoldingCell().get(0).makeVisible();
            return;
        }
        this.bPlayer.addPlayerMon(switchedMon);
        this.bPlayer.addHoldingCellMons(this.battlePane);
        this.bPlayer.getSelector().toFront();
        this.bPlayer.getPlayerMon().makeVisible();
        this.onSwitch = false;
        if(!selectedFirst) {
            this.bPlayer.getUI().setText("Player sent out " + this.bPlayer.getPlayerMon().getMonName().toString() +
                    "! Select a move or press \"S\" to switch");
        }
        else{
            this.bPlayer.getUI().setText(this.bPlayer.getPlayerMon().getMonName().toString() + " is already in. " +
                    "Select a different Pokemon");
        }
    }

    /**
     * Method that does the player's attack
     */
    private void playerAttack(){
        String pMove;
        if(this.bPlayer.getPlayerMon().getStatus() == StatusEffect.PARALYSIS){ // 50/50 chance to not move if para-ed
            int rand = (int)(Math.random() * 2);
            if(rand == 0){
                pMove = this.bPlayer.useMove();
            }
            else{
                pMove = "a move, but was unable to move due to being paralyzed";
            }
        }
        else{
            pMove = this.bPlayer.useMove();
        }
        this.battleStep++;
        this.checkKill();
        this.bPlayer.getUI().setText("Player used " + pMove);
    }

    /**
     * Method that does the enemy's attack
     */
    private void oppAttack(){
        String oppMove;
        if(this.bPlayer.getEnemyMon().getStatus() == StatusEffect.PARALYSIS){
            int rand = (int)(Math.random() * 2);
            if(rand == 0){
                oppMove = this.bPlayer.oppMove(this.currentTrainer == null);
            }
            else{
                oppMove = "a move, but was unable to move due to being paralyzed";
            }
        }
        else{
            oppMove = this.bPlayer.oppMove(this.currentTrainer == null);
        }
        this.battleStep++;
        this.checkKill();
        this.bPlayer.getUI().setText("Opponent used " + oppMove);
    }

    /**
     * Checks to see if any of the pokemon are dead. Adjusts battle step accordingly
     */
    private void checkKill(){
        if(this.bPlayer.getEnemyMon().getHP() <= 0) {
            this.battleStep = -2;
        }
        if(this.bPlayer.getPlayerMon().getHP() <= 0) {
            this.battleStep = -3;
        }
    }

    /**
     * Checks if any of pokemon are burned. Adjusts HP accordingly
     *
     * @param mon the pokemon being checked for burn
     * @return a string detailing what just happened (if a pokemon got burned)
     */
    private String checkBurn(Pokemon mon){
        if(mon.getStatus() == StatusEffect.BURN){
            mon.updateHP(-mon.getMaxHP() * 0.1);
            return mon.getMonName().toString() + " was damaged by the burn";
        }
        else
            return "";
    }


    /**
     * Ends the battle. Brings the overworld back to the front. Resets the enemy trainer's pokemon if not
     * defeated, otherwise, sets it to defeated. Then, it removes all the current pokemon the in the enemy queue.
     * Then it checks the level to see if the game needs to level up. It also checks the win condition
     * (described in the win method). Finally, it resets the stats (not including the health).
     */
    private void endBattle(){
        this.battleStep++;
        this.inBattle = false;
        this.battlePane.toBack();


        if(this.currentTrainer != null && this.bPlayer.getEnemyMon() != null){
            this.currentTrainer.addPokemonForLevel(this.level);
        }
        else if(this.currentTrainer != null)
            this.currentTrainer.setDefeated(true);


        while(this.bPlayer.getEnemyMon() != null){
            this.bPlayer.removeEnemyMon(this.battlePane);
        }

        this.checkLevel();

        if(this.level == 3 && this.world.allTrainersDefeated()){
            this.win();
        }

        this.bPlayer.setPlayerBarVisibility(false);
        this.bPlayer.setEnemyBarVisibility(false);
        this.gamePane.setOnKeyPressed((KeyEvent e) -> this.handleKeyPress(e));
        this.bPlayer.getUI().setText("Select a move or press \"S\" to switch");
        this.bPlayer.resetStats(); // this wont include health, just other base stats
    }

    /**
     * This method is called when you win the game. The game is won when you have defeated all level 3 trainers.
     * The timelines that run the game stop, and a label saying "YOU WIN!" comes up on screen.
     */
    private void win() {
        this.timeline.stop();
        this.timelineBattleCheck.stop();
        Label winLabel = new Label("YOU WIN!");
        winLabel.setTextFill(Color.WHITE);
        winLabel.setFont(Constants.BIG_WIN);
        winLabel.setLayoutY(Constants.OVERWORLD_HEIGHT / 2 - 75);
        winLabel.setLayoutX(80);
        this.gamePane.getChildren().add(winLabel);
    }

}
