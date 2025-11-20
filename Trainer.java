package indy;

import indy.enums_and_constants.Constants;
import indy.enums_and_constants.Direction;
import indy.enums_and_constants.Mons;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

import java.util.LinkedList;
import java.util.Queue;

/**
 * The trainer class is a type of object that can be created in the overworld of the game. It extends the TileObject
 * class
 */
public class Trainer extends TileObject{

    // instance variables
    private Queue<Mons> mons;
    private ImageView trainer;
    private Direction direction;
    private boolean defeated, challengeable; // the difference is kind of confusing, but defeated means this trainer
                                             // can never be challenged again (until level up) and challengeable
                                             // determines whether the trainer has the capacity to be challenged

    /**
     * The constructor for the Trainer class. It sets up the image, creates a new queue of the pokemon it contains,
     * and makes it able to be challenged.
     *
     * @param pane the pane that the trainer is being inputted in
     * @param x the x coordinate of the trainer
     * @param y the y coordinate of the trainer
     */
    public Trainer(Pane pane, int x, int y){
        this.setUpImage(pane, x, y);
        this.mons = new LinkedList<>();

        this.challengeable = true;
    }

    /**
     * Helper method that adds pokemon to the trianer's queue corresponding to the level the game is at
     *
     * @param level the level the game is at
     */
    private void addMons(int level){
        switch(level){
            case 1:
                for(int i = 0; i < Constants.TRAINER_LEVEL_ONE.length; i++){
                    this.mons.add(Constants.TRAINER_LEVEL_ONE[i]);
                }
                break;
            case 2:
                for(int i = 0; i < Constants.TRAINER_LEVEL_TWO.length; i++){
                    this.mons.add(Constants.TRAINER_LEVEL_TWO[i]);
                }
                break;
            case 3:
                for(int i = 0; i < Constants.TRAINER_LEVEL_THREE.length; i++){
                    this.mons.add(Constants.TRAINER_LEVEL_THREE[i]);
                }
                break;
            default:
                break;
        }
    }

    /**
     * Adds pokemon for the appropriate level. This method removes all the current ones first, then calls
     * the helper method
     *
     * @param level the current level of the game
     */
    public void addPokemonForLevel(int level){
        int length = this.mons.size();
        for(int i = 0; i < length; i++){
            this.mons.remove();
        }
        this.addMons(level);
    }

    /**
     * Determines if the player can walk on this tile.
     *
     * @return false
     */
    @Override
    public boolean canWalk(){
        return false;
    }

    /**
     * Sets up the image of the trianer in the game
     *
     * @param pane the pane the game is played in
     * @param x the x value of the image
     * @param y the y value of the image
     */
    @Override
    public void setUpImage(Pane pane, int x, int y){
        Image trainerImage = this.chooseDirection();

        this.trainer = new ImageView(trainerImage);

        this.trainer.setX(x);
        this.trainer.setY(y);

        this.trainer.setPreserveRatio(true);
        pane.getChildren().add(this.trainer);
    }

    /**
     * Initiates a battle. This is only possible if the player is in line with the trainer, the trainer isn't
     * defeated, it has pokemon, and it's able to be challenged. If a battle is initiated, it sets challangeable
     * to false until it's later changed, adjusts variables in the overworld player, and stops all movement
     *
     * @param oPlayer the overworld player that controls the game
     */
    @Override
    public void initiateBattle(OverworldPlayer oPlayer){
        if(this.challengeable && this.checkBattle(oPlayer) && !this.defeated && this.mons.peek() != null){
            oPlayer.getBattlePlayer().addEnemyMon(new Pokemon(oPlayer.getBattlePane(), // puts the lead in the game
                    false, this.mons.remove(), true));
            while(!this.mons.isEmpty()){ // adds the rest of the pokemon from the trainer
                oPlayer.getBattlePlayer().addEnemyMon(new Pokemon(oPlayer.getBattlePane(),
                        false, this.mons.remove(), false));
            }
            oPlayer.battleFront();
            oPlayer.setInBattle(true);
            oPlayer.stopPlayerMovement();
            this.challengeable = false;
            oPlayer.setCurrentTrainer(this);
        }
        super.initiateBattle(oPlayer);
    }

    /**
     * Allows this trianer to be challenged
     */
    public void setChallengeable(){
        this.challengeable = true;
    }

    /**
     * Gets the trainer's challengeable status
     *
     * @return the trainer's challengeable status
     */
    public boolean getChallengeable(){
        return this.challengeable;
    }

    /**
     * Sets the trainer to a defeated status
     *
     * @param defeat the new defeated status
     */
    public void setDefeated(boolean defeat){
        this.defeated = defeat;
    }

    /**
     * Gets the defeated status of the trainer
     *
     * @return the defeated status of the trainer
     */
    public boolean getDefeated(){
        return this.defeated;
    }

    /**
     * Checks if the player is in line with the trainer's line of vision. If so, it sees the player, and
     * can potentially trigger a battle.
     *
     * @param oPlayer the overworld player that controls the game
     * @return true if the player is in the trainer's line of sight; otherwise, false
     */
    private boolean checkBattle(OverworldPlayer oPlayer){
        int[] playerLocs = oPlayer.getPlayerLocs();
        int[] trainerLocs = {(int) ((Math.round(this.trainer.getY())/ Constants.TILE_WIDTH)),
                             (int) ((Math.round(this.trainer.getX()))/ Constants.TILE_WIDTH)};

        if(this.direction == Direction.DOWN){ // could also be done with a switch statement
            if(playerLocs[0] > trainerLocs[0] && playerLocs[1] == trainerLocs[1]){
                return true;
            }
        }
        else if(this.direction == Direction.UP){
            if(playerLocs[0] < trainerLocs[0] && playerLocs[1] == trainerLocs[1]){
                return true;
            }
        }
        else if(this.direction == Direction.LEFT){
            if(playerLocs[0] == trainerLocs[0] && playerLocs[1] < trainerLocs[1]){
                return true;
            }
        }
        else if(this.direction == Direction.RIGHT){
            if(playerLocs[0] == trainerLocs[0] && playerLocs[1] > trainerLocs[1]){
                return true;
            }
        }
        return false;
    }

    /**
     * Chooses the direction for the trainer to face. It's a random chance for any of the 4 directions
     *
     * @return the image that corresponds to the direction the trainer is facing
     */
    private Image chooseDirection(){
        int rand = (int) (Math.random() * 4);
        switch(rand){
            case 0:
                this.direction = Direction.UP;
                return Constants.TRAINER_UP;
            case 1:
                this.direction = Direction.DOWN;
                return Constants.TRAINER_DOWN;
            case 2:
                this.direction = Direction.LEFT;
                return Constants.TRAINER_LEFT;
            default:
                this.direction = Direction.RIGHT;
                return Constants.TRAINER_RIGHT;
        }
    }
}
