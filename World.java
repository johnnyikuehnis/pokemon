package indy;

import indy.enums_and_constants.Constants;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/**
 * The World class is in charge of the overworld, including grass, trainers, and empty tiles.
 * An instance of it is created in the OverworldPlayer class to create the base for the overworld. It has
 * methods that fill the world and check tiles for specific things. The tiles are stored in a 2D array.
 */
public class World {
    // instance variables
    private TileObject[][] tiles;
    private int[][] trainerCoords;

    /**
     * Constructor for the World class. It creates a new instance while filling the 2D array. This involves
     * the random grass generation, putting in the trainers, and adding the healing spot at the top left.
     *
     * @param pane the overworld pane that the overworld section of the game is played on
     */
    public World(Pane pane){
        this.tiles = new TileObject[Constants.TILE_ROWS][Constants.TILE_COLS];
        this.trainerCoords = new int[3][2]; // 3 trainter grid spots will be stored here
        this.fillEmpty(pane); // makes the whole board empty tiles
        int randRow;
        int randCol;
        for(int i = 0; i < 3; i++){ // generates 3 random spots for grass generation to start at
            randRow = (int) (Math.random() * Constants.TILE_ROWS);
            randCol = (int) (Math.random() * Constants.TILE_ROWS);
            while(this.tiles[randRow][randCol].isGrass()){ // so that it doesn't start in another patch of grass
                randRow = (int) (Math.random() * Constants.TILE_ROWS);
                randCol = (int) (Math.random() * Constants.TILE_ROWS);
            }
            this.grassGeneration(randRow, randCol, pane);
        }

        for(int i = 0; i < 3; i++){ // puts 3 trainers in random spots
            this.putTrainerInRandom(pane);
        }

        this.tiles[0][0] = new TileObject(pane, 0, 0); // sets the top left tile to a blank spot
        Image healing = Constants.HEALING_SPOT; // puts in the healing spot image
        ImageView healingSpot = new ImageView(healing);

        healingSpot.setX(0);
        healingSpot.setY(0);

        healingSpot.setPreserveRatio(true);
        pane.getChildren().add(healingSpot);
    }

    /**
     * Fills in the empty spots in the world with blank spots
     *
     * @param pane the pane that the game is being played in
     */
    private void fillEmpty(Pane pane){
        int pieceX;
        int pieceY;
        for(int i = 0; i < this.tiles.length; i++){
            for(int j = 0; j < this.tiles[i].length; j++){
                pieceX = Constants.TILE_WIDTH * j;
                pieceY = Constants.TILE_WIDTH * i;
                this.tiles[i][j] = new TileObject(pane, pieceX, pieceY);
            }
        }
    }


    /**
     * Pretty much BFS. It generates a starting grass spot, the expands out from that one spot. Every time
     * a new grass spot is added, the chance of a new grass generating becomes smaller and smaller. This
     * is to keep it from expanding too much. There's a main Queue that contians potential spots to be added.
     * The helper method continuously adds to that main Queue by adding spots for potential grass.
     *
     * @param startRow the starting row for the initial grass
     * @param startCol the starting column for the initial grass
     * @param pane the main pane that the game will be played in
     */
    private void grassGeneration(int startRow, int startCol, Pane pane){
        double chance = 1;
        this.tiles[0][0] = new Grass(pane, 0, 0); // so trainers cant go there later
        int[] current = {startRow, startCol}; // array to store grid spots of future potential grass spots
        int pieceX = Constants.TILE_WIDTH * startCol;
        int pieceY = Constants.TILE_WIDTH * startRow;
        this.tiles[current[0]][current[1]] = new Grass(pane, pieceX, pieceY);
        Queue<int[]> Q = new LinkedList<>(); // the main queue being iterated through
        Queue<int[]> neighbors = this.getNeighbors(current); // a queue containing the neighbors
        int size = neighbors.size();
        for(int i = 0; i < size; i++){ // puts all the neighbors into the main queue
            Q.add(neighbors.remove());
        }
        while(!Q.isEmpty() && chance > Math.random()){
            int[] point = Q.remove(); // the new point being added and checked
            pieceX = Constants.TILE_WIDTH * point[1];
            pieceY = Constants.TILE_WIDTH * point[0];
            this.tiles[point[0]][point[1]] = new Grass(pane, pieceX, pieceY);
            neighbors = this.getNeighbors(point);
            size = neighbors.size();
            for(int i = 0; i < size; i++){ // puts the neighbors into the main Queue
                Q.add(neighbors.remove());
            }
            chance -= 0.003; // decreases the chance of continuing generation
        }
    }

