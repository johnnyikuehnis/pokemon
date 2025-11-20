package indy;

import indy.enums_and_constants.Constants;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

/**
 * The player class for the game. It controls the player's character in the overworld.
 * This involves movement of the sprite and changing directions.
 */
public class Player {
    private boolean movingLeft, movingRight, movingUp, movingDown, newGrid;
    private ImageView sprite;

    // instance variables that were going to be used for smooth movement
    // didn't have time to implement
    /*
    private Timeline timeline;
    private Direction direction;
    private int moveStep;

     */

    /**
     * The constructor for the player class. It sets up the image.
     * @param pane
     */
    public Player(Pane pane){
        this.setUpImage(pane);
    }

    /**
     * Sets the image in the top left corner of the game. This involves adding the image graphically
     * and logically.
     *
     * @param pane the pane that the overworld game takes place in
     */
    public void setUpImage(Pane pane){
        Image standing = Constants.PLAYER_DOWN_STAND;
        this.sprite = new ImageView(standing);

        this.sprite.setX(0);
        this.sprite.setY(0);

        this.sprite.setPreserveRatio(true);
        pane.getChildren().add(this.sprite);
    }

    /**
     * Gets the grid spot of the player in the form of an array of 2 values.
     *
     * @param x the amount of distance added to the player's x coords to find that grid spot
     * @param y the amount of distance added to the player's y coords to find that grid spot
     *
     * @return the grid spot (row and col) of the player stored in an array with length of 2
     */
    public int[] getGridSpotOver(double x, double y){
        int[] coords = new int[2];

        coords[0] = (int) ((Math.round(this.sprite.getY() + y))/ Constants.TILE_WIDTH);
        coords[1] = (int) ((Math.round(this.sprite.getX() + x))/ Constants.TILE_WIDTH);
        return coords;
    }

    /**
     * Smooth movement method that just calls the move method. If I had time, would've implemented smooth
     * movement using this
     */
    public void moveSmooth(double x, double y){
        //this.cycleSprite(x, y);
        this.move(x, y);
    }

    /* bailed part of code that would've helped make the animation smoother (for bells and whistles)
       didn't have time to implement
    private void cycleSprite(double x, double y){
        switch(this.direction){
            case UP:
                switch(this.moveStep){
                    case 0:
                        this.sprite.setImage(Constants.PLAYER_UP_MOVE);
                        this.moveStep++;
                        break;
                    case 1:
                        this.sprite.setImage(Constants.PLAYER_UP_STAND);
                        this.moveStep++;
                        break;
                    case 2:
                        this.sprite.setImage(Constants.PLAYER_UP_MOVE2);
                        this.moveStep++;
                        break;
                    case 3:
                        this.sprite.setImage(Constants.PLAYER_UP_STAND);
                        this.moveStep = 0;
                        break;
                    default:
                        break;
                }
                break;
            default:
                break;
        }
    }

     */

    /**
     * Gets the boolean value for whether the player just moved into a new grid space
     *
     * @return true if the player entered a new grid space; otherwise, false
     */
    public boolean getNewGrid(){
        return this.newGrid;
    }

    /**
     * The main movement method for the player. It tests if the player entered a new grid,
     * sets the player sprite to a new spot based on the parameters, and changes the direction
     * of the sprite based on what direction the player is moving in.
     */
    public void move(double x, double y){
        int[] previous = this.getGridSpotOver(0, 0);
        this.newGrid = false;
        if(this.getX() + x >= 0 &&
                this.getX() + Constants.PLAYER_DOWN_STAND.getWidth() + x < Constants.OVERWORLD_WIDTH &&
                this.getY() + y >= 0 &&
                this.getY() + Constants.PLAYER_DOWN_STAND.getHeight() + y < Constants.OVERWORLD_HEIGHT){
            this.sprite.setX(this.sprite.getX() + x);
            this.sprite.setY(this.sprite.getY() + y);
            this.changeDirection(x, y);
            int[] curr = this.getGridSpotOver(0, 0);
            if(previous[0] != curr[0] || previous[1] != curr[1])
                this.newGrid = true;
        }
    }

    /**
     * Getter method for the x coordinate of the sprite
     *
     * @return the x value of the player sprite
     */
    public double getX(){
        return this.sprite.getX();
    }

    /**
     * Getter method for the y coordinate of the sprite
     *
     * @return the y value of the player sprite
     */
    public double getY(){
        return this.sprite.getY();
    }


    /**
     * Tests if the player is moving in a vertical direction.
     *
     * @return true if movement is up or down; otherwise, false
     */
    public boolean vertMovement(){
        return (this.movingUp || this.movingDown);
    }

    /**
     * Getter for the movingLeft instance variable
     *
     * @return true if the player is moving left; otherwise, false
     */
    public boolean isMovingLeft(){
        return this.movingLeft;
    }

    /**
     * Getter for the movingRight instance variable
     *
     * @return true if the player is moving right; otherwise, false
     */
    public boolean isMovingRight(){
        return this.movingRight;
    }

    /**
     * Getter for the movingUp instance variable
     *
     * @return true if the player is moving up; otherwise, false
     */
    public boolean isMovingUp(){
        return this.movingUp;
    }

    /**
     * Getter for the movingDown instance variable
     *
     * @return true if the player is moving down; otherwise, false
     */
    public boolean isMovingDown(){
        return this.movingDown;
    }

    /**
     * Mutator method for the movingRight instance variable
     *
     * @param moving new boolean being set to the variable
     */
    public void setMoveRight(boolean moving){
        this.movingRight = moving;
    }

    /**
     * Mutator method for the movingLeft instance variable
     *
     * @param moving new boolean being set to the variable
     */
    public void setMoveLeft(boolean moving){
        this.movingLeft = moving;
    }

    /**
     * Mutator method for the movingUp instance variable
     *
     * @param moving new boolean being set to the variable
     */
    public void setMoveUp(boolean moving){
        this.movingUp = moving;
    }

    /**
     * Mutator method for the movingDown instance variable
     *
     * @param moving new boolean being set to the variable
     */
    public void setMoveDown(boolean moving){
        this.movingDown = moving;
    }

    /**
     * Stops all movement for the player by setting all movement instance variables to false
     */
    public void stopMovement(){
        this.movingDown = false;
        this.movingLeft = false;
        this.movingRight = false;
        this.movingUp = false;
    }


    /**
     * Changes the sprite of the player based on what new direction the player is going in.
     *
     * @param x the x value being added
     * @param y the y value being added
     */
    public void changeDirection(double x, double y){
        if(x > 0) {
            this.sprite.setImage(Constants.PLAYER_RIGHT_STAND);
        }
        else if(x < 0) {
            this.sprite.setImage(Constants.PLAYER_LEFT_STAND);
        }
        else if(y > 0) {
            this.sprite.setImage(Constants.PLAYER_DOWN_STAND);
        }
        else {
            this.sprite.setImage(Constants.PLAYER_UP_STAND);
        }
    }
}
