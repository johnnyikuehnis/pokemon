package indy.enums_and_constants;

import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

/**
 * The constants class holds all the constants for the scene, the overworld, the battle, the images,
 * and pretty much any other value that isn't directly related to the Pokemon themselves.
 */
public class Constants {

    // Constants for the Scene
    public static int SCENE_WIDTH= 600;
    public static int SCENE_HEIGHT = 400;

    // Constants for the Overworld Game
    public static int OVERWORLD_WIDTH = 600;
    public static int OVERWORLD_HEIGHT = 400;
    public static String BACKGROUND_COLOR = "-fx-background-color: #000000";
    public static double DURATION = 0.001;
    public static double BATTLE_DURATION = 0.1;

    // Constants for the World
    public static int TILE_WIDTH = 40;
    public static int TILE_ROWS = OVERWORLD_HEIGHT / TILE_WIDTH;
    public static int TILE_COLS = OVERWORLD_WIDTH / TILE_WIDTH;
    public static double PLAYER_MOVEMENT = 0.3;

    // Constants for Battle
    public static int MON_WIDTH = 192;
    public static int PLAYER_MON_X = 60;
    public static int PLAYER_MON_Y = OVERWORLD_HEIGHT - MON_WIDTH - 70;
                                    // 128 for the image height and an extra 40
    public static int OPP_MON_X = OVERWORLD_WIDTH - PLAYER_MON_X - MON_WIDTH;
    public static int OPP_MON_Y = 30;
    public static int UI_HEIGHT = 113;
    public static int UI_X = 0;
    public static int UI_Y = OVERWORLD_HEIGHT - UI_HEIGHT;
    public static int UI_WIDTH = OVERWORLD_WIDTH;
    public static Color UI_BASE_COLOR = Color.CORNFLOWERBLUE;
    public static String UI_BASE_COLOR_STRING = "-fx-color: #6495ed";
    public static Color UI_BORDER_COLOR = Color.YELLOWGREEN;
    public static int UI_BORDER_WIDTH = 12;
    //public static Font TEST = Font.loadFont("./indy/images/font.ttf", 16);
    public static String FONT = "Courier New";
    public static Font BIG_WIN = new Font(Constants.FONT, 100);
    public static int MOVE_SIZE = 18;
    public static Font UI_FONT = new Font(Constants.FONT, Constants.MOVE_SIZE);
    public static Font UI_FONT_SMALL = new Font(Constants.FONT, 16);
    public static int MOVE_X1 = 40;
    public static int MOVE_X2 = 200;
    public static int MOVE_Y1 = UI_Y + 10;
    public static int MOVE_Y2 = UI_Y + 60;
    public static int UI_LAYOUTX = 350;
    public static int UI_LAYOUTY = 315;
    public static int UI_MAX_WIDTH = 245;
    public static Color MOVE_COLOR = Color.WHITE;
    public static double SELECTOR_MOVE_X = MOVE_X2 - MOVE_X1;
    public static double SELECTOR_MOVE_Y = MOVE_Y2 - MOVE_Y1;
    public static Double[] SELECTOR_POINTS = {(double) MOVE_X1 - 12.0, (double) MOVE_Y1 + 4.0,
            (double) MOVE_X1 - 2.0, (double) MOVE_Y1 + 12.0, (double) MOVE_X1 - 12.0, (double) MOVE_Y1 + 20.0};



    // Constants for Health Bars
    public static int BAR_WIDTH = 250;
    public static int BAR_HEIGHT = 30;
    public static int LABEL_BORDER_WIDTH = 1;
    public static int HEALTH_BAR_HEIGHT = BAR_HEIGHT - LABEL_BORDER_WIDTH;
    public static int PLAYER_BAR_X = 325;
    public static int PLAYER_BAR_Y = 240;
    public static int OPP_BAR_X = 25;
    public static int OPP_BAR_Y = 25;
    public static Color BAR_COLOR = Color.GREY;
    public static Color HEALTH_COLOR_FULL = Color.GREEN;
    public static Color HEALTH_COLOR_HALF = Color.YELLOW;
    public static Color HEALTH_COLOR_LOW = Color.RED;
    public static int HEALTH_X_OFFSET = 50;
    public static int HP_LABEL_X_OFFSET = 10;
    public static int HP_LABEL_Y_OFFSET = 2;
    public static int HEALTH_BAR_WIDTH = BAR_WIDTH - HEALTH_X_OFFSET;
    public static int NAME_BAR_HEIGHT = MOVE_SIZE;
    public static int NAME_BAR_PLAYER_X = PLAYER_BAR_X;
    public static int NAME_BAR_PLAYER_Y = PLAYER_BAR_Y - NAME_BAR_HEIGHT;
    public static int NAME_BAR_OPP_X = OPP_BAR_X;
    public static int NAME_BAR_OPP_Y = OPP_BAR_Y - NAME_BAR_HEIGHT;
    public static int NAME_LABEL_X_OFFSET = 1;
    public static int NAME_LABEL_Y_OFFSET = -3;
    public static double NAME_LABEL_WIDTH_CONSTANT = 11.5;
    public static Color LABEL_BORDER_COLOR = Color.BLACK;

    // Constant Player and Trainer Stuff:
    public static Mons[] PLAYER_LEVEL_ONE = {Mons.PIKACHU, Mons.WOOPER, Mons.TANGELA};
    public static Mons[] PLAYER_LEVEL_TWO = {Mons.ROTOMHEAT, Mons.BRELOOM, Mons.ESPEON};
    public static Mons[] PLAYER_LEVEL_THREE = {Mons.HITMONTOP, Mons.WAILORD, Mons.SNORLAX, Mons.LEAFEON};

