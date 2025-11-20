package indy;

import indy.enums_and_constants.Constants;
import indy.enums_and_constants.Mons;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

/**
 * The grass class represents the grass in the overworld that contains wild pokemon.
 * The class extends the base TileObject and contains most of the same methods, just overriden.
 */
public class Grass extends TileObject{

    private ImageView grass;

    /**
     * The constructor for the grass object. Sets up the image of grass and puts it in the game.
     *
     * @param pane the pane the overworld game is played in
     * @param x the x coordinate of the grass
     * @param y the y coordinate of the grass
     */
    public Grass(Pane pane, int x, int y){
        this.setUpImage(pane, x, y);
    }

    /**
     * Determines if the object is grass.
     *
     * @return true
     */
    @Override
    public boolean isGrass(){
        return true;
    }

    /**
     * Initiates a battle. The chance is quite low (3.3% chance) but it's checked pretty regularly. Whenever the
     * player is in grass, this is being checked. There are 5 weak pokemon that can show up in the grass.
     * These will remain weak throughout the game.
     *
     * @param oPlayer the overworld player that controls the game
     */
    @Override
    public void initiateBattle(OverworldPlayer oPlayer){
        super.initiateBattle(oPlayer);
        double rand = (Math.random() * 10);
        if(rand < 0.33){ // 5 random pokemon that can spawn: litwick, pikachu, pidgey, tangela, and wooper
            if(rand < 0.066) {
                oPlayer.getBattlePlayer().addEnemyMon(new Pokemon(oPlayer.getBattlePane(),
                        false, Mons.LITWICK, true));
            }
            else if(rand < 0.132){
                oPlayer.getBattlePlayer().addEnemyMon(new Pokemon(oPlayer.getBattlePane(),
                        false, Mons.PIKACHU, true));
            }
            else if(rand < 0.198){
                oPlayer.getBattlePlayer().addEnemyMon(new Pokemon(oPlayer.getBattlePane(),
                        false, Mons.PIDGEY, true));
            }
            else if(rand < 0.264){
                oPlayer.getBattlePlayer().addEnemyMon(new Pokemon(oPlayer.getBattlePane(),
                        false, Mons.TANGELA, true));
            }
            else {
                oPlayer.getBattlePlayer().addEnemyMon(new Pokemon(oPlayer.getBattlePane(),
                        false, Mons.WOOPER, true));
            }
            oPlayer.battleFront();
            oPlayer.setInBattle(true);
            oPlayer.stopPlayerMovement();
        }
    }

    /**
     * Sets up the image of the grass in the game.
     *
     * @param pane the pane the game is played in
     * @param x the x value of the image
     * @param y the y value of the image
     */
    @Override
    public void setUpImage(Pane pane, int x, int y){
        Image grassImage = Constants.GRASS_EMPTY;

        this.grass = new ImageView(grassImage);

        this.grass.setX(x);
        this.grass.setY(y);

        this.grass.setPreserveRatio(true);
        pane.getChildren().add(this.grass);
    }
}
