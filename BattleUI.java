package indy;

import indy.enums_and_constants.Constants;
import indy.enums_and_constants.Moves;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;

import java.util.ArrayList;
import java.util.Queue;

/**
 * The BattleUI class defines the UI for the player. This involves selecting moves and switching pokemon. It also
 * stores dead pokemon when they're removed from the UI so that they can be healed and brought back later. Of course,
 * the moves themselves and their PP (power points) are in the UI
 */
public class BattleUI {

    // instance variables
    private Moves[] monMoves;
    private MoveLabel labelOne, labelTwo, labelThree, labelFour;
    private Text text;
    private ArrayList<Pokemon> holdingCell;

    /**
     * Constructor for the BattleUI class. It creates the rectangles for the UI, creates a holding cell,
     * and adds the appropriate moves.
     *
     * @param pane the pane that the BattleUI isbeing added to.
     * @param mon the pokemon that's being put into the UI
     */
    public BattleUI(Pane pane, Pokemon mon){
        Rectangle rect = new Rectangle(Constants.UI_X, Constants.UI_Y, Constants.UI_WIDTH, Constants.UI_HEIGHT);
        rect.setFill(Constants.UI_BASE_COLOR);
        rect.setStroke(Constants.UI_BORDER_COLOR);
        rect.setStrokeWidth(Constants.UI_BORDER_WIDTH);
        pane.getChildren().add(rect);
        this.createText(pane);
        this.addMoves(pane, mon);
        this.monMoves = mon.getMoves();
        this.holdingCell = new ArrayList<>();
    }

    /**
     * Adds moves to the BattleUI
     *
     * @param pane the pane that the MoveLabels are being added to
     * @param mon the pokemon being put into the UI
     */
    private void addMoves(Pane pane, Pokemon mon){
        this.labelOne = new MoveLabel(pane, 1, mon.getMoves()[0].removeUnderscore() + "\n" +
                (int) mon.getStats()[5] + "/" + mon.getMaxPP()[0]);

        this.labelTwo = new MoveLabel(pane, 2, mon.getMoves()[1].removeUnderscore() + "\n" +
                (int) mon.getStats()[6] + "/" + mon.getMaxPP()[1]);

        this.labelThree = new MoveLabel(pane, 3, mon.getMoves()[2].removeUnderscore() + "\n" +
                (int) mon.getStats()[7] + "/" + mon.getMaxPP()[2]);

        this.labelFour = new MoveLabel(pane, 4, mon.getMoves()[3].removeUnderscore() + "\n" +
                (int) mon.getStats()[8] + "/" + mon.getMaxPP()[3]);
    }

    /**
     * Creates the text to the side of the main 4 elements in the UI that will describe what just transpired
     * in the game.
     *
     * @param pane the pane that we're adding the text to.
     */
    private void createText(Pane pane){
        this.text = new Text("");
        this.text.setFill(Constants.MOVE_COLOR);
        this.text.setWrappingWidth(Constants.UI_MAX_WIDTH);
        this.text.setTextAlignment(TextAlignment.CENTER);
        this.text.setFont(Constants.UI_FONT_SMALL);
        this.text.setLayoutX(Constants.UI_LAYOUTX);
        this.text.setLayoutY(Constants.UI_LAYOUTY);
        this.text.setStyle(Constants.UI_BASE_COLOR_STRING);
        pane.getChildren().add(this.text);

    }

    public void updatePP(int moveNum, Pokemon mon){
        switch(moveNum){
            case 1:
                this.labelOne.updateTextForPP(mon.getMoves()[0].removeUnderscore() + "\n" +
                        (int) mon.getStats()[5] + "/" + mon.getMaxPP()[0]);
                break;
            case 2:
                this.labelTwo.updateTextForPP(mon.getMoves()[1].removeUnderscore() + "\n" +
                        (int) mon.getStats()[6] + "/" + mon.getMaxPP()[1]);
            case 3:
                this.labelThree.updateTextForPP(mon.getMoves()[2].removeUnderscore() + "\n" +
                        (int) mon.getStats()[7] + "/" + mon.getMaxPP()[2]);
            case 4:
                this.labelFour.updateTextForPP(mon.getMoves()[3].removeUnderscore() + "\n" +
                        (int) mon.getStats()[8] + "/" + mon.getMaxPP()[3]);
            default:
                break;
        }
    }

