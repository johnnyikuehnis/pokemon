package indy;

import indy.enums_and_constants.Constants;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

/**
 * The base class that defines aspects of the overworld tiles. This one just creates an empty
 * tile, but it has methods that subclasses override to that it works for the children's respective functions.
 */
public class TileObject {
    private ImageView tile;

    /**
     * The constructor for the TileObject class. Adds the image to the game,
     *
     * @param pane the pane the game is played in
     * @param x the x value of the image
     * @param y the y value of the image
     */
    public TileObject(Pane pane, int x, int y){
        this.setUpImage(pane, x, y);
    }

    /**
     * Empty constructor for subclass usage.
     */
    public TileObject(){}

    /**
     * Determines if the player can walk on this tile.
     *
     * @return true
     */
    public boolean canWalk(){
        return true;
    }

    /**
     * Determines if the object is grass
     *
     * @return false
     */
    public boolean isGrass(){return false;}

    /**
     * Initiates a battle. For a normal TileObject, it can't, but it resets the text to the standard text
     *
     * @param player the overworld player that controls the game
     */
    public void initiateBattle(OverworldPlayer player){
        player.getBattlePlayer().getUI().setText("Select a move or press \"S\" to switch");
    }

    /**
     * Sets up the image in the game.
     *
     * @param pane the pane the game is played in
     * @param x the x value of the image
     * @param y the y value of the image
     */
    public void setUpImage(Pane pane, int x, int y){
        Image tileImage = Constants.EMPTY_TILE;

        this.tile = new ImageView(tileImage);

        this.tile.setX(x);
        this.tile.setY(y);

        this.tile.setPreserveRatio(true);
        pane.getChildren().add(this.tile);
    }
}