    public static Mons[] TRAINER_LEVEL_ONE = {Mons.LITWICK, Mons.MUDKIP, Mons.PIDGEY};
    public static Mons[] TRAINER_LEVEL_TWO = {Mons.MARSHTOMP, Mons.RAICHU, Mons.STARAPTOR};
    public static Mons[] TRAINER_LEVEL_THREE = {Mons.VOLCARONA, Mons.SWAMPERT, Mons.LUDICOLO, Mons.LEAFEON};
    public static int LEVEL_ONE_THRESHOLD = 3;
    public static int LEVEL_TWO_THRESHOLD = 14;
    public static int LEVEL_THREE_THRESHOLD = 26;


    // All Images

    public static Image GRASS_EMPTY = new Image("./indy/images/grass_empty.png");
    public static Image TRAINER_UP = new Image("./indy/images/trainer_up.png");
    public static Image TRAINER_DOWN = new Image("./indy/images/trainer_down.png");
    public static Image TRAINER_LEFT = new Image("./indy/images/trainer_left.png");
    public static Image TRAINER_RIGHT = new Image("./indy/images/trainer_right.png");
    public static Image PLAYER_UP_STAND = new Image("./indy/images/player_up_stand.png");
    public static Image PLAYER_DOWN_STAND = new Image("./indy/images/player_down_stand.png");
    public static Image PLAYER_LEFT_STAND = new Image("./indy/images/player_left_stand.png");
    public static Image PLAYER_RIGHT_STAND = new Image("./indy/images/player_right_stand.png");
    public static Image PLAYER_UP_MOVE = new Image("./indy/images/player_up_move.png");
    public static Image PLAYER_UP_MOVE2 = new Image("./indy/images/player_up_move2.png");
    public static Image HEALING_SPOT = new Image("./indy/images/healing_spot.jpg");
    public static Image EMPTY_TILE = new Image("./indy/images/empty_tile.png");
    public static Image PIKACHU_BACK = new Image("./indy/pkmimages/pikachu_back.png");
    public static Image PIKACHU_FRONT = new Image("./indy/pkmimages/pikachu_front.png");
    public static Image MUDKIP_BACK = new Image("./indy/pkmimages/mudkip_back.png");
    public static Image MUDKIUP_FRONT = new Image("./indy/pkmimages/mudkip_front.png");
    public static Image LITWICK_BACK = new Image("./indy/pkmimages/litwick_back.png");
    public static Image LITWICK_FRONT = new Image("./indy/pkmimages/litwick_front.png");
    public static Image WOOPER_BACK = new Image("./indy/pkmimages/wooper_back.png");
    public static Image WOOPER_FRONT = new Image("./indy/pkmimages/wooper_front.png");
    public static Image MARSHTOMP_BACK = new Image("./indy/pkmimages/marshtomp_back.png");
    public static Image MARSHTOMP_FRONT = new Image("./indy/pkmimages/marshtomp_front.png");
    public static Image ROTOMHEAT_BACK = new Image("./indy/pkmimages/rotomheat_back.png");
    public static Image ROTOMHEAT_FRONT = new Image("./indy/pkmimages/rotomheat_front.png");
    public static Image BRELOOM_BACK = new Image("./indy/pkmimages/breloom_back.png");
    public static Image BRELOOM_FRONT = new Image("./indy/pkmimages/breloom_front.png");
    public static Image VOLCARONA_BACK = new Image("./indy/pkmimages/volcarona_back.png");
    public static Image VOLCARONA_FRONT = new Image("./indy/pkmimages/volcarona_front.png");
    public static Image SWAMPERT_BACK = new Image("./indy/pkmimages/swampert_back.png");
    public static Image SWAMPERT_FRONT = new Image("./indy/pkmimages/swampert_front.png");
    public static Image LUDICOLO_BACK = new Image("./indy/pkmimages/ludicolo_back.png");
    public static Image LUDICOLO_FRONT = new Image("./indy/pkmimages/ludicolo_front.png");
    public static Image TANGELA_BACK = new Image("./indy/pkmimages/tangela_back.png");
    public static Image TANGELA_FRONT = new Image("./indy/pkmimages/tangela_front.png");
    public static Image PIDGEY_BACK = new Image("./indy/pkmimages/pidgey_back.png");
    public static Image PIDGEY_FRONT = new Image("./indy/pkmimages/pidgey_front.png");
    public static Image STARAPTOR_BACK = new Image("./indy/pkmimages/staraptor_back.png");
    public static Image STARAPTOR_FRONT = new Image("./indy/pkmimages/staraptor_front.png");
    public static Image ESPEON_BACK = new Image("./indy/pkmimages/espeon_back.png");
    public static Image ESPEON_FRONT = new Image("./indy/pkmimages/espeon_front.png");
    public static Image RAICHU_BACK = new Image("./indy/pkmimages/raichu_back.png");
    public static Image RAICHU_FRONT = new Image("./indy/pkmimages/raichu_front.png");
    public static Image SNORLAX_BACK = new Image("./indy/pkmimages/snorlax_back.png");
    public static Image SNORLAX_FRONT = new Image("./indy/pkmimages/snorlax_front.png");
    public static Image HITMONTOP_BACK = new Image("./indy/pkmimages/hitmontop_back.png");
    public static Image HITMONTOP_FRONT = new Image("./indy/pkmimages/hitmontop_front.png");
    public static Image WAILORD_BACK = new Image("./indy/pkmimages/wailord_back.png");
    public static Image WAILORD_FRONT = new Image("./indy/pkmimages/wailord_front.png");
    public static Image LEAFEON_BACK = new Image("./indy/pkmimages/leafeon_back.png");
    public static Image LEAFEON_FRONT = new Image("./indy/pkmimages/leafeon_front.png");
    public static Image BATTLE_BACKGROUND = new Image("./indy/images/battle_background.png");


}
