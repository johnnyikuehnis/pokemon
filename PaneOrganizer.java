package indy;

import indy.enums_and_constants.Constants;
import javafx.scene.layout.Pane;

/**
 * The PaneOrganizer class takes care of creating a new Pane for the game to be played in, a root pane,
 * and the overworldPlayer to control the game itself.
 */
public class PaneOrganizer {

    // instance variables
    private Pane root;

    /**
     * Constructor for the class. It creates a new root pane and creates a new overworld player
     */
    public PaneOrganizer(){
        this.root = new Pane();
        this.createOverworld();
    }

    /**
     * Gets the root pane for the game
     *
     * @return the root pane for the game
     */
    public Pane getRoot(){
        return this.root;
    }

    /**
     * creates a new overworld player and a pane to play it in
     */
    public void createOverworld(){
        Pane overworld = new Pane();
        this.root.getChildren().add(overworld);
        overworld.setPrefSize(Constants.OVERWORLD_WIDTH, Constants.OVERWORLD_HEIGHT);
        overworld.setStyle(Constants.BACKGROUND_COLOR);
        new OverworldPlayer(overworld);
    }

}