    /**
     * Puts a pokemon into the holding cell for later recall back into the game.
     *
     * @param n the number corresponding to the label of the pokemon. This will make the display show the switching
     *          pokemon's name
     * @param mon the actual pokemon itself that's being put in the cell
     */
    private void putInCell(int n, Pokemon mon){
        switch(n){
            case 0:
                this.labelOne.switchPokemon(mon); // swaps the names so that the label now displays something new
                break;
            case 1:
                this.labelTwo.switchPokemon(mon);
                break;
            case 2:
                this.labelThree.switchPokemon(mon);
                break;
            case 3:
                this.labelFour.switchPokemon(mon);
                break;
            default:
                break;
        }
        this.holdingCell.add(mon);
    }

    /**
     * Sets the rest of the labels in the BattleUI to nothing (blank) to show that nothing is displayed.
     *
     * @param n the count that the cycle is on. Whatever n is, all the slots in the UI
     *         from n+1 to 4 will be set to null
     */
    private void setRestNull(int n){
        // intentionally no breaks so that the rest of the labels are set to null, and we start at whatever point
        // the cycle was at
        switch(n){
            case 0:
                this.labelTwo.setBlank();
            case 1:
                this.labelThree.setBlank();
            case 2:
                this.labelFour.setBlank();
            default:
                break;
        }
    }

    /**
     * Sets up the names of the pokemon available so that the player can see what they're switching into.
     *
     * @param mons the mons that are able to be switched into (the player's alive pokemon)
     */
    public void setSwitch(Queue<Pokemon> mons){
        Pokemon mon;
        int cycle = 0;
        boolean completeCycle = false;

        while(cycle < 3 && !completeCycle){ // runs through the available pokemon
            mon = mons.remove();
            this.putInCell(cycle, mon); // puts it into the holding cell and shows them on the UI
            if(mons.peek() == null){
                this.setRestNull(cycle); // the ability to cut off the loop is why I used a while loop and why
                                         // the arraylist was picked instead of arrays
                completeCycle = true;
            }
            cycle++;
        }

        if(cycle == 3 && mons.peek() != null){ // done because you can't set the rest null after 4 (there's no 5).
                                                // This accounts for the last (4th) element in the battleUI
            mon = mons.remove();
            this.labelFour.switchPokemon(mon);
            this.holdingCell.add(mon);
        }
    }

    /**
     * Hides the front pokemon in the holding cell (the pokemon that is in right now).
     */
    public void hide(){
        if(!this.holdingCell.isEmpty())
            this.holdingCell.get(0).hide();
    }

    /**
     * Gets the pokemon that is in first spot of the holding cell
     *
     * @return the first pokemon in the holding cell
     */
    public Pokemon getMonOne(){
        if(!this.holdingCell.isEmpty()) {
            Pokemon temp = this.holdingCell.get(0);
            this.holdingCell.remove(0);
            temp.makeVisible();
            return temp;
        }
        return null;
    }

    /**
     * Gets the pokemon that is in second spot of the holding cell
     *
     * @return the second pokemon in the holding cell
     */
    public Pokemon getMonTwo(){
        if(this.holdingCell.size() > 1) {
            Pokemon temp = this.holdingCell.get(1);
            this.holdingCell.remove(1);
            temp.makeVisible();
            return temp;
        }
        return null;
    }

    /**
     * Gets the pokemon that is in third spot of the holding cell
     *
     * @return the third pokemon in the holding cell
     */
    public Pokemon getMonThree(){
        if(this.holdingCell.size() > 2) {
            Pokemon temp = this.holdingCell.get(2);
            this.holdingCell.remove(2);
            temp.makeVisible();
            return temp;
        }
        return null;
    }

    /**
     * Gets the pokemon that is in fourth spot of the holding cell
     *
     * @return the fourth pokemon in the holding cell
     */
    public Pokemon getMonFour(){
        if(this.holdingCell.size() > 3) {
            Pokemon temp = this.holdingCell.get(3);
            this.holdingCell.remove(3);
            temp.makeVisible();
            return temp;
        }
        return null;
    }

    /**
     * Gets the holding cell
     *
     * @return the holding cell that holds the switching pokemon
     */
    public ArrayList<Pokemon> getHoldingCell(){
        return this.holdingCell;
    }

    /**
     * Sets the text of the UI to something new
     *
     * @param text the new text that the UI textbox is being set to
     */
    public void setText(String text){
        this.text.setText(text);
    }

    /**
     * Gets a move from the UI
     *
     * @param n the move number that's being returned
     *
     * @return the corresponding move from the UI
     */
    public Moves getMove(int n){
        switch(n){
            case 1:
                return this.monMoves[0];
            case 2:
                return this.monMoves[1];
            case 3:
                return this.monMoves[2];
            case 4:
                return this.monMoves[3];
            default:
                return null;
        }
    }
}
