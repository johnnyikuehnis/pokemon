package indy;

import indy.enums_and_constants.Constants;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;

/**
 * The MoveLabel is used to display moves in the BattleUI. It involves the label, and has methods that
 * set it to blank, switch Pokemon in, and move the text to a certain spot with a given name.
 */
public class MoveLabel {

    // instance variable
    private Label moveName;

    /**
     * The constructor for the MoveLabel class. It sets up the label to the correct position and with the right name.
     *
     * @param pane the pane that we're adding the label to
     * @param moveNum the number (1, 2, 3, or 4) that this move is (used to determine position)
     * @param move the name of the move (will go in the label)
     */
    public MoveLabel(Pane pane, int moveNum, String move){
        this.setText(pane, moveNum, move);
    }

    /**
     * Switches the pokemon to this position (just sets the label to a pokemon name)
     *
     * @param mon the pokemon that will go in this label
     */
    public void switchPokemon(Pokemon mon){
        this.moveName.setText(mon.getMonName().toString());
    }

    /**
     * Sets the label to blank (sets the text to nothing)
     */
    public void setBlank(){
        this.moveName.setText("");
    }

    /**
     * Updates the text for the PP of the label
     *
     * @param newPPText new text for the label
     */
    public void updateTextForPP(String newPPText){
        this.moveName.setText(newPPText);
    }


    /**
     * Sets up the text in the appropriate spot and adds it to the pane. Helper method (called in constructor)
     *
     * @param pane the pane we're adding the label to
     * @param moveNum the move number (helps determine position)
     * @param name the name of the move
     */
    private void setText(Pane pane, int moveNum, String name) {
        this.moveName = new Label(name);
        this.moveName.setTextFill(Constants.MOVE_COLOR);
        pane.getChildren().add(this.moveName);
        this.moveName.setFont(Constants.UI_FONT);
        if (moveNum == 1) {
            this.moveName.setLayoutX(Constants.MOVE_X1);
            this.moveName.setLayoutY(Constants.MOVE_Y1);
        } else if (moveNum == 2) {
            this.moveName.setLayoutX(Constants.MOVE_X2);
            this.moveName.setLayoutY(Constants.MOVE_Y1);
        } else if (moveNum == 3) {
            this.moveName.setLayoutX(Constants.MOVE_X1);
            this.moveName.setLayoutY(Constants.MOVE_Y2);
        } else {
            this.moveName.setLayoutX(Constants.MOVE_X2);
            this.moveName.setLayoutY(Constants.MOVE_Y2);
        }
    }

}