    /**
     * Helper method that gets all the neighboring grid spaces around a current grass spot. Only returns the spots
     * that are within the range of the game and aren't already grass.
     *
     * @param gridSpot the current gridspot that the method checks
     *
     * @return a Queue containing the available spots
     */
    private Queue<int[]> getNeighbors(int[] gridSpot){
        Queue<int[]> neighbors = new LinkedList<>();
        if(gridSpot[0] > 0 && !this.tiles[gridSpot[0] - 1][gridSpot[1]].isGrass()){
            int[] left = {gridSpot[0] - 1, gridSpot[1]};
            neighbors.add(left);
        }
        if(gridSpot[1] > 0 && !this.tiles[gridSpot[0]][gridSpot[1] - 1].isGrass()){
            int[] up = {gridSpot[0], gridSpot[1] - 1};
            neighbors.add(up);
        }
        if(gridSpot[0] < Constants.TILE_ROWS - 1 && !this.tiles[gridSpot[0] + 1][gridSpot[1]].isGrass()){
            int[] right = {gridSpot[0] + 1, gridSpot[1]};
            neighbors.add(right);
        }
        if(gridSpot[1] < Constants.TILE_COLS - 1 && !this.tiles[gridSpot[0]][gridSpot[1] + 1].isGrass()){
            int[] down = {gridSpot[0], gridSpot[1] + 1};
            neighbors.add(down);
        }
        return neighbors;
    }

    /**
     * Levels up all the trainers in the game to a new level, adds their corresponding pokemon, and allows them
     * to be challenged and not defeated
     *
     * @param level the new level
     */
    public void levelUpTrainers(int level){
        for(int i = 0; i < this.trainerCoords.length; i++){
            Trainer trainer = (Trainer) this.tiles[this.trainerCoords[i][0]][this.trainerCoords[i][1]];
            trainer.addPokemonForLevel(level);
            trainer.setDefeated(false);
        }
    }

    /**
     * Helper method that determines if a specific tile at a location allows for the player
     * to walk on it. In other words, if it's a trainer, it'll return false. Otherwise, true.
     *
     * @param row the row that the method checks
     * @param col the column that the method checks
     * @return true if the player can walk; otherwise,
     *         false
     */
    public boolean canMove(int row, int col){
        return this.tiles[row][col].canWalk();
    }

    /**
     * Checks if all the trainers are defeated. Used for the Win Screen.
     *
     * @return true if all the trainers are defeated; otherwise, false
     */
    public boolean allTrainersDefeated(){
        for(int i = 0; i < 3; i++){
            TileObject object = this.tiles[this.trainerCoords[i][0]][this.trainerCoords[i][1]];
            Trainer trainer = (Trainer) object;
            if(!trainer.getDefeated()){
                return false;
            }
        }
        return true;
    }

    /**
     * Method to put a trainer in a random spot in the grid. If the spot it picks already
     * has a trainer, it calls itself so the method runs again.
     *
     * @param pane the pane that the overworld game is played in
     */
    private void putTrainerInRandom(Pane pane){
        int randRow = (int) (Math.random() * Constants.TILE_ROWS);
        int randCol = (int) (Math.random() * Constants.TILE_COLS);
        if(randRow != 0 && randCol != 0 && randRow != Constants.TILE_ROWS - 1 &&
           randCol != Constants.TILE_COLS - 1 && this.tiles[randRow][randCol].canWalk()){
            int xCoord = randCol * Constants.TILE_WIDTH;
            int yCoord = randRow * Constants.TILE_WIDTH;
            int empty = 0;
            while(this.trainerCoords[empty][0] != 0){
                // if statement ensures that no trainers share the same row or col
                if(this.trainerCoords[empty][0] == randRow || this.trainerCoords[empty][1] == randCol) {
                    this.putTrainerInRandom(pane);
                    return;
                }
                empty++;
            }
            this.trainerCoords[empty][0] = randRow;
            this.trainerCoords[empty][1] = randCol;
            this.tiles[randRow][randCol] = new Trainer(pane, xCoord, yCoord);
        }
        else{
            this.putTrainerInRandom(pane);
        }
    }


    /**
     * Triggers a battle by using helper methods in the World class. It's called constantly in a timeline.
     *
     * @param playerCoords the coordinates (row and column) of the player
     */
    public void triggerBattle(int[] playerCoords, OverworldPlayer oPlayer){
        TileObject playerTile = this.tiles[playerCoords[0]][playerCoords[1]];
        playerTile.initiateBattle(oPlayer);
        for (int[] trainerCoord : this.trainerCoords) {
            this.tiles[trainerCoord[0]][trainerCoord[1]].initiateBattle(oPlayer);
        }

    }
}
